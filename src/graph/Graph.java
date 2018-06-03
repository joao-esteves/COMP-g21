package src.graph;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Undirected graph where each node is an Integer.
 */
public class Graph {
	
	private HashMap<Integer, VertexAttr> map = new HashMap<Integer, VertexAttr>();
	
	/**
	 * Builds Graph with a certain number of nodes with ID's in [0, numNodes-1].
	 * @param numNodes
	 */
	public Graph(int numNodes) {
		for (int i = 0; i < numNodes; i++) {
			map.put(i, new VertexAttr());
		}
	}
	
	/**
	 * Adds edge between 2 nodes.
	 * @param node1
	 * @param node2
	 */
	public void connect(int node1, int node2) {
		map.get(node1).connect(node2);
		map.get(node2).connect(node1);
	}
	
	/**
	 * Connect every pair of nodes given.
	 * @param nodes Nodes to inter-connect.
	 */
	public void connectNodes(ArrayList<Integer> nodes) {
		for (int i = 0; i < nodes.size(); i++) {
			for (int j = i + 1; j < nodes.size(); j++) {
				connect(nodes.get(i), nodes.get(j));
			}
		}
	}
}
