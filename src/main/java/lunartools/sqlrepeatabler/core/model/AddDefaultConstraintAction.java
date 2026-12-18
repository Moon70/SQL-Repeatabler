package lunartools.sqlrepeatabler.core.model;

public class AddDefaultConstraintAction extends AlterTableAction{
    private Token name;
    private Token defaultValue;
    private Token referencesColumn;

    public AddDefaultConstraintAction(Token name,Token defaultValue, Token referencesColumn) {
        super(new Token("ADD",Category.COMMAND),name);
        this.name=name;
        this.defaultValue=defaultValue;
        this.referencesColumn=referencesColumn;
    }

    @Override
    public void toSqlCharacters(SqlBlock sqlBlock,Token tokenStatement,TableName tableName){
        sqlBlock.add(SqlString.createSqlStringFromString("IF NOT EXISTS ("                      ,Category.INSERTED));
        sqlBlock.add(SqlString.createSqlStringFromString("    SELECT 1"                         ,Category.INSERTED));
        sqlBlock.add(SqlString.createSqlStringFromString("    FROM sys.default_constraints"     ,Category.INSERTED));
        sqlBlock.add(SqlString.createSqlStringFromString("    WHERE name = '%s'"                ,Category.INSERTED,getName().cloneWithoutDelimiters()));
        sqlBlock.add(SqlString.createSqlStringFromString(")"                                    ,Category.INSERTED));
        sqlBlock.add(SqlString.createSqlStringFromString("BEGIN"								,Category.INSERTED));
        sqlBlock.add(SqlString.createSqlStringFromString("    %s %s"							,Category.INSERTED,tokenStatement,tableName.getFullName()));
        sqlBlock.add(SqlString.createSqlStringFromString("        ADD CONSTRAINT %s DEFAULT %s FOR %s;"	,Category.INSERTED,getName(),defaultValue,referencesColumn));
        sqlBlock.add(SqlString.createSqlStringFromString("END;"									,Category.INSERTED));
    }

    public String toString() {
        return String.format("AddDDefaultConstraintAction: %s CONSTRAINT %s %s", getAction(),name,referencesColumn);
    }
}
