package lunartools.sqlrepeatabler.statements;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import lunartools.sqlrepeatabler.TestHelper;
import lunartools.sqlrepeatabler.core.model.DropTableStatementFactory;
import lunartools.sqlrepeatabler.core.model.SqlBlock;
import lunartools.sqlrepeatabler.core.model.SqlScript;
import lunartools.sqlrepeatabler.core.model.Statement;
import lunartools.sqlrepeatabler.core.processing.StatementTokenizer;

class DropTableStatementTest {
    private static final String TESTDATAFOLDER="/DropTableStatement/";
    private DropTableStatementFactory factory=new DropTableStatementFactory();

    @Test
    void nonDropTableIsNotAccepted() throws Exception {
        String filenameTestdata=	TESTDATAFOLDER+"NonDropTableLine_Testdata.sql";
        SqlScript sqlScript=SqlScript.createInstance(TestHelper.getResourceAsStringBuilder(filenameTestdata));
        StatementTokenizer statementTokenizer=sqlScript.consumeStatement();
        Statement statement=factory.createStatement(statementTokenizer);
        assertNull(statement);
    }

    @Test
    void dropTableIsAccepted() throws Exception{
        String filenameTestdata=	TESTDATAFOLDER+"DropTable_Testdata.sql";
        String filenameExpecteddata=TESTDATAFOLDER+"DropTable_Expected.sql";
        String expected=TestHelper.getCrStrippedResourceAsStringBuffer(filenameExpecteddata).toString();

        SqlScript sqlScript=SqlScript.createInstance(TestHelper.getResourceAsStringBuilder(filenameTestdata));
        StatementTokenizer statementTokenizer=sqlScript.consumeStatement();
        Statement statement=factory.createStatement(statementTokenizer);
        assertNotNull(statement);

        SqlBlock sqlBlock=new SqlBlock();
        statement.toSqlCharacters(sqlBlock);
        StringBuilder sb=sqlBlock.toStringBuilder();
        assertEquals(expected,TestHelper.removeCR(sb).toString());
    }
}
