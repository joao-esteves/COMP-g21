package testsuite.semanticTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import src.*;

class SemanticTests {

	private final String folder = "testsuite/semanticTests/";
	
	@BeforeEach
	public void beforeEach() throws Exception {
		yal2jvm.resetErrorsCounter();
	}
	
	
	private ArrayList<String> getSemanticErrorsFromFile(String filename) {
		SimpleNode root = getRootNodeFromFile(filename);
		if (root != null) {
			ArrayList<String> semanticErrors = new ArrayList<String>();
			root.checkSymbolsTable(null, semanticErrors);
			return semanticErrors;
		}
		return null;
	}
	
	private SimpleNode getRootNodeFromFile(String filename) {
		FileInputStream input_file = null;
		try {
			input_file = new FileInputStream(folder+filename);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		yal2jvm parser = new yal2jvm(input_file);
		try {
			return parser.Module();
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}
	void printList(Iterable<String> a) {
		a.forEach(i->System.out.println(i));
	}
	
	@Test
	void errorDeclareVariableInLoop() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error_declare_variable_in_loop.yal");
		printList(semanticErrors);
		assertEquals(1,semanticErrors.size(),"Expected 1 semantic errors");
	}
	
	
	@Test
	void errorArrayCompare() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error-array-compare.yal");
		printList(semanticErrors);
		assertEquals(1,semanticErrors.size(),"Expected 1 semantic errors");
	}
	
	
	@Test
	void errorResizeArray() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error-resize-array.yal");
		printList(semanticErrors);
		assertEquals(1,semanticErrors.size(),"Expected 1 semantic error");
	}
	@Test
	void igual() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("igual.yal");
		printList(semanticErrors);
		assertEquals(0,semanticErrors.size(),"Expected 0 semantic error");
	}
	
	@Test
	void errorSharedScope() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error-shared-scope.yal");
		printList(semanticErrors);
		assertEquals(1,semanticErrors.size(),"Expected 1 semantic error");
	}
	
	@Test
	void errorUninitializedOutput() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error-uninitialized-output.yal");
		printList(semanticErrors);
		assertEquals(1,semanticErrors.size(),"Expected 1 semantic error");
	}
	
	@Test
	void ultimateArrayFill() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("ultimate_array_fill.yal");
		printList(semanticErrors);
		assertEquals(0,semanticErrors.size(),"Expected 0 semantic errors");
	}

	@Test
	void functionsWithSameSignature_1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("functions_with_same_signature_1.yal");
		printList(semanticErrors);
		assertEquals(1,semanticErrors.size(),"Expected one semantic error");
	}
	
	@Test
	void functionsWithSameSignature_2() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("functions_with_same_signature_2.yal");
		printList(semanticErrors);
		assertEquals(0,semanticErrors.size(),"Expected zero semantic errors");
	}
	
	@Test
	void functionsWithSameSignature_3() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("functions_with_same_signature_3.yal");
		printList(semanticErrors);
		assertEquals(0,semanticErrors.size(),"Expected zero semantic errors");
	}
	
	@Test
	void partial_initialization_1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("partial_initialization_1.yal");
		//printArrayList(semanticErrors);
		assertEquals(3,semanticErrors.size(),"Expected three semantic errors");
	}
	
	@Test
	void partial_initialization_2() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("partial_initialization_2.yal");
		//printArrayList(semanticErrors);
		assertEquals(2,semanticErrors.size(),"Expected two semantic errors");
	}
	@Test
	void variableDefinedOnlyInsideIf() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error0.yal");
		assertEquals(1,semanticErrors.size(),"Expected one semantic error");
		String expectedErrorMsg = Utils.getErrorMsg(7);
		assertTrue(semanticErrors.get(0).startsWith(expectedErrorMsg));
	}

	@Test
	void duplicatedDeclaration() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error1.yal");
		assertEquals(1, semanticErrors.size());
	}

	@Test
	void initializeArrayWithArray() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error2.yal");
		assertEquals(1, semanticErrors.size());
	}

	@Test
	void changeArraySize() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error3.yal");
		printList(semanticErrors);
		assertEquals(1, semanticErrors.size());
	}

	@Test
	void variableTypeIsUndefined() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error4.yal");
		printList(semanticErrors);
		assertEquals(1, semanticErrors.size());
	}

	@Test
	void variableMayBeUnitialized() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error5.yal");
		assertEquals(1, semanticErrors.size());
		System.out.println(semanticErrors.get(0));
	}

	@Test
	void returnVariableIsScalar() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error6.yal");
		assertEquals(1, semanticErrors.size());
		System.out.println(semanticErrors.get(0));
	}

	@Test
	void returnVariableIsArray() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error7.yal");
		assertEquals(1, semanticErrors.size());
		System.out.println(semanticErrors.get(0));
	}



	@Test
	void checkIsNotArray() {
		ASTModule root = (ASTModule) getRootNodeFromFile("no_error1.yal");
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		assertEquals(false, root.table.get("a").isArray);
	}

	@Test
	void checkYouCanCallOtherFunctions() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("no_error2.yal");
		printList(semanticErrors);
		assertEquals(0, semanticErrors.size());
	}

	@Test
	void variableFromAnotherModule_1() {
		ASTModule root = (ASTModule) getRootNodeFromFile("no_error3.yal");
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		assertEquals(false, ((ASTFunction)root.children[0]).table.get("a").isArray);
	}

	@Test
	void variableFromAnotherModule_2() {
		ASTModule root = (ASTModule) getRootNodeFromFile("no_error4.yal");
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		assertEquals(true, ((ASTFunction)root.children[0]).table.get("a").isArray);
	}

	@Test
	void example1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("no_error5.yal");
		assertEquals(0, semanticErrors.size());
	}

	@Test
	void example2() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("no_error6.yal");
		printList(semanticErrors);
		assertEquals(0, semanticErrors.size());
	}

	@Test
	void initializeAllElementsOfArray() {
		ASTModule root = (ASTModule) getRootNodeFromFile("no_error7.yal");
		root.dump("");
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		assertEquals(true, ((ASTFunction)root.children[0]).table.get("a").isArray);
		printList(semanticErrors);
		assertEquals(0,semanticErrors.size());
	}

	@Test
	void sumConstantWithArrayElem() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("no_error8.yal");
		printList(semanticErrors);
		assertEquals(0, semanticErrors.size());
	}

	@Test
	void teste0() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste0.yal");
		assertEquals(0, semanticErrors.size());
	}
	@Test
	void teste1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste1.yal");
		this.printList(semanticErrors);
		assertEquals(1, semanticErrors.size());
	}
	@Test
	void teste2() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste2.yal");
		assertEquals(0, semanticErrors.size());
	}
	@Test
	void teste3() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste3.yal");
		assertEquals(1, semanticErrors.size());
		printList(semanticErrors);
	}
	
	@Test
	void teste4() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste4.yal");
		assertEquals(1, semanticErrors.size());
		printList(semanticErrors);
	}
	@Test
	void teste5() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste5.yal");
		assertEquals(0, semanticErrors.size());
	}
	@Test
	void teste7() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste7.yal");
		printList(semanticErrors);
		assertEquals(0, semanticErrors.size());
	}
	@Test
	void teste8() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste8.yal");
		printList(semanticErrors);

		assertEquals(2, semanticErrors.size());

	}
	@Test
	void teste9() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste9.yal");
		assertEquals(0, semanticErrors.size());
	}
	@Test
	void test_array_1() {
		ASTModule root = (ASTModule) getRootNodeFromFile("test_array_1.yal");
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		assertEquals(0, semanticErrors.size());
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file);
		byte data[] = file.toString().getBytes();
		Path p = Paths.get("test_array_1.j");
		try {
			Files.write(p, data);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	@Test
	void test_cond1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("cond1.yal");
		printList(semanticErrors);
		assertEquals(0, semanticErrors.size());
	}
	
	@Test
	void test_cond2() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("cond2.yal");
		assertEquals(0, semanticErrors.size());
	}
	
	@Test
	void call1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("call1.yal");
		assertEquals(1, semanticErrors.size());
	}
	
	@Test
	void static1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("static1_b.yal");
		assertEquals(0, semanticErrors.size());
	}
	
	@Test
	void array_or_scalar_test() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("array_or_scalar_test.yal");
		printList(semanticErrors);
		assertEquals(1, semanticErrors.size());
	}
	
	@Test
	void array_ref() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("array_ref.yal");
		assertEquals(0, semanticErrors.size());
	}
	@Test
	void arrayRet1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("arrayRet1.yal");
		assertEquals(0, semanticErrors.size());
	}
	@Test
	void array_size_test1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("array_size_test1.yal");
		assertEquals(1, semanticErrors.size());
	}@Test
	void assume_scalar_return_test() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("assume_scalar_return_test.yal");
		this.printList(semanticErrors);
		
		assertEquals(0, semanticErrors.size());
	}@Test
	void aval1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("aval1.yal");
		assertEquals(0, semanticErrors.size());
	}

	@Test
	void aval5() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("aval5.yal");
		this.printList(semanticErrors);
		assertEquals(0, semanticErrors.size());
	}
	
	

	@Test
	void call2() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("call2.yal");
		assertEquals(1, semanticErrors.size());
	}
	

	@Test
	void call_sum1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("call_sum1.yal");
		this.printList(semanticErrors);
		
		assertEquals(4, semanticErrors.size());
	}
	

	@Test
	void err1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("err1.yal");
		assertEquals(0, semanticErrors.size());
	}
	

	@Test
	void example() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("example.yal");
		this.printList(semanticErrors);
		assertEquals(0, semanticErrors.size());
	}
	

	@Test
	void globals_test1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("globals_test1.yal");
		assertEquals(0, semanticErrors.size());
	}
	

	@Test
	void if_else_test1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("if_else_test1.yal");
		assertEquals(1, semanticErrors.size());
		System.err.println(semanticErrors.get(0));
	}
	

	@Test
	void loop1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("loop1.yal");
		assertEquals(0, semanticErrors.size());
	}
	

	@Test
	void loop2() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("loop2.yal");
		assertEquals(0, semanticErrors.size());
	}
	

	@Test
	void partial_initialization_double() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("partial_initialization_double.yal");
		assertEquals(3, semanticErrors.size());
	}
	

	@Test
	void return_function() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("return_function.yal");
		printList(semanticErrors);
		assertEquals(3, semanticErrors.size());
	}
	

	@Test
	void size1() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("size1.yal");
		assertEquals(0, semanticErrors.size());
	}
	

	@Test
	void sumArrays() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("sumArrays.yal");
		this.printList(semanticErrors);
		
		assertEquals(2, semanticErrors.size());
	}
	

	@Test
	void teste1_erro() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste1_erro.yal");
		this.printList(semanticErrors);
		
		assertEquals(0, semanticErrors.size());
	}
	
	@Test
	void teste6() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("teste6.yal");
		assertEquals(1, semanticErrors.size());
	}
	
	@Test
	void callOtherModules() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("call_other_modules.yal");
		assertEquals(0, semanticErrors.size());
	}
	
	@Test
	void sumANegative() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("sum_negative.yal");
		assertEquals(0, semanticErrors.size());
	}
}
