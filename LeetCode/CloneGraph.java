
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class CloneGraph {

    public NodeGraph cloneGraph(NodeGraph node) {
        HashMap<NodeGraph, NodeGraph> graph = new HashMap<>();

        LinkedList<NodeGraph> queue = new LinkedList<>();
        queue.add(node);
        NodeGraph newNode = new NodeGraph(node.val);
        graph.put(node, newNode);

        while (!queue.isEmpty()) {
            NodeGraph current = queue.removeFirst();
            List<NodeGraph> neighbors = current.neighbors;
            for (NodeGraph nodeGraph : neighbors) {
                if (!graph.containsKey(nodeGraph)) {
                    newNode = new NodeGraph(nodeGraph.val);
                    graph.put(nodeGraph, newNode);
                    queue.add(nodeGraph);
                }
                graph.get(current).neighbors.add(graph.get(nodeGraph));
            }
        }

        return graph.get(node);
    }
}
