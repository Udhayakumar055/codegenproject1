package com.bsit.codegeneration.parser;

import com.bsit.codegeneration.model.DatabaseConfig;
import com.bsit.codegeneration.model.NamingStrategyConfig;
import com.bsit.codegeneration.model.TargetConfig;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.stmt.BlockStmt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class DtoGenerator {

    public static void generateDto(String tableName, ResultSet columns, DatabaseConfig dbConfig, TargetConfig target) throws SQLException, IOException {
        NamingStrategyConfig naming = dbConfig.getNamingStrategy();

        String rawClassName = stripPrefix(tableName, naming.getStripPrefixes());
        String className = toCamelCase(rawClassName, naming.getUppercaseAcronyms(), true) + "DTO";

        CompilationUnit cu = new CompilationUnit();
        String packageName = target.getBasePackage() + ".dto";
        cu.setPackageDeclaration(packageName);

        ClassOrInterfaceDeclaration dtoClass = cu.addClass(className).setPublic(true);

        Map<String, String> fieldTypes = new LinkedHashMap<>();

        while (columns.next()) {
            String colName = columns.getString("COLUMN_NAME");
            String fieldName = toCamelCase(colName, naming.getUppercaseAcronyms(), false);
            String dbType = columns.getString("TYPE_NAME");
            String javaType = mapDbTypeToJava(dbType);

            dtoClass.addField(javaType, fieldName, Modifier.Keyword.PRIVATE);
            fieldTypes.put(fieldName, javaType);
        }

        
        for (Map.Entry<String, String> entry : fieldTypes.entrySet()) {
            String name = entry.getKey();
            String type = entry.getValue();
            
            System.out.println("Generating method for fieldName->"+" "+capitalize(name));
            dtoClass.addMethod("get" + capitalize(name), Modifier.Keyword.PUBLIC)
                    .setType(type)
                    .setBody(new BlockStmt().addStatement("return " + name + ";"));

            MethodDeclaration setter = dtoClass.addMethod("set" + capitalize(name), Modifier.Keyword.PUBLIC);
            setter.addParameter(type, name);
            setter.setBody(new BlockStmt().addStatement("this." + name + " = " + name + ";"));
        }

      
        ClassOrInterfaceDeclaration builder = new ClassOrInterfaceDeclaration()
                .setName("Builder")
                .setModifiers(Modifier.Keyword.PUBLIC, Modifier.Keyword.STATIC);
        dtoClass.addMember(builder);

        builder.addField(className, "instance", Modifier.Keyword.PRIVATE)
                .getVariable(0).setInitializer("new " + className + "();");

        for (Map.Entry<String, String> entry : fieldTypes.entrySet()) {
            MethodDeclaration method = builder.addMethod(entry.getKey(), Modifier.Keyword.PUBLIC);
            method.setType("Builder");
            method.addParameter(entry.getValue(), entry.getKey());
            method.setBody(new BlockStmt().addStatement("instance.set" + capitalize(entry.getKey()) + "(" + entry.getKey() + ");")
                                           .addStatement("return this;"));
        }

        builder.addMethod("build", Modifier.Keyword.PUBLIC)
                .setType(className)
                .setBody(new BlockStmt().addStatement("return instance;"));

       
        Path outputPath = Paths.get(target.getOutputDirectory(), packageName.replace(".", "/"), className + ".java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, cu.toString());

        System.out.println(" Generated DTO using JavaParser: " + outputPath);
    }

    private static String capitalize(String s) {
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private static String stripPrefix(String name, List<String> prefixes) {
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) {
                return name.substring(prefix.length());
            }
        }
        return name;
    }

    private static String toCamelCase(String name, List<String> acronyms, boolean capitalizeFirst) {
        if (name == null || name.isEmpty()) return name;

        int leadingUnderscores = 0;
        int trailingUnderscores = 0;

        while (leadingUnderscores < name.length() && name.charAt(leadingUnderscores) == '_') {
            leadingUnderscores++;
        }
        while (trailingUnderscores < name.length() &&
                name.charAt(name.length() - 1 - trailingUnderscores) == '_') {
            trailingUnderscores++;
        }

        String trimmed = name.substring(leadingUnderscores, name.length() - trailingUnderscores);
        String[] parts = trimmed.toLowerCase().split("_+");

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (part.isEmpty()) continue;

            if (acronyms.contains(part.toUpperCase())) {
                result.append(part.toUpperCase());
            } else if (i == 0 && !capitalizeFirst) {
                result.append(part);
            } else {
                result.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
            }
        }
        return "_".repeat(leadingUnderscores) + result + "_".repeat(trailingUnderscores);
    }


    private static String mapDbTypeToJava(String dbType) {
        dbType = dbType.toUpperCase();
        return switch (dbType) {
            case "VARCHAR", "VARCHAR2", "CHAR", "TEXT", "CLOB" -> "String";
            case "NUMBER", "DECIMAL", "NUMERIC", "FLOAT", "INT", "INTEGER" -> "Long";
            case "DATE", "TIMESTAMP" -> "java.time.LocalDateTime";
            default -> "String";
        };
    }
}
