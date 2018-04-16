package src;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileInputStream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SemanticTests {

	private static SimpleNode root;
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		String examplesRootDir = "../yal-eval/YalExamples/";
		FileInputStream input_file = new FileInputStream(examplesRootDir + "array1.yal");
        new Yal2jvm(input_file);
        root = Yal2jvm.Module();
	}

	@BeforeEach
	void setUp() throws Exception {
		
	}

	@Test
	void testModule() {
		root.checkSymbolsTable(null);
		fail("Not yet implemented");
	}

	@Test
	void testDeclaration() {
		fail("Not yet implemented");
	}

	@Test
	void testFunction() {
		fail("Not yet implemented");
	}

	@Test
	void testVarlist() {
		fail("Not yet implemented");
	}

	@Test
	void testStmtlst() {
		fail("Not yet implemented");
	}

	@Test
	void testStmt() {
		fail("Not yet implemented");
	}

	@Test
	void testLhs() {
		fail("Not yet implemented");
	}

	@Test
	void testRhs() {
		fail("Not yet implemented");
	}

	@Test
	void testArraySize() {
		fail("Not yet implemented");
	}

	@Test
	void testTerm() {
		fail("Not yet implemented");
	}

	@Test
	void testCallOrScalarAccess() {
		fail("Not yet implemented");
	}

	@Test
	void testExprtest() {
		fail("Not yet implemented");
	}

	@Test
	void testWhile() {
		fail("Not yet implemented");
	}

	@Test
	void testIf() {
		fail("Not yet implemented");
	}

	@Test
	void testArgumentList() {
		fail("Not yet implemented");
	}

	@Test
	void testArgument() {
		fail("Not yet implemented");
	}

	@Test
	void testArrayAccess() {
		fail("Not yet implemented");
	}

	@Test
	void testScalarAccess() {
		fail("Not yet implemented");
	}

	@Test
	void testIndex() {
		fail("Not yet implemented");
	}

	@Test
	void testElem() {
		fail("Not yet implemented");
	}

	@Test
	void testAssignRhs() {
		fail("Not yet implemented");
	}

	@Test
	void testArrayAssignRhs() {
		fail("Not yet implemented");
	}

	@Test
	void testSizeAssignRhs() {
		fail("Not yet implemented");
	}

	@Test
	void testIdArguments() {
		fail("Not yet implemented");
	}

	@Test
	void testTeste() {
		fail("Not yet implemented");
	}

	@Test
	void testYal2jvmInputStream() {
		fail("Not yet implemented");
	}

	@Test
	void testYal2jvmReader() {
		fail("Not yet implemented");
	}

}
