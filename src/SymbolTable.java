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
	int lowestFreeVar = 0;

	public SymbolTable(SymbolTable parent) {
		this.parent = parent;
	}

	public boolean put(String key, Variable value, boolean isFunction, ArrayList<String> semanticErrorList,TokenPosition position) {
		String input = key;
		if (key == null) return false;
		if (isFunction) {
			key = functify(key);
			//System.out.println("SymbolTable: Adding function: " + key);
		}
		Variable previousVar = this.get(input, isFunction);
		if (previousVar == null) { // key isn't in table
			if (value.type == Variable.JJTFUNCTION || value.type == Variable.JJTARGUMENT
					|| value.type == Variable.JJTLEFTSIDE || value.type == Variable.JJTDECLARATION
					|| value.type == Variable.JJTRETURN) {
				mine.put(key, value);
				return value.isInitialized;
			}
			return false;
		} else { // key is in table
			//System.out.println("Key " + key + " is already in table");
			if (previousVar.isArray != value.isArray) { // if already exists in table with different type
				
				boolean x = (!value.isArray && value.type == Variable.JJTLEFTSIDE && previousVar.isInitialized);
				System.out.println(x);
				if (value.type != Variable.JJTCALL && !x || previousVar.mayBeUninitialized) { // if not specific case of filling array with a scalar value
					semanticErrorList.add(Utils.getErrorMsg("Error: " + previousVar.name + " can be either a scalar or an array.",position));
//					System.err.println(value);
//					System.err.println(previousVar);
				}
			}
			
			if (value.type == Variable.JJTDECLARATION) {
				semanticErrorList.add(Utils.getErrorMsg("Error: " + previousVar.name + " has been redeclared.",position));
			}
			if (value.type == Variable.JJTFUNCTION) {
				semanticErrorList.add(Utils.getErrorMsg(previousVar.name + " already exists.",position));
			}
	
			
			if (value.isInitialized) {
				previousVar.isInitialized = true;
				return true;
			}
			return false;
		}
	}

	public Variable get(String value, boolean isFunction) {
		String funcValue;
		if (isFunction) {
			funcValue = functify(value);
		} else {
			funcValue = value;
		}
		Variable res = mine.get(funcValue);
		if (res != null) {
			res.name = value;
			return res;
		}
		if (parent == null)
			return null;
		return parent.get(value, isFunction);
	}

	public void print() {
		System.out.println();
		mine.forEach((k, v) -> System.out.println("A chave " + k + " tem o valor " + v));
		if (parent != null) {
			parent.print();
		}
		System.out.println();
	}

	public void defineRegisters(int numberOfParameters) {
		Iterator<Entry<String, Variable>> it = mine.entrySet().iterator();
		while (it.hasNext()) {
			HashMap.Entry<String, Variable> pair = it.next();
			if (pair.getValue().register == null) {
				pair.getValue().register = numberOfParameters;
				numberOfParameters++;
			}
			// TODO: see Why? it.remove(); // avoids a ConcurrentModificationException
		}
		lowestFreeVar = numberOfParameters;
	}

	private static String functify(String name) {
		return "func_" + name;
	}

	@Override
	public SymbolTable clone() {
		SymbolTable res = new SymbolTable(null);
		res.mine = (HashMap<String, Variable>) this.mine.clone();
		res.parent = parent.clone();
		return res;
	}
}
