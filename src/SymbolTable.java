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

	HashMap<String, Variable> varTable = new HashMap<String, Variable>();
	HashMap<String, Variable> funcTable = new HashMap<String, Variable>();
	SymbolTable parent;
	int lowestFreeVar = 0;

	public SymbolTable(SymbolTable parent) {
		this.parent = parent;
	}

	public boolean put(String key, Variable value, boolean isFunction, ArrayList<String> semanticErrorList,TokenPosition position) {
		if (key == null) return false;
		HashMap<String, Variable> table = isFunction ? funcTable : varTable;
		Variable previousVar = this.get(key, isFunction);
		if (previousVar == null) { // key isn't in table
			if (value.type == Variable.JJTFUNCTION || value.type == Variable.JJTARGUMENT
					|| value.type == Variable.JJTLEFTSIDE || value.type == Variable.JJTDECLARATION
					|| value.type == Variable.JJTRETURN) {
				table.put(key, value);
				return value.isInitialized;
			}
			return false;
		} else { // key is in table
			if (previousVar.isArray != value.isArray) { // if already exists in table with different type
				boolean x = (!value.isArray && value.type == Variable.JJTLEFTSIDE && previousVar.isInitialized);
				System.out.println(x);
				if (value.type != Variable.JJTCALL && !x || previousVar.mayBeUninitialized) { // if not specific case of filling array with a scalar value
					semanticErrorList.add(Utils.getErrorMsg("Error: " + previousVar.name + " can be either a scalar or an array.",position));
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
		HashMap<String, Variable> table = isFunction ? funcTable : varTable;
		Variable res = table.get(value);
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
		System.out.println("Variable table:");
		varTable.forEach((k, v) -> System.out.println("Key " + k + " has value " + v));
		System.out.println("Function table:");
		funcTable.forEach((k, v) -> System.out.println("Key " + k + " has value " + v));
		if (parent != null) {
			parent.print();
		}
		System.out.println();
	}

	//TODO: needs to iterate funcTable too? was iterating all before
	public void defineRegisters(int numberOfParameters) {
		Iterator<Entry<String, Variable>> it = varTable.entrySet().iterator();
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

//	private static String functify(String name) {
//		return "func_" + name;
//	}

	@SuppressWarnings("unchecked")
	@Override
	public SymbolTable clone() {
		SymbolTable res = new SymbolTable(null);
		res.varTable = (HashMap<String, Variable>) this.varTable.clone();
		res.funcTable = (HashMap<String, Variable>) this.funcTable.clone();
		res.parent = parent.clone();
		return res;
	}
}
