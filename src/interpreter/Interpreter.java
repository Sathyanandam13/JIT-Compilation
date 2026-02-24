package interpreter;

import ast.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



public class Interpreter {

    private Map<String, Integer> memory = new HashMap<>();
    private Map<Node, Integer> executionCount = new HashMap<>();

    // Entry point
    public void execute(List<Node> program) {
        for (Node node : program) {
            visit(node);
        }
    }

    // Dispatcher
    private void visit(Node node) {

    executionCount.put(node, executionCount.getOrDefault(node, 0) + 1);

    if (node instanceof AssignNode) {
        visitAssign((AssignNode) node);
    } 
    else if (node instanceof PrintNode) {
        visitPrint((PrintNode) node);
    } 
    else if (node instanceof LoopNode) {
    visitLoop((LoopNode) node);
}
    else {
        throw new RuntimeException("Unknown node type");
    }
}

    private void visitAssign(AssignNode node) {
        int value = evaluate(node.expression);
        memory.put(node.variable, value);
    }

    private void visitPrint(PrintNode node) {
        int value = evaluate(node.expression);
        System.out.println(value);
    }
    private void visitLoop(LoopNode node) {

    for (int i = 0; i < node.count; i++) {
        for (Node stmt : node.body) {
            visit(stmt);
        }
    }
}

    // Expression evaluator
    private int evaluate(Node node) {

        if (node instanceof NumberNode) {
            return ((NumberNode) node).value;
        }

        if (node instanceof VariableNode) {
            String name = ((VariableNode) node).name;

            if (!memory.containsKey(name)) {
                throw new RuntimeException("Undefined variable: " + name);
            }

            return memory.get(name);
        }

        if (node instanceof BinaryOpNode) {
            BinaryOpNode bin = (BinaryOpNode) node;

            int left = evaluate(bin.left);
            int right = evaluate(bin.right);

            if (bin.operator.equals("+")) {
                return left + right;
            }
        }

        throw new RuntimeException("Invalid expression");
    }

    public void printHotspots() {
    System.out.println("\n--- Hotspot Report ---");

    for (Map.Entry<Node, Integer> entry : executionCount.entrySet()) {
        if (entry.getValue() > 1) {
            System.out.println(entry.getKey().getClass().getSimpleName()
                    + " executed " + entry.getValue() + " times");
        }
    }
}
}
