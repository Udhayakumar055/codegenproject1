package com.bsit.codegeneration.mapper;

public class FilmCategoryRowMapper implements org.jdbi.v3.core.mapper.RowMapper<FilmCategory> {

    @Override()
    public FilmCategory map(ResultSet rs, org.jdbi.v3.core.statement.StatementContext ctx) {
        return return new FilmCategory(rs.getString("TABLE_CAT"), rs.getString("TABLE_SCHEM"), rs.getString("TABLE_NAME"), rs.getString("COLUMN_NAME"), rs.getObject("DATA_TYPE"), rs.getString("TYPE_NAME"), rs.getInt("COLUMN_SIZE"), rs.getString("BUFFER_LENGTH"), rs.getInt("DECIMAL_DIGITS"), rs.getInt("NUM_PREC_RADIX"), rs.getInt("NULLABLE"), rs.getString("REMARKS"), rs.getString("COLUMN_DEF"), rs.getInt("SQL_DATA_TYPE"), rs.getInt("SQL_DATETIME_SUB"), rs.getString("CHAR_OCTET_LENGTH"), rs.getInt("ORDINAL_POSITION"), rs.getString("IS_NULLABLE"), rs.getString("SCOPE_CATALOG"), rs.getString("SCOPE_SCHEMA"), rs.getString("SCOPE_TABLE"), rs.getObject("SOURCE_DATA_TYPE"), rs.getString("IS_AUTOINCREMENT"), rs.getString("IS_GENERATEDCOLUMN"));;
    }
}
