/**
 * 
 */
package src;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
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
		return (isFunction ? putFunction(key,value, semanticErrorList, position) : putVar(key, value, semanticErrorList, position));
	}
	
	private boolean putVar(String key, Variable var, ArrayList<String> semanticErrorList, TokenPosition pos) {
		if (key == null || var == null || semanticErrorList == null) return false;
		Variable previousVar = this.get(key);
		if (previousVar == null) { // key isn't in table
			if (var.type == Variable.JJTARGUMENT || var.type == Variable.JJTLEFTSIDE 
				|| var.type == Variable.JJTDECLARATION || var.type == Variable.JJTRETURN) {
				varTable.put(key, var);
				return var.isInitialized;
			}
			return false;
		} else { // key is in table
			boolean x = (!var.isArray && (var.type == Variable.JJTLEFTSIDE || var.type == Variable.JJTDECLARATION) && previousVar.isInitialized);
			if (previousVar.isArray != var.isArray) { // if already exists in table with different type
				if (var.type != Variable.JJTCALL && !x || previousVar.mayBeUninitialized) { // if not specific case of filling array with a scalar var
					semanticErrorList.add(Utils.getErrorMsg("Error: " + previousVar.name + " can be either a scalar or an array.",pos));
				}
			}
			if (var.type == Variable.JJTDECLARATION && (previousVar.isArray == var.isArray)) {
				semanticErrorList.add(Utils.getErrorMsg("Error: " + previousVar.name + " has been redeclared.",pos));
			}
			if (var.isInitialized) {
				previousVar.isInitialized = true;
				return true;
			}
		}
		return false;
	}

	private boolean putFunction(String key, Variable var, ArrayList<String> semanticErrorList, TokenPosition pos){
		if (key == null || var == null || semanticErrorList == null) return false;
		if (var.type != Variable.JJTFUNCTION) return false;
		Variable prevFunction = this.getFunction(key,var.parameters);
		if (prevFunction == null) {
			key = functify(key, var.parameters);
			funcTable.put(key ,var);
			return true;
		}
		semanticErrorList.add(Utils.getErrorMsg(prevFunction.name + " already exists.", pos));
		return false;
	}

	/**
	 * Only gets variables, not functions.
	 * @param value
	 * @return
	 */
	public Variable get(String value) {
		Variable res = varTable.get(value);
		if (res != null) {
			res.name = value;
			return res;
		}
		if (parent == null)
			return null;
		return parent.get(value);
	}
	
	private Variable getFunction(String funcName, ASTParameter parameters) {
		String funcKey = functify(funcName, parameters);
		Variable funcVar = funcTable.get(funcKey);
		if (funcVar != null) return funcVar;
		if (parent != null) {
			return parent.getFunction(funcName, parameters);
		}
		return null;
	}
	
	public Variable getFunction(String funcName, ASTCall parameters) {
		String funcKey = functify(funcName, parameters);
		return getFunction(funcKey);
	}
	
	private Variable getFunction(String funcKey) {
		Variable funcVar = funcTable.get(funcKey);
		if (funcVar != null) return funcVar;
		if (parent != null) {
			return parent.getFunction(funcKey);
		}
		return null;
	}
	
	private String functify(String name, ASTParameter astParameter) {
		String funcKey = "func_" + name + "_";
		if(astParameter != null) {
			funcKey += parametersToString(astParameter.children);
		}
		return funcKey;
	}
	
	private String functify(String name, ASTCall call) {
		String funcKey = "func_" + name + "_";
		if(call != null) {
			funcKey += parametersToString(call.children);
		}
		return funcKey;
	}
	
	private String parametersToString(SimpleNode[] parameters) {
		StringBuilder acc = new StringBuilder();
		if (parameters != null) {
			for (SimpleNode p : parameters) {
				boolean isArray;
				Variable var = get(p.name);
				isArray = var != null ? var.isArray : p.isArray;
				acc.append(isArray ? "a" : "s");
			}
		}
		return acc.toString();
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

	public void defineRegisters(int numberOfParameters) {
		Iterator<Entry<String, Variable>> it = varTable.entrySet().iterator();
		while (it.hasNext()) {
			HashMap.Entry<String, Variable> pair = it.next();
			Variable var = pair.getValue();
			if (var.register == null) {
				pair.getValue().register = numberOfParameters;
				numberOfParameters++;
			}
		}
		lowestFreeVar = numberOfParameters;
	}

	@SuppressWarnings("unchecked")
	@Override
	public SymbolTable clone() {
		SymbolTable res = new SymbolTable(null);
		res.varTable = (HashMap<String, Variable>) this.varTable.clone();
		res.funcTable = (HashMap<String, Variable>) this.funcTable.clone();
		res.parent = (parent != null ? parent.clone() : null);
		return res;
	}

	public final HashMap<String, Variable> getData() {
		return varTable;
	}

	/**
	 * Maps JVM variables to their respective Yal variables.
	 * It maps the "register" attribute of each Variable to their "name".
	 * @return New map.
	 */
	public HashMap<Integer, String> buildJvmVarMap() {
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		for (Map.Entry<String, Variable> elem : varTable.entrySet()) {
			map.put(elem.getValue().register, elem.getKey());
		}
		return map;
	}

	/**
	 * Checks if given variable name exists in variables' symbol table.
	 * @param name Variable name.
	 * @return True if exists, false otherwise.
	 */
	public boolean varExists(String name) {
		return get(name) != null;
	}
}
