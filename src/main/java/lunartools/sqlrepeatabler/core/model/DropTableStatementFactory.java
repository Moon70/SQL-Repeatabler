package lunartools.sqlrepeatabler.core.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import lunartools.sqlrepeatabler.core.processing.StatementTokenizer;

public class DropTableStatementFactory extends StatementFactory{
    private static Logger logger = LoggerFactory.getLogger(DropTableStatementFactory.class);

    @Override
    public Statement createStatement(StatementTokenizer statementTokenizer) throws SqlParserException{
        if(!statementTokenizer.startsWithIgnoreCase(DropTableStatement.COMMAND)) {
            return null;
        }
        logger.debug("Statement: "+statementTokenizer.toString());

        statementTokenizer.setBackgroundColor(null);

        Token tokenStatement=statementTokenizer.nextToken(DropTableStatement.COMMAND);
        tokenStatement.setCategory(Category.STATEMENT);
        tokenStatement=tokenStatement.toUpperCase();

        statementTokenizer.stripWhiteSpaceLeft();
        TableName tableName=TableName.createInstanceByConsuming(statementTokenizer);
        logger.debug(tableName.toString());
        logger.warn("DROP TABLE statement found!");
        return new DropTableStatement(tokenStatement,tableName);
    }

}
