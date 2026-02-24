package ast;

public class AssignNode extends Node {
    public String variable;
    public Node expression;

    public AssignNode(String variable, Node expression) {
        this.variable = variable;
        this.expression = expression;
    }
}
