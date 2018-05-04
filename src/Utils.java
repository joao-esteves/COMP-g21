/**
 * 
 */
package src;

/**
 * @author AnabelaSilva
 *
 */
public class Utils {

	private static int labelNum = 0;
	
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

	public static void jasminLoadConstant(StringBuilder file, int value) {
		if(value <= 5) {
			file.append("iconst_"+ value + "\r\n");
		} else {
			file.append("bipush "+ value + "\r\n");
		}
	}
	
	/**
	 * Returns an integer and increments it in the backend,
	 * meaning the next time it's called it'll return the previous integer + 1.
	 * @return Unique positive or zero integer.
	 */
	public static int getNewLabelNum() {
		int res = labelNum;
		labelNum++;
		return res;
	}
}