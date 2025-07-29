package com.bsit.codegeneration.metadata;

import com.bsit.codegeneration.model.*;
import com.bsit.codegeneration.parser.*;

import java.sql.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DbReader {

    public static void readDatabase(DatabaseConfig dbConfig,
                                    TargetConfig target,
                                    DtoConfig dtoConfig,
                                    RecordConfig recordConfig,
                                    DaoConfig daoConfig,
                                    MapperConfig mapperConfig,
                                    RepositoryConfig repositoryConfig) throws Exception {

        Class.forName(dbConfig.getDriver());
        try (Connection conn = DriverManager.getConnection(
                dbConfig.getUrl(), dbConfig.getUser(), dbConfig.getPassword())) {

            DatabaseMetaData metaData = conn.getMetaData();
            String schema = dbConfig.getSchema();
            List<String> tableTypes = dbConfig.getInputFilter().getTableTypes();

            ResultSet tables = metaData.getTables(null, schema, "%", tableTypes.toArray(new String[0]));
            Set<String> processedTables = new HashSet<>();
            int count = 0;

            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                if (processedTables.contains(tableName.toLowerCase())) continue;
                processedTables.add(tableName.toLowerCase());

                System.out.println("Reading table: " + tableName);
                count++;

                if (!isIncluded(tableName, dbConfig.getIncludes(), dbConfig.getExcludes())) {
                    continue;
                }

                try (ResultSet columns = metaData.getColumns(null, schema, tableName, "%")) {
                    if (dtoConfig.isGenerate()) {
                        DtoGenerator.generateDto(tableName, columns, dbConfig, target);
                        System.out.println("DTO generated for: " + tableName);
                    }
                }

                try (ResultSet columns = metaData.getColumns(null, schema, tableName, "%")) {
                    if (recordConfig.isGenerate()) {
                        RecordGenerator.generateRecord(tableName, columns, dbConfig, target, recordConfig);
                        System.out.println("Record generated for: " + tableName);
                    }
                }

                try (ResultSet columns = metaData.getColumns(null, schema, tableName, "%")) {
                    if (daoConfig.isGenerate()) {
                        DaoGenerator.generateDao(tableName, columns, dbConfig, target);
                        System.out.println("DAO generated for: " + tableName);
                    }
                }

                try (ResultSet columns = metaData.getColumns(null, schema, tableName, "%")) {
                    if (mapperConfig.isGenerate()) {
                        MapperGenerator.generateMapper(tableName, columns, dbConfig, target);
                        System.out.println("Mapper generated for: " + tableName);
                    }
                }

                try (ResultSet columns = metaData.getColumns(null, schema, tableName, "%")) {
                    if (repositoryConfig.isGenerate()) {
                        RepositoryGenerator.generateRepository(tableName, columns, dbConfig, target);
                        System.out.println("Repository generated for: " + tableName);
                    }
                }
            }

            System.out.println("Total processed tables: " + count);
            tables.close();
        }
    }

    private static boolean isIncluded(String tableName, List<String> includes, List<String> excludes) {
        for (String pattern : excludes) {
            if (tableName.matches(pattern)) return false;
        }
        for (String pattern : includes) {
            if (tableName.matches(pattern)) return true;
        }
        return false;
    }
}
