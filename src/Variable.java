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
	
	public String name=null;
	public Integer type=null;
	public Boolean isArray=false;
	public Object value = null;
	public boolean isInitialized = false;
	
	public String toString() {
		String res = new String();
		res += "Nome: "+name + "Type: "+ type;
		return res;
	}

}
