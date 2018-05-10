/**
 * 
 */
package src;

import java.util.ArrayList;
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

	public boolean put(String key, Variable value, ArrayList<String> semanticErrorList) {
		if (this.get(key) == null) { // key isn't in table
			if (value.type == Variable.JJTFUNCTION
					|| value.type == Variable.JJTARGUMENT
					|| value.type == Variable.JJTLEFTSIDE
					|| value.type == Variable.JJTDECLARATION
					|| value.type == Variable.JJTRETURN) {
				mine.put(key, value);
				return value.isInitialized;
			}
			return false;
		} else { // key is in table
			Variable var = this.get(key);
			if(var.isArray != value.isArray) { // if already exists in table with different type
				if (value.type != Variable.JJTCALL && !(!value.isArray && value.type == Variable.JJTLEFTSIDE && var.isInitialized)) { // if not specific case of filling array with a scalar value
					semanticErrorList.add(Utils.getErrorMsg("Error: " + var.name + " can be either a scalar or an array."));
					System.err.println(value);
					System.err.println(var);
				}
			}
			if(value.type == Variable.JJTDECLARATION) {
				semanticErrorList.add(Utils.getErrorMsg("Error: " + var.name + " has been redeclared."));
			}
			if(value.isInitialized) {
				var.isInitialized = true;
				return true;
			}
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
			if(pair.getValue().register == null) {
				pair.getValue().register = numberOfParameters;
				numberOfParameters++;
			}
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
