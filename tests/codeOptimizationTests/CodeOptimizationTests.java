package tests.codeOptimizationTests;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import tests.Common;

class CodeOptimizationTests {
	
	
	private final String folder = "tests/codeOptimizationTests/";
	
	@AfterAll
	static void tearDownAfterClass() throws Exception {
		Common.clearFilesGenerated();
	}
	
	@Test
	void increment_positive_1() {
		String fileToTest = "increment_positive_1";
		String code = Common.getGeneratedCode(fileToTest, false, folder);
		assertTrue(code.indexOf("iinc 0 1") > 0,"iinc not detected in code");
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		assertTrue(output.get(0).equals("2"));
	}
	
	@Test
	void test1() {
		String fileToTest = "test1";
		String code = Common.getGeneratedCode(fileToTest, false, folder);
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		assertTrue(output.get(0).equals("9"));
	}
	
	@Test
	void increment_positive_2() {
		String fileToTest = "increment_positive_2";
		String code = Common.getGeneratedCode(fileToTest, false, folder);
		assertTrue(code.indexOf("iinc 0 1") > 0,"iinc not detected in code");
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		assertTrue(output.get(0).equals("2"));
	}
	
	@Test
	void increment_negative() {
		String fileToTest = "increment_negative";
		String code = Common.getGeneratedCode(fileToTest, false, folder);
		//System.out.println(code);
		assertTrue(code.indexOf("iinc 0 -1") > 0,"iinc not detected in code");
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		assertTrue(output.get(0).equals("0"));
	}
	
	@Test
	void increment_zero() {
		String fileToTest = "increment_zero";
		String code = Common.getGeneratedCode(fileToTest, false, folder);
		assertTrue(code.indexOf("iinc") == -1,"iinc detected in code");
		assertTrue(code.indexOf("iload_0\niconst_0\niadd\nistore_0") == -1,"inc by 0 should generate no instructions");
		ArrayList<String> output = Common.createAndRun(code,fileToTest, folder);
		assertTrue(output.get(0).equals("1"));
	}
	
	@Test
	void arrayFill1() {
		String filename = "arrayfill1";
		String code = Common.getOptimizedCode(filename, folder);
		//System.out.println(code);
		assertTrue(code.indexOf("iinc") != -1, "iinc not found");
		int numErrors = Common.generateClassFile(code,filename, folder);
		assertEquals(0, numErrors, "Errors generating class file");
		ArrayList<String> output = new ArrayList<String>();
		numErrors = Common.runCode(filename,output);
		assertEquals(0,numErrors, "Errors running class file");
		assertTrue(output.get(0).equals("1"),"Unexpected output");
	}

	@Test
	void constPropagation1() {
		String filename = "constant_prop_1";
		String code = Common.getOptimizedCode(filename, folder);
		assertTrue(code.indexOf("iconst_1\niconst_5\niadd") > 0);
		int numErrors = Common.generateClassFile(code, filename, folder);
		assertEquals(0,numErrors);
		ArrayList<String> output = new ArrayList<String>();
		numErrors = Common.runCode(filename, output);
		assertEquals(0,numErrors);
		assertTrue(output.get(0).equals("6"));
	}
	
	@Test
	void constPropagation2() {
		String filename = "constant_prop_2";
		String code = Common.getOptimizedCode(filename, folder);
		assertTrue(code.indexOf("bipush -1\niconst_5\niadd") > 0);
		int numErrors = Common.generateClassFile(code, filename, folder);
		assertEquals(0,numErrors);
		ArrayList<String> output = new ArrayList<String>();
		numErrors = Common.runCode(filename, output);
		assertEquals(0,numErrors);
		assertTrue(output.get(0).equals("4"));
	}
	
	@Test
	void constPropagation3() {
		String fileToTest = "constant_prop_3";
		String code = Common.getGeneratedCode(fileToTest, false, folder);
		System.out.println(code);
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		assertEquals("6",output.get(0));
	}
	
	@Test
	void loopInversion1() {
		String filename = "loop_inversion_1";
		String code = Common.getOptimizedCode(filename, folder);
		int whileIfIndex = code.indexOf("if_icmpge while_0_out");
		int whileBeginIndex = code.indexOf("while_0_begin:");
		int finalIfIndex = code.indexOf("if_icmplt while_0_begin");
		assertTrue(whileIfIndex < whileBeginIndex);
		assertTrue(whileBeginIndex < finalIfIndex);
		ArrayList<String> output = Common.createAndRun(code,filename, folder);
		assertTrue(output.get(0).equals("10"));
	}

}
