package com.clickhouse.jdbc.internal;

import com.clickhouse.client.api.sql.SQLUtils;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.jdbc.DriverProperties;
import com.clickhouse.jdbc.internal.parser.antlr4.ClickHouseLexer;
import com.clickhouse.jdbc.internal.parser.antlr4.ClickHouseParser;
import com.clickhouse.jdbc.internal.parser.antlr4.ClickHouseParserBaseListener;
import com.clickhouse.jdbc.internal.parser.javacc.ClickHouseSqlParser;
import com.clickhouse.jdbc.internal.parser.javacc.ClickHouseSqlStatement;
import com.clickhouse.jdbc.internal.parser.javacc.ClickHouseSqlUtils;
import com.clickhouse.jdbc.internal.parser.javacc.JdbcParseHandler;
import com.clickhouse.jdbc.internal.parser.javacc.StatementType;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.IterativeParseTreeWalker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class SqlParserFacade {

    private static final Logger LOG = LoggerFactory.getLogger(SqlParserFacade.class);

    public abstract ParsedStatement parsedStatement(String sql);

    public abstract ParsedPreparedStatement parsePreparedStatement(String sql);

    private static class JavaCCParser extends SqlParserFacade {

        private final boolean processUseRolesExpr;

        public JavaCCParser(boolean saveRoles) {
            this.processUseRolesExpr = saveRoles;
        }

        @Override
        public ParsedStatement parsedStatement(String sql) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean isStmtWithResultSet(ClickHouseSqlStatement parsedStmt) {
            switch(parsedStmt.getStatementType()) {
                case SELECT:
                case SHOW:
                case EXPLAIN:
                case DESCRIBE:
                case EXISTS:
                case CHECK:
                case UNKNOWN:
                    return true;
                default:
                    return false;
            }
        }

        @Override
        public ParsedPreparedStatement parsePreparedStatement(String sql) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private List<String> processRoles(Map<String, String> settings) {
            String rolesCount = settings.get("_ROLES_COUNT");
            if (rolesCount != null) {
                int rolesCountInt = Integer.parseInt(rolesCount);
                ArrayList<String> roles = new ArrayList<>(rolesCountInt);
                boolean resetRoles = false;
                for (int i = 0; i < rolesCountInt; i++) {
                    String role = settings.get("_ROLE_" + i);
                    if (role.equalsIgnoreCase("NONE")) {
                        resetRoles = true;
                    }
                    roles.add(settings.get("_ROLE_" + i));
                }
                if (resetRoles) {
                    roles.clear();
                }
                return roles;
            }
            // no roles present
            return null;
        }

        public ClickHouseSqlStatement parse(String sql) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class ANTLR4Parser extends SqlParserFacade {

        protected final boolean processUseRolesExpr;

        public ANTLR4Parser(boolean saveRoles) {
            this.processUseRolesExpr = saveRoles;
        }

        @Override
        public ParsedStatement parsedStatement(String sql) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ParsedPreparedStatement parsePreparedStatement(String sql) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected ClickHouseParser parseSQL(String sql, ClickHouseParserBaseListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static class ParserErrorListener extends BaseErrorListener {

            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        static boolean isStmtWithResultSet(ClickHouseParser.QueryStmtContext stmtContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static List<String> processRolesExpr(ClickHouseParser.SetRoleStmtContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static class ParsedStatementListener extends ClickHouseParserBaseListener {

            private final ParsedStatement parsedStatement;

            private final boolean processSetRolesExpr;

            public ParsedStatementListener(ParsedStatement parsedStatement, boolean processSetRolesExpr) {
                this.parsedStatement = parsedStatement;
                this.processSetRolesExpr = processSetRolesExpr;
            }

            @Override
            public void visitErrorNode(ErrorNode node) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterQueryStmt(ClickHouseParser.QueryStmtContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterUseStmt(ClickHouseParser.UseStmtContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterSetRoleStmt(ClickHouseParser.SetRoleStmtContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        protected static class ParsedPreparedStatementListener extends ClickHouseParserBaseListener {

            protected final ParsedPreparedStatement parsedStatement;

            private final boolean processSetRolesExpr;

            public ParsedPreparedStatementListener(ParsedPreparedStatement parsedStatement, boolean processSetRolesExpr) {
                this.parsedStatement = parsedStatement;
                this.processSetRolesExpr = processSetRolesExpr;
            }

            @Override
            public void enterQueryStmt(ClickHouseParser.QueryStmtContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterUseStmt(ClickHouseParser.UseStmtContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterSetRoleStmt(ClickHouseParser.SetRoleStmtContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterColumnExprPrecedence3(ClickHouseParser.ColumnExprPrecedence3Context ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void visitErrorNode(ErrorNode node) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterInsertParameterFuncExpr(ClickHouseParser.InsertParameterFuncExprContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterAssignmentValuesList(ClickHouseParser.AssignmentValuesListContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterTableExprIdentifier(ClickHouseParser.TableExprIdentifierContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterInsertStmt(ClickHouseParser.InsertStmtContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            /**
             * Extracts database and table from parse tree using grammar structure.
             * Grammar: tableIdentifier = (databaseIdentifier DOT)? identifier
             * The grammar itself defines what's database vs table!
             *
             * Examples:
             *   table -> databaseIdentifier=null, identifier="table"
             *   db.table -> databaseIdentifier="db", identifier="table"
             *   a.b.c -> databaseIdentifier="a.b", identifier="c"
             */
            private void extractAndSetDatabaseAndTable(ClickHouseParser.TableIdentifierContext tableId) {
                if (tableId == null) {
                    return;
                }
                // Table is always the standalone identifier (last part)
                if (tableId.identifier() != null) {
                    parsedStatement.setTable(ClickHouseSqlUtils.unescape(tableId.identifier().getText()));
                }
                // Database is the databaseIdentifier part (if present)
                if (tableId.databaseIdentifier() != null) {
                    String database = tableId.databaseIdentifier().identifier().stream().map(id -> ClickHouseSqlUtils.unescape(id.getText())).collect(Collectors.joining("."));
                    parsedStatement.setDatabase(database);
                }
            }

            @Override
            public void enterDataClauseSelect(ClickHouseParser.DataClauseSelectContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterDataClauseValues(ClickHouseParser.DataClauseValuesContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void exitInsertParameterFuncExpr(ClickHouseParser.InsertParameterFuncExprContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }

    private static class ANTLR4AndParamsParser extends ANTLR4Parser {

        public ANTLR4AndParamsParser(boolean saveRoles) {
            super(saveRoles);
        }

        @Override
        public ParsedPreparedStatement parsePreparedStatement(String sql) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static class ParseStatementAndParamsListener extends ParsedPreparedStatementListener {

            public ParseStatementAndParamsListener(ParsedPreparedStatement parsedStatement, boolean processSetRolesExpr) {
                super(parsedStatement, processSetRolesExpr);
            }

            @Override
            public void enterColumnExprParam(ClickHouseParser.ColumnExprParamContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterCteUnboundColParam(ClickHouseParser.CteUnboundColParamContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterInsertParameter(ClickHouseParser.InsertParameterContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterFromClause(ClickHouseParser.FromClauseContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void enterViewParam(ClickHouseParser.ViewParamContext ctx) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }

    private static void parseParameters(String originalQuery, ParsedPreparedStatement stmt) {
        int len = originalQuery.length();
        for (int i = 0; i < len; i++) {
            char ch = originalQuery.charAt(i);
            if (ClickHouseUtils.isQuote(ch)) {
                i = ClickHouseUtils.skipQuotedString(originalQuery, i, len, ch) - 1;
            } else if (ch == '?') {
                int idx = ClickHouseUtils.skipContentsUntil(originalQuery, i + 2, len, '?', ':');
                if (idx < len && originalQuery.charAt(idx - 1) == ':' && originalQuery.charAt(idx) != ':' && originalQuery.charAt(idx - 2) != ':') {
                    i = idx - 1;
                } else {
                    stmt.appendParameter(i);
                }
            } else if (ch == ';') {
                continue;
            } else if (i + 1 < len) {
                char nextCh = originalQuery.charAt(i + 1);
                if ((ch == '-' && nextCh == ch) || (ch == '#')) {
                    i = ClickHouseUtils.skipSingleLineComment(originalQuery, i + 2, len) - 1;
                } else if (ch == '/' && nextCh == '*') {
                    i = ClickHouseUtils.skipMultiLineComment(originalQuery, i + 2, len) - 1;
                }
            }
        }
    }

    public enum SQLParser {

        /**
         * JavaCC used to determine sql type (SELECT, INSERT, etc.) and extract some information
         * Separate procedure parses sql for `?` parameter placeholders.
         */
        JAVACC,
        /**
         * ANTLR4 used to determine sql type (SELECT, INSERT, etc.) and extract some information and parameters
         */
        ANTLR4_PARAMS_PARSER,
        /**
         * ANTLR4 used to determine sql type (SELECT, INSERT, etc.), extract some information.
         * Separate procedure parses sql for `?` parameter placeholders.
         */
        ANTLR4
    }

    public static SqlParserFacade getParser(String name, JdbcConfiguration jdbcConfiguration) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
