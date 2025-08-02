package com.bsit.codegeneration.parser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import com.bsit.codegeneration.model.DatabaseConfig;
import com.bsit.codegeneration.model.DtoConfig;
import com.bsit.codegeneration.model.NamingStrategyConfig;
import com.bsit.codegeneration.model.TargetConfig;
import com.bsit.codegeneration.util.Relationship;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.stmt.BlockStmt;

public class DtoGenerator {

    public static void generateDto(String tableName,
                                   ResultSet columns,
                                   DatabaseConfig dbConfig,
                                   TargetConfig target,
                                   DtoConfig dtoConfig,
                                   List<Relationship> relationships,
                                   List<Relationship> reverseRelationships) throws SQLException, IOException {

        NamingStrategyConfig naming = dbConfig.getNamingStrategy();
        String rawClassName = stripPrefix(tableName, naming.getStripPrefixes());
        String className = toCamelCase(rawClassName, naming.getUppercaseAcronyms(), true) + "DTO";

        CompilationUnit cu = new CompilationUnit();
        String packageName = target.getBasePackage() + ".dto";
        cu.setPackageDeclaration(packageName);

        ClassOrInterfaceDeclaration dtoClass = cu.addClass(className).setPublic(true);
        Map<String, String> fieldTypes = new LinkedHashMap<>();
        Set<String> imports = new HashSet<>();
        Set<String> addedFields = new HashSet<>();
        Set<String> fkFieldNames = new HashSet<>();

        // Forward relationships (ManyToOne)
        if (dtoConfig.isIncludeRelationships()) {
            for (Relationship rel : relationships) {
                String relatedClass = toCamelCase(stripPrefix(rel.getRelatedTable(), naming.getStripPrefixes()),
                                                  naming.getUppercaseAcronyms(), true) + "DTO";

                String fkField = toCamelCase(rel.getFkColumn(), naming.getUppercaseAcronyms(), false);
                String relationField = fkField.toLowerCase().endsWith("id") ?
                        fkField.substring(0, fkField.length() - 2) : fkField;

                if (relationField.isEmpty()) {
                    relationField = toCamelCase(rel.getRelatedTable(), naming.getUppercaseAcronyms(), false);
                }

                if (addedFields.contains(relationField)) continue;

                dtoClass.addField(relatedClass, relationField, Modifier.Keyword.PRIVATE);
                fieldTypes.put(relationField, relatedClass);
                addedFields.add(relationField);
                cu.addImport(packageName + "." + relatedClass);
                fkFieldNames.add(fkField);
            }
        }

        // Process columns (primitive and FK IDs)
        while (columns.next()) {
            String colName = columns.getString("COLUMN_NAME");
            String fieldName = toCamelCase(colName, naming.getUppercaseAcronyms(), false);

            if (dtoConfig.isRemoveForeignKeyIdFields() && fkFieldNames.contains(fieldName)) {
                continue;
            }

            if (addedFields.contains(fieldName)) continue;

            String dbType = columns.getString("TYPE_NAME");
            String javaType = mapDbTypeToJava(dbType);
            dtoClass.addField(javaType, fieldName, Modifier.Keyword.PRIVATE);
            fieldTypes.put(fieldName, javaType);
            addedFields.add(fieldName);

            if (javaType.contains(".")) {
                imports.add(javaType);
            }
        }

        // Reverse relationships (OneToMany)
        Set<String> addedReverseFields = new HashSet<>();
        if (dtoConfig.isIncludeReverseRelationships()) {
            for (Relationship rel : reverseRelationships) {
                String relatedClass = toCamelCase(stripPrefix(rel.getRelatedTable(), naming.getStripPrefixes()),
                                                  naming.getUppercaseAcronyms(), true) + "DTO";
                String fieldName = toCamelCase(rel.getRelatedTable(), naming.getUppercaseAcronyms(), false) + "List";

                if (addedReverseFields.contains(fieldName)) continue;

                dtoClass.addField("List<" + relatedClass + ">", fieldName, Modifier.Keyword.PRIVATE);
                cu.addImport("java.util.List");
                cu.addImport(packageName + "." + relatedClass);
                fieldTypes.put(fieldName, "List<" + relatedClass + ">");
                addedReverseFields.add(fieldName);
            }
        }

        // Add imports
        for (String imp : imports) {
            cu.addImport(imp);
        }

        // Getters and Setters
        for (Map.Entry<String, String> entry : fieldTypes.entrySet()) {
            String name = entry.getKey();
            String type = entry.getValue();

            dtoClass.addMethod("get" + capitalize(name), Modifier.Keyword.PUBLIC)
                    .setType(type)
                    .setBody(new BlockStmt().addStatement("return " + name + ";"));

            dtoClass.addMethod("set" + capitalize(name), Modifier.Keyword.PUBLIC)
                    .addParameter(type, name)
                    .setBody(new BlockStmt().addStatement("this." + name + " = " + name + ";"));
        }

        // Builder pattern
        if (dtoConfig.isBuilderPattern()) {
            ClassOrInterfaceDeclaration builder = new ClassOrInterfaceDeclaration()
                    .setName("Builder")
                    .setModifiers(Modifier.Keyword.PUBLIC, Modifier.Keyword.STATIC);
            dtoClass.addMember(builder);

            builder.addField(className, "instance", Modifier.Keyword.PRIVATE)
                    .getVariable(0).setInitializer("new " + className + "();");

            for (String name : fieldTypes.keySet()) {
                String type = fieldTypes.get(name);
                MethodDeclaration method = builder.addMethod(name, Modifier.Keyword.PUBLIC);
                method.setType("Builder");
                method.addParameter(type, name);
                method.setBody(new BlockStmt().addStatement("instance.set" + capitalize(name) + "(" + name + ");")
                        .addStatement("return this;"));
            }

            builder.addMethod("build", Modifier.Keyword.PUBLIC)
                    .setType(className)
                    .setBody(new BlockStmt().addStatement("return instance;"));
        }

        // Write file
        Path outputPath = Paths.get(target.getOutputDirectory(), packageName.replace(".", "/"), className + ".java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, cu.toString());
        System.out.println("Generated DTO: " + outputPath);
    }

    private static String capitalize(String s) {
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private static String stripPrefix(String name, List<String> prefixes) {
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) return name.substring(prefix.length());
        }
        return name;
    }

