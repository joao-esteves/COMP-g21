package testsuite.codeOptimizationTests;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import src.Utils;
import src.yal2jvm;
import testsuite.Common;

class CodeOptimizationTests {
	
	
	private final String folder = "testsuite/codeOptimizationTests/";
	
	@AfterAll
	static void tearDownAfterClass() throws Exception {
		Common.clearFilesGenerated();
	}
	
	@BeforeEach
	public void beforeEach() throws Exception {
		Utils.resetLabels();
		yal2jvm.setMaxVars(0);
		yal2jvm.resetErrorsCounter();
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
		assertTrue(code.indexOf("iinc") != -1, "iinc not found");
		int numErrors = Common.generateClassFile(code,filename, folder);
		assertEquals(0, numErrors, "Errors generating class file");
		ArrayList<String> output = new ArrayList<String>();
		numErrors = Common.runCode(filename,output);
		assertEquals(0,numErrors, "Errors running class file");
		assertTrue(output.get(0).equals("1"),"Unexpected output");
	}
	
	@Test
	void ultimateArrayFill() {
		String filename = "ultimate_array_fill";
		String code = Common.getOptimizedCode(filename, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("1",output.get(0));
		assertEquals("2",output.get(1));
		assertEquals("3",output.get(2));
	}

	@Test
	void constPropagation1() {
		String filename = "const_propagation_1";
		String code = Common.getOptimizedCode(filename, folder);
		int numErrors = Common.generateClassFile(code, filename, folder);
		assertTrue(code.indexOf("bipush 6\n") > 0);
		assertEquals(0,numErrors);
		ArrayList<String> output = new ArrayList<String>();
		numErrors = Common.runCode(filename, output);
		assertEquals(0,numErrors);
		assertTrue(output.get(0).equals("6"));
	}
	
	@Test
	void constPropagation2() {
		String filename = "const_propagation_2";
		String code = Common.getOptimizedCode(filename, folder);
		int numErrors = Common.generateClassFile(code, filename, folder);
		assertTrue(code.indexOf("iconst_4") > 0);
		assertEquals(0,numErrors);
		ArrayList<String> output = new ArrayList<String>();
		numErrors = Common.runCode(filename, output);
		assertEquals(0,numErrors);
		assertTrue(output.get(0).equals("4"));
	}
	
	@Test
	void constPropagation3() {
		String fileToTest = "const_propagation_3";
		String code = Common.getOptimizedCode(fileToTest, folder);
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		assertEquals("6",output.get(0));
	}
	
	@Test
	void constPropagation4() {
		String fileToTest = "const_propagation_4";
		String code = Common.getOptimizedCode(fileToTest, folder);
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		
		// instruction tests
		String store = "iconst_2";
		assertTrue(code.indexOf(store) > 0);
		
		// output tests
		assertEquals("1",output.get(0));
		assertEquals("1",output.get(1));
		assertEquals("2",output.get(2));
	}
	
	@Test
	void constPropagation5() {
		String fileToTest = "const_propagation_5";
		String code = Common.getOptimizedCode(fileToTest, folder);
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		
		// instruction tests
		
		// output tests
		assertEquals("-1",output.get(0));
		assertEquals("1",output.get(1));
	}
	
	@Test
	void constPropagation6() {
		String fileToTest = "const_propagation_6";
		String code = Common.getOptimizedCode(fileToTest, folder);
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		
		// instruction tests
		
		// output tests
		assertEquals("2",output.get(0));
		assertEquals("2",output.get(1));
		assertEquals("2",output.get(2));
	}
	
	@Test
	void constFolding1() {
		String fileToTest = "const_folding_1";
		String code = Common.getOptimizedCode(fileToTest, folder);
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		
		// instruction tests
		String firstStore = "iconst_3\nistore";
		String finalStore = "bipush 6\nistore";
		assertTrue(code.indexOf(firstStore) != -1);
		assertTrue(code.indexOf(finalStore) != -1);
		int firstStoreIndex = code.indexOf(firstStore);
		int finalStoreIndex = code.indexOf(finalStore);
		assertTrue(firstStoreIndex < finalStoreIndex);
		
		// output tests
		assertEquals("3", output.get(0));
		assertEquals("2", output.get(1));
		assertEquals("6", output.get(2));
	}
	
	@Test
	void constFolding2() {
		String fileToTest = "const_folding_2";
		String code = Common.getOptimizedCode(fileToTest, folder);
		ArrayList<String> output = Common.createAndRun(code, fileToTest, folder);
		
		// instruction tests
		String firstStore = "iconst_2\nistore";
		String finalStore = "iconst_1\nistore";
		assertTrue(code.indexOf(firstStore) != -1);
		assertTrue(code.indexOf(finalStore) != -1);
		int firstStoreIndex = code.indexOf(firstStore);
		int finalStoreIndex = code.indexOf(finalStore);
		assertTrue(firstStoreIndex < finalStoreIndex);
		
		// output tests
		assertEquals("2", output.get(0));
		assertEquals("1", output.get(1));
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

	@Test
	void loopInversion2() {
		String filename = "loop_inversion_2";
		String code = Common.getOptimizedCode(filename, folder);
		int whileIfIndex = code.indexOf("if_icmpge while_0_out");
		int whileBeginIndex = code.indexOf("while_0_begin:");
		int whileInnerIfIndex = code.indexOf("if_icmpge while_1_out");
		int whileInnerBeginIndex = code.indexOf("while_1_begin:");
		int finalInnerIfIndex = code.indexOf("if_icmplt while_1_begin");
		int whileInnerOutLabel = code.indexOf("while_1_out:");
		int finalIfIndex = code.indexOf("if_icmplt while_0_begin");
		int whileOutLabel = code.indexOf("while_0_out:");
		assertTrue(whileIfIndex < whileBeginIndex);
		assertTrue(whileBeginIndex < whileInnerIfIndex);
		assertTrue(whileInnerIfIndex < whileInnerBeginIndex);
		assertTrue(whileInnerBeginIndex < finalInnerIfIndex);
		assertTrue(finalInnerIfIndex < whileInnerOutLabel);
		assertTrue(whileInnerOutLabel < finalIfIndex);
		assertTrue(finalIfIndex < whileOutLabel);
		ArrayList<String> output = Common.createAndRun(code,filename, folder);
		assertTrue(output.get(0).equals("10"));
		assertTrue(output.get(1).equals("5"));
	}
	
	@Test
	void negVariable() {
		String filename = "neg_variable";
		String code = Common.getOptimizedCode(filename, folder);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("2", output.get(0));
		assertEquals("-2", output.get(1));
		assertEquals("-5", output.get(2));
		assertEquals("5", output.get(3));
	}
	
	@Test
	void registerAllocation1() {
		String filename = "register_allocation_1";
		yal2jvm.setMaxVars(1);
		String code = Common.getOptimizedCode(filename, folder, true);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("1",output.get(0));
	}
	
	@Test
	void registerAllocation2() {
		String filename = "register_allocation_2";
		yal2jvm.setMaxVars(1);
		String code = Common.getOptimizedCode(filename, folder, false);
	}
	
	@Test
	void registerTest() {
		String filename = "register_test";
		yal2jvm.setMaxVars(1);
		String code = Common.getOptimizedCode(filename, folder, true);
		ArrayList<String> output = Common.createAndRun(code, filename, folder);
		assertEquals("8",output.get(0));
	}
}
