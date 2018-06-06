package testsuite.codeGenerationTests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import src.Yal2jvm;
import testsuite.Common;

class CodeGenerationTests {
	
	private final static String folder = "testsuite/codeGenerationTests/";
	
	@AfterAll
	static void tearDownAfterClass() throws Exception {
		Common.clearFilesGenerated();
	}
	
	@BeforeEach
	public void beforeEach() {
		Yal2jvm.resetErrorsCounter();
	}

	@Test
	void callFunctionInsideLoop() {
		String filename = "call_function_inside_loop";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("10", output.get(0));
	}
	
	@Test
	void arrayRef() {
		String filename = "array_ref";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("8", output.get(0));
	}
	
	@Test
	void arrayCompare() throws ClassNotFoundException, IOException {
		String filename = "array_compare";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("2", output.get(0));
	}
	
	@Test
	void array1() throws ClassNotFoundException, IOException {
		String filename = "array1";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("a: 0", output.get(0));
		assertEquals("a: 5", output.get(5));
		assertEquals("a: 9", output.get(9));
	}
	
	@Test
	void array2() throws ClassNotFoundException, IOException {
		String filename = "array2";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("sum of array elements = 16", output.get(0));

	}
	@Test
	void aval1() throws ClassNotFoundException, IOException {
		String filename = "aval1";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("6", output.get(0));
	}

	@Test
	void aval3() throws ClassNotFoundException, IOException {
		String filename = "aval3";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("4",output.get(0));
		assertEquals("2",output.get(1));
	}
	
	@Test
	void aval4() {
		String filename = "aval4";
		Common.getGeneratedCode(filename, false, folder);
	}
	
	@Test
	void aval5() throws ClassNotFoundException, IOException {
		String filename = "aval5";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("9", output.get(0));
		assertEquals("40", output.get(1));
	}
	
	@Test
	void aval6() throws ClassNotFoundException, IOException {
		String filename = "aval6";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("4", output.get(0));

	}@Test
	void aval7() throws ClassNotFoundException, IOException {
		String filename = "aval7";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("2", output.get(0));

	}@Test
	void aval8() {
		String filename = "aval8";
		Common.getGeneratedCode(filename, false, folder);
	}

	@Test
	void library1() {
		String filename = "library1";
		Common.getGeneratedCode(filename, false, folder);
	}
	@Test
	void max_array() {
		String filename = "max_array";
		Common.getGeneratedCode(filename, false, folder);
	}
	@Test
	void max() throws ClassNotFoundException, IOException {
		String filename = "max";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("4", output.get(0));
		assertEquals("6", output.get(1));
	}
	@Test
	void max1() {
		String filename = "max1";
		Common.getGeneratedCode(filename, false, folder);
	}
	
	@Test
	void maxmin() {
		String filename = "maxmin";
		Common.getGeneratedCode(filename, false, folder);
	}
	
	@Test
	void programa1() {
		// cannot run because it invokes library 1
		String filename = "programa1";
		Common.getGeneratedCode(filename, false, folder);
	}
	@Test
	void programa2() throws ClassNotFoundException, IOException {
		String filename = "programa2";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("first: 1", output.get(0));
		assertEquals("last: 2", output.get(1));
		assertEquals("first: 1", output.get(2));
		assertEquals("last: 1", output.get(3));
	}
	
	@Test
	void programa3() throws MalformedURLException, ClassNotFoundException {
		String filename = "programa3";
		Common.getGeneratedCode(filename, false, folder);
	}
	@Test
	void sqrt() throws MalformedURLException, ClassNotFoundException {
		String filename = "sqrt";
		Common.getGeneratedCode(filename, false, folder);
	}

	@Test
	void static1() throws MalformedURLException, ClassNotFoundException {
		String filename = "static1";
		Common.getGeneratedCode(filename, false, folder);
	}
	
	@Test
	void arraySize() throws ClassNotFoundException, IOException {
		String filename = "array_size";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("10", output.get(0));

	}
	
	@Test
	void pushShort() {
		String filename = "push_short";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("256", output.get(0));
	}
	
	@Test
	void pushNegatives() {
		String filename = "push_negatives";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("-1", output.get(0));
		assertEquals("-128", output.get(1));
		assertEquals("-256", output.get(2));
	}
	
	@Test
	void negVariable1() {
		String filename = "neg_variable_1";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals( "2", output.get(0));
		assertEquals("-2", output.get(1));
		assertEquals("-5", output.get(2));
		assertEquals("5", output.get(3));
	}
	
	@Test
	void negVariable2() {
		String filename = "neg_variable_2";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals( "2", output.get(0));
		assertEquals("-2", output.get(1));
	}
	
	@Test
	void functionReturn() {
		String filename = "function_return";
		String code = Common.getGeneratedCode(filename, false, folder);
		assertTrue(code.indexOf("invokestatic io/read()I") != -1);
	}
	
	@Test
	void arrayFillGlobal1() {
		String filename = "array_fill_global_1";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals( "1", output.get(0));
		assertEquals( "1", output.get(1));
		assertEquals( "1", output.get(2));
	}
	
	@Test
	void arrayFillGlobal2() {
		String filename = "array_fill_global_2";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals( "1", output.get(0));
		assertEquals( "1", output.get(1));
		assertEquals( "1", output.get(2));
	}
	
	@Test
	void arrayFillGlobal3() {
		String filename = "array_fill_global_3";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals( "2", output.get(0));
	}
	
	@Test
	void ultimateArrayFill() {
		String filename = "ultimate_array_fill";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("1",output.get(0));
		assertEquals("2",output.get(1));
		assertEquals("3",output.get(2));
	}
	
	@Test
	void globalArrayAsArg() {
		String filename = "global_array_as_arg";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals( "0", output.get(0));
	}
	
	@Test
	void sumNegative() {
		String filename = "sum_negative";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals(output.get(0),"3");
	}

	@Test
	void callMain() {
		String filename = "call_main";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals(output.get(0),"call main");
		assertEquals(output.get(1),"call main");
	}
	
	@Test
	void constantRanges() {
		String filename = "constant_ranges";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals(output.get(0),"5");
		assertEquals(output.get(1),"-1");
		assertEquals(output.get(2),"6");
		assertEquals(output.get(3),"128");
		assertEquals(output.get(4),"-129");
		assertEquals(output.get(5),"32768");
		assertEquals(output.get(6), "-32769");
	}
	
	@Test
	void inputAsOutput() {
		String filename = "input_as_output";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals(output.get(0),"1");
	}
	
	@Test
	void nestedBranch() {
		String filename = "nested_branch";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals(output.get(0),"-1");
		assertEquals(output.get(1),"0");
		assertEquals(output.get(2),"1");
	}
	
	@Test
	void stackSize() {
		String filename = "stack_size";
		String code = Common.getGeneratedCode(filename, false, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals(output.get(0),"Greater");
	}
}