package ast;

public class BinaryOpNode extends Node {
    public Node left;
    public Node right;
    public String operator;

    public BinaryOpNode(Node left, String operator, Node right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }
}
