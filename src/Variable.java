package src;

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


	public ASTParameter parameters;
	public static String moduleName;

	public String toString() {
		String res = new String();
		res += "Type: "+ type;
		if(this.isArray == null) {
			res += " nullARRAY ";
		} else {
			if(this.isArray) {
				res += " ARRAY ";
			}
		}
		if(this.isInitialized) {
			res += " Esta inicializado";
		}
		return res;
	}

	public void checkArguments(int i, Variable arg) {
		if(this.type != JJTFUNCTION) {
			Utils.errorMessage("ERROR: not JJTFunction --> "+this.type);
			return;
		}
		if(parameters == null) { 
			Utils.errorMessage("ERROR: no parameters in function");
			return;
		}
		if(parameters.children == null) { 
			Utils.errorMessage("ERROR: parameter without children");
			return;
		}
		if(parameters.children[i] == null) {
			Utils.errorMessage("ERROR: argument is null");
			return;
		}
		if(parameters.children[i].isArray != arg.isArray) {
			Utils.errorMessage("Error: array wrong"+ parameters.children[i].isArray +arg.isArray+arg.name);
			return;
		}
	}

	public boolean checkArgumentsList(int length) {
		if(parameters == null && length ==0) {
			return true;
		}
		if(parameters == null) return false;
		if(length != parameters.children.length) {
			Utils.errorMessage("Not enougth variables!!!!!!!!!!! ");
			return false;
		}
		return true;
	}

}
