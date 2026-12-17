import ast.PrintVisitor;
import ast.ProgramNode;
import generate.X86CodeGenerator;
import semantic.SemanticAnalyzer;
import semantic.SemanticError;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : "Tests/test-001.cminus";

        try {
            // Read input file
            CharStream input = CharStreams.fromFileName(filePath);

            // Lexical analysis (Lexer)
            CMinusMinusLexer lexer = new CMinusMinusLexer(input);

            // Token Stream
            CommonTokenStream tokens = new CommonTokenStream(lexer);

            // Syntax analysis (Parser)
            CMinusMinusParser parser = new CMinusMinusParser(tokens);

            // Begin parsing from root rule: program
            ParseTree tree = parser.program();

            // Check results
            if (parser.getNumberOfSyntaxErrors() == 0) {
                System.out.println(">>> Parsing Successful! No syntax errors found. <<<");
//                System.out.println("\nParse Tree (LISP format):");
//                System.out.println(tree.toStringTree(parser));
//
//                System.out.println("\n=== Visitor Traversal ===");
//                CMinusMinusPrintVisitor visitor = new CMinusMinusPrintVisitor();
//                visitor.visit(tree);
//
//                System.out.println("\n=== Listener Traversal ===");
//                ParseTreeWalker walker = new ParseTreeWalker();
//                CMinusMinusPrintListener listener = new CMinusMinusPrintListener();
//                walker.walk(listener, tree);

                System.out.println("\n=== Abstract Syntax Tree ===");
                ParseTreeWalker walker = new ParseTreeWalker();
                CMinusMinusASTListener astListener = new CMinusMinusASTListener();
                walker.walk(astListener, tree);

                ProgramNode program = astListener.getProgramNode();
                PrintVisitor astPrinter = new PrintVisitor();
                astPrinter.print(program);

                System.out.println("\n=== Semantic Analysis ===");
                SemanticAnalyzer semanticAnalyzer = new SemanticAnalyzer();
                List<SemanticError> semanticErrors = semanticAnalyzer.analyze(program);
                if (semanticErrors.isEmpty()) {
                    System.out.println(">>> Semantic Analysis Successful! No semantic errors found. <<<");

                    System.out.println("\n=== Generated x86 Assembly ===");
                    X86CodeGenerator codeGenerator = new X86CodeGenerator();
                    String assembly = codeGenerator.generate(program);
                    System.out.println(assembly);

                    Path asmOutPath = buildAsmOutputPath(filePath);
                    Files.createDirectories(asmOutPath.getParent());
                    Files.writeString(asmOutPath, assembly);
                    System.out.println(">>> Assembly written to: " + asmOutPath + " <<<");
                } else {
                    System.err.println(">>> Semantic Analysis Failed with " + semanticErrors.size() + " error(s): <<<");
                    for (SemanticError error : semanticErrors) {
                        System.err.println("  " + error);
                    }
                }
            } else {
                System.err.println(">>> Parsing Failed with " + parser.getNumberOfSyntaxErrors() + " error(s). <<<");
            }

        } catch (IOException e) {
            System.err.println("Could not find or read file: " + filePath);
            System.err.println("Make sure it is placed in the project root folder!");
        }
    }

    private static Path buildAsmOutputPath(String inputFilePath) {
        String fileName = Path.of(inputFilePath).getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');
        String baseName = dotIndex > 0 ? fileName.substring(0, dotIndex) : fileName;
        return Path.of("out", "asm", baseName + ".asm");
    }
}
