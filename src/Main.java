import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.Token;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        // Path to your test file
        String filePath = "Tests/test-001.cminus";

        try {
            // 1. Read the file into an ANTLR CharStream
            CharStream input = CharStreams.fromFileName(filePath);

            // 2. Instantiate your generated lexer
            CMinusMinusLexer lexer = new CMinusMinusLexer(input);

            System.out.printf("%-15s %-20s %s%n", "LINE:COL", "TOKEN TYPE", "LEXEME");
            System.out.println("--------------------------------------------------");

            // 3. Scan through all tokens until End-Of-File (EOF)
            Token token = lexer.nextToken();
            while (token.getType() != Token.EOF) {
                // Get the rule name (e.g., INT, ID, SEMICOLON)
                String tokenName = CMinusMinusLexer.VOCABULARY.getSymbolicName(token.getType());

                // If it's an unrecognized character or has no symbolic name
                if (tokenName == null) {
                    tokenName = CMinusMinusLexer.VOCABULARY.getDisplayName(token.getType());
                }

                String pos = token.getLine() + ":" + token.getCharPositionInLine();
                System.out.printf("%-15s %-20s '%s'%n", pos, tokenName, token.getText());

                token = lexer.nextToken();
            }

        } catch (IOException e) {
            System.err.println("Could not find or read file: " + filePath);
            System.err.println("Make sure it is placed in the project root folder!");
        }
    }
}