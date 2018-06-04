package src.graph;

import java.util.ArrayList;
import java.util.HashSet;

public class VertexAttr {

	@Override
	public String toString() {
		return "VertexAttr [deactivated=" + deactivated + ", color=" + color + ", connectedNodes=" + connectedNodes
				+ "]";
	}

	public boolean deactivated = false;
	public int color;
	public HashSet<Integer> connectedNodes = new HashSet<Integer>();
	
	public void connect(int node2) {
		connectedNodes.add(node2);
	}

	public void disconnect(Integer node) {
		this.connectedNodes.remove(node);
		
	}

}
