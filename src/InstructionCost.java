package src;

import java.util.HashMap;

public class InstructionCost {
	
	private static final HashMap<String, Integer> instructionCost = new HashMap<String, Integer>();
	static {
		instructionCost.put("iconst", 1); //push int
		instructionCost.put("iload", 1); //push scalar var
		instructionCost.put("aload", 1); //push arrayref var
		instructionCost.put("istore", -1); //pop scalar to var
		instructionCost.put("astore", -1); //pop arrayref to var
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
//		instructionCost.put();
	}
	
	public static Integer get(String instruction) {
		
	}
}
