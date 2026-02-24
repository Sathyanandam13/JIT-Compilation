package optimizer;

import ast.*;

import java.util.ArrayList;
import java.util.List;

public class Optimizer {

    public List<Node> optimizeProgram(List<Node> program) {

        List<Node> optimized = new ArrayList<>();

        for (Node node : program) {
            optimized.add(optimize(node));
        }

        return optimized;
    }

    private Node optimize(Node node) {

        if (node instanceof AssignNode) {
            AssignNode assign = (AssignNode) node;
            return new AssignNode(assign.variable, optimize(assign.expression));
        }

        if (node instanceof PrintNode) {
            PrintNode print = (PrintNode) node;
            return new PrintNode(optimize(print.expression));
        }

        if (node instanceof LoopNode) {
            LoopNode loop = (LoopNode) node;

            List<Node> newBody = new ArrayList<>();
            for (Node n : loop.body) {
                newBody.add(optimize(n));
            }

            return new LoopNode(loop.count, newBody);
        }

        if (node instanceof BinaryOpNode) {

            BinaryOpNode bin = (BinaryOpNode) node;

            Node left = optimize(bin.left);
            Node right = optimize(bin.right);

            // CONSTANT FOLDING
            if (left instanceof NumberNode && right instanceof NumberNode) {

                int l = ((NumberNode) left).value;
                int r = ((NumberNode) right).value;

                if (bin.operator.equals("+")) {
                    return new NumberNode(l + r);
                }
            }

            return new BinaryOpNode(left, bin.operator, right);
        }

        return node;
    }
}