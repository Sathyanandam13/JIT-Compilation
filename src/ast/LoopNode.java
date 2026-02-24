package ast;

import java.util.List;

public class LoopNode extends Node {

    public int count;
    public List<Node> body;

    public LoopNode(int count, List<Node> body) {
        this.count = count;
        this.body = body;
    }
}