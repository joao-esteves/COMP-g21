package src;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SemanticTests {

	private SimpleNode readFile(String filename) {
		FileInputStream input_file = null;
		try {
			input_file = new FileInputStream("teste0.yal");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Yal2jvm parser = new Yal2jvm(input_file);
		try {
			return parser.Module();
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
		SimpleNode root = readFile("teste0.yal");
		root.checkSymbolsTable(null);
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file);
		System.out.println(file.toString());
	}
	
	@Test
	@DisplayName("Global variable initialized inside function")
	void test1()  {
		SimpleNode root = readFile("teste1.yal");
		root.checkSymbolsTable(null);
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file);
		System.out.println(file.toString());
	}
	
	@Test
	@DisplayName("Variables initialized inside if clause")
	void test2() {
		SimpleNode root = readFile("teste2.yal");
		root.checkSymbolsTable(null);
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file);
		System.out.println(file.toString());
	}
	
	@Test
	@DisplayName("Test if")
	void test3() {
		SimpleNode root = readFile("teste3.yal");
		root.checkSymbolsTable(null);
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file);
	}
	
	@Test
	@DisplayName("Test if")
	void test4() {
		SimpleNode root = readFile("teste4.yal");
		root.checkSymbolsTable(null);
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file);
		System.out.println(file.toString());
	}
	
	@Test
	void testSumOfArays() {
		SimpleNode root = readFile("sumArrays.yal");
		root.checkSymbolsTable(null);
	}

}
