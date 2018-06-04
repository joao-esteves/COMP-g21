package src.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Stack;

/**
 * Undirected graph where each node is an Integer.
 */
public class Graph {

	private HashMap<Integer, VertexAttr> map = new HashMap<Integer, VertexAttr>();
	private HashMap<Integer, VertexAttr> mapCopy_used_to_create_map_again = new HashMap<Integer, VertexAttr>();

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

	public boolean coloring(int k) {
		Stack<Integer> stack = new Stack<Integer>();
		while(map.size()!=0) {
			Integer node = this.getNodeK(k);
			if(node == null) {
				return false;
			}
			stack.add(node);
			disconnect(node);
			map.remove(node);
		}
		System.out.println(mapCopy_used_to_create_map_again);
		System.err.println("STACK"+ stack);
		while(!stack.isEmpty()) {
			int node = stack.pop();
			mapCopy_used_to_create_map_again.get(node).color(mapCopy_used_to_create_map_again, k);
		}
		System.out.println(mapCopy_used_to_create_map_again);
		return true;
	}

	private HashMap<Integer, VertexAttr> copy(HashMap<Integer, VertexAttr> map2) {
		HashMap<Integer, VertexAttr> res = new HashMap<Integer, VertexAttr>();
		
		for(Entry<Integer, VertexAttr> entry: map2.entrySet()) {
			res.put(entry.getKey().intValue(), new VertexAttr(entry.getValue()));
		}
		return res;
	}

	private void disconnect(Integer node) {
		for(Integer entry : map.get(node).connectedNodes) {
			disconnect(node, entry);
		}
	}

	private void disconnect(int node, Integer integer) {
		map.get(node).disconnect(integer);
		map.get(integer).disconnect(node);

	}

	private Integer getNodeK(int k) {

		for (Entry<Integer, VertexAttr> entry : map.entrySet()) {
			if(entry.getValue().connectedNodes.size() < k) {
				return entry.getKey();
			}
		}
		return null;
	}

	public int getColor(int var) {
		return this.mapCopy_used_to_create_map_again.get(var).color;
	}

	public void addColor(Integer register) {
		this.mapCopy_used_to_create_map_again.get(register).color = register;
		
	}

	public void getCopy() {
		mapCopy_used_to_create_map_again = copy(map);
		
	}
}
