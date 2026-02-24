package parser;

import ast.*;
import java.util.ArrayList;
import java.util.List;
import lexer.Token;
import lexer.TokenType;

public class Parser {

    private List<Token> tokens;
    private int pos = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    private Token current() {
        return tokens.get(pos);
    }

    private void eat(TokenType type) {
        if (current().type == type) {
            pos++;
        } else {
            throw new RuntimeException(
                "Expected " + type + " but found " + current().type
            );
        }
    }

    // ------------------------
    // PROGRAM
    // ------------------------
    public List<Node> parseProgram() {
        List<Node> statements = new ArrayList<>();

        while (current().type != TokenType.EOF) {
            statements.add(statement());
        }

        return statements;
    }

    // ------------------------
    // STATEMENTS
    // ------------------------
    private Node statement() {

        if (current().type == TokenType.IDENTIFIER) {
            return assignment();
        }

        if (current().type == TokenType.PRINT) {
            return printStatement();

            
        }

        if (current().type == TokenType.LOOP) {
    return loopStatement();
}

        throw new RuntimeException("Invalid statement start: " + current().type);
    }

    // ------------------------
    // PRINT
    // ------------------------
    private Node printStatement() {
        eat(TokenType.PRINT);
        Node expr = expression();
        return new PrintNode(expr);
    }

    // ------------------------
    // ASSIGNMENT
    // ------------------------
    private Node assignment() {
        Token var = current();
        eat(TokenType.IDENTIFIER);

        eat(TokenType.EQUAL);

        Node expr = expression();

        return new AssignNode(var.value, expr);
    }

    // ------------------------
    // EXPRESSION
    // ------------------------
    private Node expression() {
        Node left = factor();

        while (current().type == TokenType.PLUS) {
            Token op = current();
            eat(TokenType.PLUS);

            Node right = factor();
            left = new BinaryOpNode(left, op.value, right);
        }

        return left;
    }

    // ------------------------
    // FACTOR
    // ------------------------
    private Node factor() {

        Token token = current();

        if (token.type == TokenType.NUMBER) {
            eat(TokenType.NUMBER);
            return new NumberNode(Integer.parseInt(token.value));
        }

        if (token.type == TokenType.IDENTIFIER) {
            eat(TokenType.IDENTIFIER);
            return new VariableNode(token.value);
        }

        throw new RuntimeException("Invalid factor: " + token.type);
    }

    private Node loopStatement() {

    eat(TokenType.LOOP);

    Token number = current();
    eat(TokenType.NUMBER);

    int count = Integer.parseInt(number.value);

    eat(TokenType.LBRACE);

    List<Node> body = new java.util.ArrayList<>();

    while (current().type != TokenType.RBRACE) {
        body.add(statement());
    }

    eat(TokenType.RBRACE);

    return new LoopNode(count, body);
}
}