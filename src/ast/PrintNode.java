package ast;

public class PrintNode extends Node {
    public Node expression;

    public PrintNode(Node expression) {
        this.expression = expression;
    }
}