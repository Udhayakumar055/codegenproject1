package com.bsit.codegeneration.parser;

import com.bsit.codegeneration.model.DatabaseConfig;
import com.bsit.codegeneration.model.TargetConfig;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.stmt.BlockStmt;

import java.io.IOException;
import java.nio.file.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class DaoGenerator {

    public static void generateDao(String tableName, ResultSet columns, DatabaseConfig dbConfig, TargetConfig target) throws SQLException, IOException {
        String rawClassName = stripPrefix(tableName, dbConfig.getNamingStrategy().getStripPrefixes());
        String className = toCamelCase(rawClassName, dbConfig.getNamingStrategy().getUppercaseAcronyms(), true);
        String recordClassName = className;
        String daoClassName = className + "Dao";

        CompilationUnit cu = new CompilationUnit();
        String packageName = target.getBasePackage() + "." + target.getDaoPackage();
        cu.setPackageDeclaration(packageName);

        cu.addImport("org.jdbi.v3.sqlobject.statement.SqlQuery");
        cu.addImport("org.jdbi.v3.sqlobject.statement.SqlUpdate");
        cu.addImport("org.jdbi.v3.sqlobject.statement.GetGeneratedKeys");
        cu.addImport("org.jdbi.v3.sqlobject.customizer.Bind");
        cu.addImport("org.jdbi.v3.sqlobject.customizer.BindBean");
        cu.addImport("org.jdbi.v3.sqlobject.config.RegisterRowMapper");
        cu.addImport(target.getBasePackage() + "." + target.getRecordPackage() + "." + recordClassName);
        cu.addImport(target.getBasePackage() + "." + target.getMapperPackage() + "." + className + "Mapper");
        cu.addImport("java.util.*");

        ClassOrInterfaceDeclaration dao = cu.addInterface(daoClassName).addModifier(Modifier.Keyword.PUBLIC);
        dao.addAnnotation(new SingleMemberAnnotationExpr(
                new Name("RegisterRowMapper"),
                new NameExpr(className + "Mapper.class")
        ));

        String idField = null;
        String idType = "Long";
        List<String> fieldNames = new ArrayList<>();

        while (columns.next()) {
            String fieldName = columns.getString("COLUMN_NAME");
            fieldNames.add(fieldName);

            if (idField == null && fieldName.equalsIgnoreCase("id")) {
                idField = fieldName;
                idType = mapDbTypeToJava(columns.getString("TYPE_NAME"));
            }
        }

        if (idField == null) idField = "id";

        dao.addMember(method("findAll", "List<" + recordClassName + ">",
                "SELECT * FROM " + tableName,
                Collections.emptyList()));

        dao.addMember(method("findById", "Optional<" + recordClassName + ">",
                "SELECT * FROM " + tableName + " WHERE id = :id",
                List.of(new Parameter().setType(idType).setName("id"))));

        dao.addMember(methodWithBean("insert", idType,
                "INSERT INTO " + tableName + "(" + String.join(", ", fieldNames) + ") VALUES (:" + String.join(", :", fieldNames) + ")",
                recordClassName));

        dao.addMember(methodWithBean("update", "int",
                "UPDATE " + tableName + " SET " + String.join(", ", fieldNames.stream().map(f -> f + " = :" + f).toList()) + " WHERE id = :id",
                recordClassName));

        dao.addMember(method("delete", "int",
                "DELETE FROM " + tableName + " WHERE id = :id",
                List.of(new Parameter().setType(idType).setName("id"))));

        Path outputPath = Paths.get(target.getOutputDirectory(), packageName.replace(".", "/"), daoClassName + ".java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, cu.toString());
    }

    private static MethodDeclaration method(String name, String returnType, String sql, List<Parameter> params) {
        MethodDeclaration m = new MethodDeclaration();
        m.setName(name).setType(returnType).addModifier(Modifier.Keyword.PUBLIC);
        m.setBody(null);

        m.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlQuery"), new StringLiteralExpr(sql)));
        for (Parameter p : params) {
            p.addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(p.getNameAsString())));
            m.addParameter(p);
        }
        return m;
    }

    private static MethodDeclaration methodWithBean(String name, String returnType, String sql, String beanType) {
        MethodDeclaration m = new MethodDeclaration();
        m.setName(name).setType(returnType).addModifier(Modifier.Keyword.PUBLIC);
        m.setBody(null);

        String annotation = sql.trim().toUpperCase().startsWith("INSERT") ? "SqlUpdate" : "SqlQuery";
        m.addAnnotation(new SingleMemberAnnotationExpr(new Name(annotation), new StringLiteralExpr(sql)));

        if (annotation.equals("SqlUpdate") && sql.toUpperCase().contains("INSERT")) {
            m.addAnnotation("GetGeneratedKeys");
        }

        Parameter bean = new Parameter().setType(beanType).setName("entity");
        bean.addAnnotation("BindBean");
        m.addParameter(bean);
        return m;
    }

    private static String toCamelCase(String name, List<String> acronyms, boolean capitalizeFirst) {
        String[] parts = name.toLowerCase().split("_+");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (part.isEmpty()) continue;
            if (acronyms.contains(part.toUpperCase())) result.append(part.toUpperCase());
            else if (i == 0 && !capitalizeFirst) result.append(part);
            else result.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        return result.toString();
    }

    private static String stripPrefix(String name, List<String> prefixes) {
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) return name.substring(prefix.length());
        }
        return name;
    }

    private static String mapDbTypeToJava(String dbType) {
        return switch (dbType.toUpperCase()) {
            case "VARCHAR", "VARCHAR2", "CHAR", "TEXT", "CLOB" -> "String";
            case "NUMBER", "DECIMAL", "NUMERIC", "FLOAT", "INT", "INTEGER" -> "Long";
            case "DATE", "TIMESTAMP" -> "java.time.LocalDateTime";
            default -> "String";
        };
    }
}
