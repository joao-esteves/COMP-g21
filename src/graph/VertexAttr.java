package src.graph;

import java.util.ArrayList;

public class VertexAttr {

	public boolean deactivated = false;
	private ArrayList<Integer> connectedNodes = new ArrayList<Integer>();
	
	public void connect(int node2) {
		connectedNodes.add(node2);
	}

}
