/**
 * 
 */
package src;

import java.util.ArrayList;
import java.util.BitSet;

/**
 * @author AnabelaSilva
 *
 */
public class Utils {

	private static int ifLabelNum = 0;
	private static int whileLabelNum = 0;
	
	public static void resetLabels() {
		ifLabelNum = 0;
		whileLabelNum = 0;
	}
	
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
	
	public static void jasminLoadConstant(StringBuilder file, int value, IntRef currStackDepth, IntRef maxStackDepth) {
		file.append(jasminLoadConstant(value,currStackDepth,maxStackDepth));
	}
	
	private static String jasminLoadConstant(int value, IntRef currStackDepth, IntRef maxStackDepth ) {
		if(value <= 5 && value >= 0) {
			InstructionCost.updateStackDepth("iconst", currStackDepth, maxStackDepth);
			return "iconst_"+ value + "\r\n";
		} else if(value == -1) {
			InstructionCost.updateStackDepth("iconst", currStackDepth, maxStackDepth);
			return "iconst_m1\r\n";
		} else if (value >= -128 && value < 128) {
			InstructionCost.updateStackDepth("bipush", currStackDepth, maxStackDepth);
			return "bipush "+ value + "\r\n";
		} else if(value >= -32768 && value < 32768){
			InstructionCost.updateStackDepth("sipush", currStackDepth, maxStackDepth);
			return "sipush " + value + "\r\n";
		} else {
			InstructionCost.updateStackDepth("ldc", currStackDepth, maxStackDepth);
			return "ldc " + value + "\r\n";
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
	public static String getIndexJasmin(String index, SymbolTable s, IntRef currStackDepth, IntRef maxStackDepth) {
		if (index.equals("not index")) {
			return "";
		}
		try{
			Integer value = Integer.parseInt(index);
			return jasminLoadConstant(value, currStackDepth, maxStackDepth);
		}catch(Exception e) {
		}
		Variable indexVar = s.get(index);
		if (indexVar == null) {
			InstructionCost.updateStackDepth("bipush", currStackDepth, maxStackDepth);
			return "bipush " + index + "\r\n";
		}
		InstructionCost.updateStackDepth("iload", currStackDepth, maxStackDepth);
		return indexVar.register > 3 ? "iload " + indexVar.register + "\r\n" : "iload_" + indexVar.register + "\r\n";
	}

	public static String getArraySizeJasmin(String size, SymbolTable parentTable, IntRef currStackDepth, IntRef maxStackDepth) {
		Variable sizeVar = parentTable.get(size);
		if (sizeVar == null) {
			return jasminLoadConstant(Integer.parseInt(size), currStackDepth, maxStackDepth);
		}

		if (sizeVar.register != -1) {
			if (sizeVar.isArray) {
				InstructionCost.updateStackDepth("aload", currStackDepth, maxStackDepth);
				InstructionCost.updateStackDepth("arraylength", currStackDepth, maxStackDepth);
				String aload = "aload" + (sizeVar.register > 3 ? " " : "_") + sizeVar.register + "\r\n";
				return aload + "arraylength\r\n";
			} else {
				InstructionCost.updateStackDepth("iload", currStackDepth, maxStackDepth);
				return "iload" + (sizeVar.register > 3 ? " " : "_") + sizeVar.register + "\r\n";
			}
		} else {
			String res = "getstatic " + Variable.moduleName + "/" + sizeVar.name + " ";
			if (sizeVar.isArray) {
				res += "[I\r\n";
				res += "arraylength\r\n";
			} else {
				res += "I\r\n";
			}
			return res;
		}
	}
	
	public static boolean isNumeric(String str) {  
	  try {  
	    Double.parseDouble(str);  
	  } catch (NumberFormatException nfe) {  
	    return false;  
	  }
	  return true;  
	}

	public static ArrayList<Integer> getSetBits(BitSet set) {
		ArrayList<Integer> indexes = new ArrayList<Integer>();
		for (int i = set.nextSetBit(0); i != -1; i = set.nextSetBit(i + 1)) {
		    indexes.add(i);
		}
		return indexes;
	}
}