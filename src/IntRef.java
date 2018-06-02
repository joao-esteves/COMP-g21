package src;

public class IntRef {

	public int val = 0;
	
	public IntRef(int maxVarNum) {
		val = maxVarNum;
	}
	
	@Override
	public String toString() {
		return "" + val;
	}
}
