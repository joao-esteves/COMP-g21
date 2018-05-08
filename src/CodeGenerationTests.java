package src;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.Console;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jasmin.Main;

class CodeGenerationTests {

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
			input_file = new FileInputStream("semantic_errors/"+filename);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Yal2jvm parser = new Yal2jvm(input_file);
		try {
			return parser.Module();
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}


	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	void printArrayList(ArrayList<String> a) {
		for (int i = 0; i < a.size(); i++) {
			System.out.println(a.get(i));
		}
	}

	@Test
	void variableDefinedOnlyInsideIf() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error0.yal");
		assertEquals(1,semanticErrors.size(),"Expected one semantic error");
		String expectedErrorMsg = Utils.getErrorMsg(7);
		assertTrue(semanticErrors.get(0).startsWith(expectedErrorMsg));
	}

	private Integer getErrosInGeneratingCode(String filename) {
		SimpleNode root = getRootNodeFromFile(filename+".yal");
		if (root == null) { 
			return null;
		}
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file);
		byte data[] = file.toString().getBytes();
		Path p = Paths.get(filename+".j");
		try {
			Files.write(p, data);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PrintStream ps = new PrintStream(out);
		
		PrintStream console = System.err;
		System.setErr(ps);

		Main.main(new String[] {filename+".j"});
		
		System.setErr(console);
		ps.close();
		byte[] errors = out.toByteArray();
		String s = new String(errors);
		
		return s.split("\n").length;
	}
}
