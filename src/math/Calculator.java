package src.math;

import java.util.HashMap;

public class Calculator {
	private static final HashMap<String, Calculation> m = new HashMap<String, Calculation>();
	static {
		m.put("+", new AddCalculation());
		m.put("-", new SubCalculation());
		m.put("*", new MulCalculation());
		m.put("/", new DivCalculation());
		m.put("<<", new ShlCalculation());
		m.put(">>", new ShrArithmeticCalculation());
		m.put(">>>", new ShrLogicCalculation());
		m.put("&", new AndCalculation());
		m.put("|", new OrCalculation());
		m.put("^", new XorCalculation());
	}
	
	public static int calculate(String op, int op1, int op2) {
		return m.get(op).calculate(op1, op2);
	}
}