    private static String toCamelCase(String name, List<String> acronyms, boolean capitalizeFirst) {
        // Handle empty or null input
        if (name == null || name.isEmpty()) {
            return name;
        }

        // Preserve leading and trailing underscores
        boolean hasLeadingUnderscore = name.startsWith("_");
        boolean hasTrailingUnderscore = name.endsWith("_");
        String cleanedName = name;
        if (hasLeadingUnderscore) {
            cleanedName = cleanedName.substring(1);
        }
        if (hasTrailingUnderscore) {
            cleanedName = cleanedName.substring(0, cleanedName.length() - 1);
        }

        // Split on single underscores between words
        String[] parts = cleanedName.toLowerCase().split("_");
        StringBuilder result = new StringBuilder();

        // Add back leading underscore if present
        if (hasLeadingUnderscore) {
            result.append("_");
        }

        // Process each part
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (part.isEmpty()) {
                continue; // Skip empty parts from consecutive underscores
            }
            // Handle acronyms (e.g., ID, URL)
            if (acronyms.contains(part.toUpperCase())) {
                result.append(part.toUpperCase());
            } else if (i == 0 && !capitalizeFirst) {
                // First word, no capitalization
                result.append(part);
            } else {
                // Capitalize first letter of subsequent words
                result.append(Character.toUpperCase(part.charAt(0)));
                if (part.length() > 1) {
                    result.append(part.substring(1));
                }
            }
        }

        // Add back trailing underscore if present
        if (hasTrailingUnderscore) {
            result.append("_");
        }

        return result.toString();
    }

    private static String mapDbTypeToJava(String dbType) {
        dbType = dbType.toUpperCase();
        return switch (dbType) {
            case "VARCHAR", "VARCHAR2", "CHAR", "TEXT", "CLOB" -> "String";
            case "NUMBER", "DECIMAL", "NUMERIC", "FLOAT", "INT", "INTEGER" -> "Long";
            case "DATE", "TIMESTAMP", "TIMESTAMPTZ" -> "java.time.LocalDateTime";
            case "JSON", "JSONB" -> "java.util.Map<String, Object>";
            default -> "String";
        };
    }
}
