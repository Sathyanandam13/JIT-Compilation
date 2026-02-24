import ast.Node;
import interpreter.Interpreter;
import java.util.List;
import lexer.*;
import optimizer.Optimizer;
import parser.Parser;
public class Main {

    public static void main(String[] args) {

        String code = "x = 0 loop 5 { x = x + 1 } print x";

        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();

        Parser parser = new Parser(tokens);
        
        List<Node> program = parser.parseProgram();

        Optimizer optimizer = new Optimizer();

program = optimizer.optimizeProgram(program);

Interpreter interpreter = new Interpreter();
interpreter.execute(program);
interpreter.printHotspots();


    }
}