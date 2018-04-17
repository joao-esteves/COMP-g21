/**
 * 
 */
package src;

import java.util.HashMap;

/**
 * @author anabela
 *
 */
public class SymbolTable {

	HashMap<String, Variable> mine = new HashMap<String, Variable>();
	SymbolTable parent;

	public SymbolTable(SymbolTable parent) {
		this.parent = parent;
	}

	public void put(String key, Variable value) {
		if((value.type == Variable.JJTFUNCTION) || (value.type == Variable.JJTLEFTSIDE) ) {
			mine.put(key, value);
		}
	}

	public Variable get(Object value) {
		Variable res = mine.get(value);
		if(res != null) return res;
		if(parent == null) return null;
		return parent.get(value);
	}
	
	public void print() {
		mine.forEach((k,v) -> System.out.println("A chave "+k+" tem o valor "+v));
		if(parent != null) { parent.print();}
	}
}
