/**
 * 
 */
package src;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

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

	public boolean put(String key, Variable value) {
		if(mine.get(key) == null) {
			if((value.type == Variable.JJTFUNCTION) 
					||(value.type == Variable.JJTARGUMENT)
					|| (value.type == Variable.JJTLEFTSIDE)
					|| (value.type == Variable.JJTDECLARATION)) {
				mine.put(key, value);
				if(value.isInitialized) {
					return true;
				}
				return false;
			}
			return false;
		} else {
//			TODO: do something
			return false;
		}
	}

	public Variable get(Object value) {
		Variable res = mine.get(value);
		if(res != null) return res;
		if(parent == null) return null;
		return parent.get(value);
	}
	
	public void print() {
		System.out.println();
		mine.forEach((k,v) -> System.out.println("A chave "+k+" tem o valor "+v));
		if(parent != null) { parent.print();}
		System.out.println();
	}

	public void defineRegisters(int numberOfParameters) {
		Iterator<Entry<String, Variable>> it = mine.entrySet().iterator();
		while (it.hasNext()) {
			HashMap.Entry<String, Variable> pair = it.next();
			if(pair.getValue().register != null)
				continue;
			pair.getValue().register = numberOfParameters;
			numberOfParameters++;
//TODO: see Why?	it.remove(); // avoids a ConcurrentModificationException
		}

	}

	@Override
	public SymbolTable clone() {
		SymbolTable res = new SymbolTable(null);
		res.mine = (HashMap<String, Variable>) this.mine.clone();
		res.parent = parent.clone();
		return res;
	}
}
