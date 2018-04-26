/**
 * 
 */
package src;

/**
 * @author AnabelaSilva
 *
 */
public class Utils {

	/**
	 * Show the error message
	 * @param message
	 */
	public static void errorMessage(String message, TokenPosition errorPos) {
		System.out.println("Error at line " + errorPos.getLine() + ", col " + errorPos.getColumn() + ": " + message);
	}
	
	/**
	 * DEPRECATED. Still used temporarily.
	 * @param message
	 */
	public static void errorMessage(String message) {
		System.out.println(message);
	}
}
