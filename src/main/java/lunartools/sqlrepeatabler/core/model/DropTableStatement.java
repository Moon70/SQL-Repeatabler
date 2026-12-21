package lunartools.sqlrepeatabler.core.model;

public class DropTableStatement implements Statement {
    public static final String COMMAND="DROP TABLE";
    private Token tokenStatement;
    private TableName tableName;

    public DropTableStatement(Token statement,TableName tableName) {
        this.tokenStatement=statement;
        this.tableName=tableName;
    }

    @Override
    public void toSqlCharacters(SqlBlock sqlBlock){
        SqlBlock sqlBlockStatement=new SqlBlock();

        sqlBlockStatement.add(SqlString.createSqlStringFromString("IF OBJECT_ID('%s', 'U') IS NOT NULL",Category.INSERTED,tableName.getFullNameWithoutDelimiter()));
        sqlBlockStatement.add(SqlString.createSqlStringFromString("BEGIN"                                       ,Category.INSERTED));
        sqlBlockStatement.add(SqlString.createSqlStringFromString("    DROP TABLE %s;"                         ,Category.INSERTED,tableName.getFullName()));
        sqlBlockStatement.add(SqlString.createSqlStringFromString("END;"                                        ,Category.INSERTED));
        sqlBlockStatement.add(SqlString.EMPTY_LINE);

        SqlCharacter sqlCharacter=tokenStatement.getFirstCharacter();
        sqlBlockStatement.setBackgroundColor(sqlCharacter.getBackgroundColor());
        sqlBlock.add(sqlBlockStatement);
    }

}
