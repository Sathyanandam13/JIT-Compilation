package lexer;

import java.util.ArrayList;
import java.util.List;

public class Lexer {

    private String input;
    private int pos = 0;

    public Lexer(String input) {
        this.input = input;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isWhitespace(c)) {
                pos++;
                continue;
            }

            if (Character.isDigit(c)) {
                tokens.add(number());
                continue;
            }

            if (Character.isLetter(c)) {
                tokens.add(identifier());
                continue;
            }

            switch (c) {
                case '+':
                    tokens.add(new Token(TokenType.PLUS, "+"));
                    pos++;
                    break;
                case '=':
                    tokens.add(new Token(TokenType.EQUAL, "="));
                    pos++;
                    break;
                case '{':
                    tokens.add(new Token(TokenType.LBRACE, "{"));
                    pos++;
                    break;
                case '}':
                    tokens.add(new Token(TokenType.RBRACE, "}"));
                    pos++;
                    break;
                default:
                    throw new RuntimeException("Unknown character: " + c);
            }
        }

        tokens.add(new Token(TokenType.EOF, ""));
        return tokens;
    }

    private Token number() {
        StringBuilder sb = new StringBuilder();
        while (pos < input.length() && Character.isDigit(input.charAt(pos))) {
            sb.append(input.charAt(pos++));
        }
        return new Token(TokenType.NUMBER, sb.toString());
    }

    private Token identifier() {
        StringBuilder sb = new StringBuilder();
        while (pos < input.length() && Character.isLetter(input.charAt(pos))) {
            sb.append(input.charAt(pos++));
        }

        String word = sb.toString();

        if (word.equals("var")) return new Token(TokenType.VAR, word);
        if (word.equals("loop")) return new Token(TokenType.LOOP, word);
        if (word.equals("print")) return new Token(TokenType.PRINT, word);

        return new Token(TokenType.IDENTIFIER, word);
    }
}