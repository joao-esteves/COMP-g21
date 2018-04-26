package src;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SemanticTests {

	private ArrayList readFile(String filename) {
		FileInputStream input_file = null;
		try {
			input_file = new FileInputStream("teste0.yal");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Yal2jvm parser = new Yal2jvm(input_file);
		try {
			SimpleNode root = parser.Module();
			ArrayList<String> semanticErrors = new ArrayList<String>();
			root.checkSymbolsTable(null, semanticErrors);
			return semanticErrors;
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@Test
	@DisplayName("Print hello world")
	void test0() {
		ArrayList<String> semanticErrors = readFile("teste0.yal");
		assert(semanticErrors.size() == 0);

	}
	
	@Test
	@DisplayName("Global variable initialized inside function")
	void test1()  {
		ArrayList<String> semanticErrors = readFile("teste1.yal");
	}
	
	@Test
	@DisplayName("Variables initialized inside if clause")
	void test2() {
		ArrayList<String> semanticErrors = readFile("teste2.yal");
	}
	
	@Test
	@DisplayName("Test if")
	void test3() {
		ArrayList<String> semanticErrors = readFile("teste3.yal");
	}
	
	@Test
	@DisplayName("Test if")
	void test4() {
		ArrayList<String> semanticErrors = readFile("teste4.yal");
	}
	
	@Test
	void testSumOfArays() {
		ArrayList<String> semanticErrors = readFile("sumArrays.yal");
	}

}
