package src;

import java.util.ArrayList;

/**
 * 
 */

public class Variable {

	static final public int JJTMODULE = 0;
	static final public int JJTDECLARATION = 1;
	static final public int JJTFUNCTION = 2;
	static final public int JJTPARAMETER = 3;
	static final public int JJTTERM = 4;
	static final public int JJTBODY = 5;
	static final public int JJTASSIGN = 6;
	public static final int JJTRIGHTSIDE = 7;
	public static final int JJTLEFTSIDE = 8;
	public static final int JJTCALL = 9;
	public static final int JJTARGUMENT = 10;
	public static final int JJTIF = 11;
	public static final int JJTWHILE = 12;
	public static final int JJTSIZE = 13;
	public static final int JJTRETURN = 14;
	public static final Integer JJTCONDITION = 15;

	public String name=null;
	public Integer type=null;
	public Boolean isArray=null;
	public Object value = null;
	public Boolean isInitialized = false;
	public Boolean mayBeUninitialized = false;
	public Integer register = null;
	
	public Boolean valueChanged = false;


	public ASTParameter parameters;
	public static String moduleName;

	@Override
	public String toString() {
		return "Variable [name=" + name + ", type=" + type + ", isArray=" + isArray + ", value=" + value
				+ ", isInitialized=" + isInitialized + ", mayBeUninitialized=" + mayBeUninitialized + ", register="
				+ register + ", parameters=" + parameters + "]";
	}
	
//	public String toString() {
//		String res = new String();
//		res += "Type: "+ type;
//		if(this.isArray == null) {
//			res += " nullARRAY ";
//		} else {
//			if(this.isArray) {
//				res += " ARRAY ";
//			}
//		}
//		if(this.isInitialized) {
//			res += " Esta inicializado";
//		}
//		return res;
//	}

	public void checkArguments(int i, Variable arg, ArrayList<String> errorList) {
		if(this.type != JJTFUNCTION) {
			errorList.add(Utils.getErrorMsg("ERROR: not JJTFunction --> "+this.type));
			return;
		}
		if(parameters == null) { 
			errorList.add(Utils.getErrorMsg("ERROR: no parameters in function"));
			return;
		}
		if(parameters.children == null) { 
			errorList.add(Utils.getErrorMsg("ERROR: parameter without children"));
			return;
		}
		if(parameters.children[i] == null) {
			errorList.add(Utils.getErrorMsg("ERROR: argument is null"));
			return;
		}
		if(parameters.children[i].isArray != arg.isArray) {
			errorList.add(Utils.getErrorMsg("Error: array wrong"+ parameters.children[i].isArray +arg.isArray+arg.name));
			return;
		}
	}

	public boolean checkArgumentsList(int length, ArrayList<String> errorList) {
		if(parameters == null && length ==0) {
			return true;
		}
		if(parameters == null) return false;
		if(length != parameters.children.length) {
			errorList.add(Utils.getErrorMsg("Error: Expected "+parameters.children.length+" arguments, received "+length+" on call to "+name));
			return false;
		}
		return true;
	}

	public static Variable getInt(String valueStr) {
		int value = Integer.parseInt(valueStr);
		Variable a = new Variable();
		a.name = valueStr;
		a.value = value;
		a.isArray = false;
		return a;
	}

	/**
	 * Only propagated when compiler is in optimized mode
	 * and variable is a scalar whose value isn't changed after declaration.
	 * @return True if variable is propagated, false otherwise.
	 */
	public boolean isPropagated() {
		return Yal2jvm.isOptimized() && !isArray && !valueChanged && value != null;
	}

}
