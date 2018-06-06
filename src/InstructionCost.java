package src;

import java.util.HashMap;

/**
 * Maps instructions to their respective stack cost.
 * For example, a cost of "1" means the stack grows one item when the respective instruction is executed.
 * @author joaof
 *
 */
public class InstructionCost {
	
	private static final HashMap<String, Integer> instructionCost = new HashMap<String, Integer>();
	static {
		instructionCost.put("iconst", 1); //push int in [-1, 5]
		instructionCost.put("aconst_null", 1); //push null
		instructionCost.put("ldc", 1);
		instructionCost.put("iload", 1); //push scalar var
		instructionCost.put("aload", 1); //push arrayref var
		instructionCost.put("istore", -1); //pop scalar to var
		instructionCost.put("astore", -1); //pop arrayref to var
		instructionCost.put("iaload", -1); // push array elem
		instructionCost.put("iastore", -3); // store array elem
		instructionCost.put("bipush", 1); // push any byte
		instructionCost.put("sipush", 1); // push any short
		instructionCost.put("iadd", -1);
		instructionCost.put("isub", -1);
		instructionCost.put("imul", -1);
		instructionCost.put("idiv", -1);
		instructionCost.put("iand", -1);
		instructionCost.put("ior", -1);
		instructionCost.put("ixor", -1);
		instructionCost.put("ishl", -1); // shift left
		instructionCost.put("iushr", -1); // logical shift right
		instructionCost.put("ishr", -1); // arithmetic shift right
		instructionCost.put("iinc", 0); // sum const to variable
		instructionCost.put("newarray", 0); // length -> arrayref
		instructionCost.put("arraylength", 0); // arrayref -> array length
		instructionCost.put("getstatic", 1); // push global var
		instructionCost.put("putstatic", -1); // store global var
		instructionCost.put("if", -2); // compare two values
		instructionCost.put("pop",  -1); // pop stack without using popped value
	}
	
	@Deprecated
	public static Integer get(String instruction) {
		return instructionCost.get(instruction);
	}
	
	@Deprecated
	public static Integer getInvokeCost(int numArgs) {
		return -numArgs + 1;
	}
	
	public static void updateStackDepth(String instruction, IntRef currStackDepth, IntRef maxStackDepth) {
		currStackDepth.val += instructionCost.get(instruction);
		if (currStackDepth.val > maxStackDepth.val) {
			maxStackDepth.val = currStackDepth.val;
		}
	}
	
	public static void updateStackDepth_invoke(int numArgs, IntRef currStackDepth, IntRef maxStackDepth) {
		currStackDepth.val += -numArgs + 1;
		if (currStackDepth.val > maxStackDepth.val) {
			maxStackDepth.val = currStackDepth.val;
		}
	}
}
