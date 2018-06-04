package src.graph;

import java.util.HashMap;
import java.util.HashSet;

public class VertexAttr {

	public VertexAttr(VertexAttr value) {
		color=value.color;
		connectedNodes = new HashSet<Integer>(value.connectedNodes);
	}

	public VertexAttr() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "VertexAttr [deactivated=" + deactivated + ", color=" + color + ", connectedNodes=" + connectedNodes
				+ "]";
	}

	public boolean deactivated = false;
	public Integer color = null;
	public HashSet<Integer> connectedNodes = new HashSet<Integer>();
	
	public void connect(int node2) {
		connectedNodes.add(node2);
	}

	public void disconnect(Integer node) {
		this.connectedNodes.remove(node);
		
	}

	public void color(HashMap<Integer, VertexAttr> mapCopy_used_to_create_map_again, int k) {
		for(int i = 0; i <= k; i++) {
			boolean flag = true;
			for(Integer entry: connectedNodes) {
				if(mapCopy_used_to_create_map_again.get(entry).color == null) {
					continue;
				}
				if(mapCopy_used_to_create_map_again.get(entry).color.intValue() == i) {
					flag = false;
					break;
				}
			}
			if(flag) {
				this.color = i;
				return;
			}
		}
	}

}
