package src.math;

public interface Calculation {
	public int calculate(int op1, int op2);
}

class AddCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 + op2;
	}
}

class SubCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 - op2;
	}
}

class MulCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 * op2;
	}
}

class DivCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 / op2;
	}
}

/**
 * Shift left.
 *
 */
class ShlCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 << op2;
	}
}

/**
 * Arithmetic shift right.
 *
 */
class ShrArithmeticCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 >> op2;
	}
}

/**
 * Logic shift right.
 */
class ShrLogicCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 >>> op2;
	}
}

class AndCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 & op2;
	}
}

class OrCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 | op2;
	}
}

class XorCalculation implements Calculation {
	public int calculate(int op1, int op2) {
		return op1 ^ op2;
	}
}