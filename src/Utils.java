/**
 * 
 */
package src;

/**
 * @author AnabelaSilva
 *
 */
public class Utils {

	private static int ifLabelNum = 0;
	private static int whileLabelNum = 0;
	
	public static String getErrorMsg(String message, TokenPosition errorPos) {
		return "Error at line " + 
	errorPos.getLine() + ", col "
				+ errorPos.getColumn() + ": " + message;
	}
	
	/**
	 * Show the error message
	 * @param message
	 */
	public static void errorMessage(String message, TokenPosition errorPos) {
		System.out.println(getErrorMsg(message, errorPos));
	}
	
	/**
	 * Used for tests
	 * @param message
	 * @return
	 */
	public static String getErrorMsg(int line) {
		return "Error at line " + line;
	}
	
	/**
	 * DEPRECATED.
	 * @param message
	 * @return
	 */
	public static String getErrorMsg(String message) {
		return message;
	}
	
	/**
	 * DEPRECATED. Still used temporarily.
	 * @param message
	 */
	public static void errorMessage(String message) {
		System.out.println(message);
	}

	public static void jasminLoadConstant(StringBuilder file, String valueStr) {
		int value = Integer.parseInt(valueStr);
		if(value <= 5) {
			file.append("iconst_"+ value + "\r\n");
		} else {
			file.append("bipush "+ value + "\r\n");
		}
	}
	
	public static void jasminLoadConstant(StringBuilder file, int value) {
		if(value <= 5) {
			file.append("iconst_"+ value + "\r\n");
		} else {
			file.append("bipush "+ value + "\r\n");
		}
	}
	
	public static String jasminLoadConstant(int value) {
		if(value <= 5) {
			return "iconst_"+ value + "\r\n";
		} else {
			return "bipush "+ value + "\r\n";
		}
	}
	
	/**
	 * Returns an integer for 'if' labels and increments it in the backend,
	 * meaning the next time it's called it'll return the previous integer + 1.
	 * @return Unique positive or zero integer.
	 */
	public static int getNewIfLabelNum() {
		int res = ifLabelNum;
		ifLabelNum++;
		return res;
	}
	
	/**
	 * Returns an integer for 'while' labels and increments it in the backend,
	 * meaning the next time it's called it'll return the previous integer + 1.
	 * @return Unique positive or zero integer.
	 */
	public static int getNewWhileLabelNum() {
		int res = whileLabelNum;
		whileLabelNum++;
		return res;
	}
	
	/**
	 * Generates load index code for the given index name in the yal code, according to the passed symbol table.
	 * @param index Index name, be it a scalar variable or a constant.
	 * @param s Current symbol table.
	 * @return Generated code.
	 */
	public static String getIndexJasmin(String index, SymbolTable s) {
		if (index.equals("not index")) {
			return "";
		}
		try{
			Integer value = Integer.parseInt(index);
			return jasminLoadConstant(value);
		}catch(Exception e) {
		}
		Variable indexVar = s.get(index);
		if (indexVar == null) {
			return "bipush " + index + "\r\n";
		}
		return indexVar.register > 3 ? "iload " + indexVar.register + "\r\n" : "iload_" + indexVar.register + "\r\n";
	}

	public static String getArraySizeJasmin(String size, SymbolTable parentTable) {
		Variable sizeVar = parentTable.get(size);
		if (sizeVar == null) {
			return jasminLoadConstant(Integer.parseInt(size));
		}
		return "iload" + (sizeVar.register > 3 ? " " : "_") + sizeVar.register + "\r\n";
	}
	
	public static boolean isNumeric(String str) {  
	  try {  
	    double d = Double.parseDouble(str);  
	  } catch (NumberFormatException nfe) {  
	    return false;  
	  }
	  return true;  
	}
}