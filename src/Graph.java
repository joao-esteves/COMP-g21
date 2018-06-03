package src;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Undirected graph where each node is an Integer.
 */
public class Graph {
	
	private HashMap<Integer, ArrayList<Integer>> map = new HashMap<Integer, ArrayList<Integer>>();
	
	/**
	 * 
	 * @param numNodes
	 */
	public Graph(int numNodes) {
		for (int i = 0; i < numNodes; i++) {
			map.put(i, new ArrayList<Integer>());
		}
	}
	
	/**
	 * Adds edge between 2 nodes.
	 * @param node1
	 * @param node2
	 */
	public void connect(int node1, int node2) {
		map.get(node1).add(node2);
		map.get(node2).add(node1);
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
