package codeOptimizationTests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import jasmin.Main;
import src.ASTModule;
import src.FileLowercaser;
import src.ParseException;
import src.SimpleNode;
import src.Utils;
import src.Yal2jvm;

class CodeOptimizationTests {
	
	private static ArrayList<File> filesGenerated = new ArrayList<File>();
	
	@AfterAll
	static void tearDownAfterClass() throws Exception {
		filesGenerated.forEach(f -> f.delete());
		System.out.println("Directory cleaned");
	}

	private SimpleNode getRootNodeFromFile(String filename) {
		PipedOutputStream outputStream = new PipedOutputStream();
		PipedInputStream inputStream = null;
		try {
			inputStream = new PipedInputStream(outputStream);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		File file = new File(filename);
		
		Thread fileLowercaser = new Thread(new FileLowercaser(file, outputStream));
		fileLowercaser.start();
		
		Yal2jvm parser = new Yal2jvm(inputStream);
		try {
			return parser.Module();
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	private String getOptimizedCode(String filename) {
		return getGeneratedCode(filename, true);
	}
	
	private String getGeneratedCode(String filename, boolean optimized) {
		ASTModule root = (ASTModule) getRootNodeFromFile("codeOptimizationTests/" + filename + ".yal");
		if (root == null) {
			return null;
		}
		root.dump("");
		Utils.resetLabels();
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		//root.printSymbolTable();
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file, optimized);
		return file.toString().replaceAll("\r", "");
	}
	/**
	 * 
	 * @param code
	 * @param filename
	 * @return Number of errors when generating class file with jasmin
	 */
	private int generateClassFile(String code, String filename) {
		byte data[] = code.toString().getBytes();
		Path p = Paths.get("codeOptimizationTests/" + filename + ".j");
		try {
			Files.write(p, data);
		} catch (IOException e) {
			e.printStackTrace();
		}

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PrintStream ps = new PrintStream(out);

		PrintStream console = System.err;
		System.setErr(ps);

		Main.main(new String[] {"codeOptimizationTests/"+filename+".j"});
		filesGenerated.add(new File(filename+".class"));

		System.setErr(console);
		ps.close();
		byte[] errors = out.toByteArray();
		String s = new String(errors).replace("\r", "").trim();
		if (s.isEmpty()) return 0;
		return s.split("\n").length;
	}
	
	private int runCode(String filename, ArrayList<String> output) {
		ArrayList<String> errArray = new ArrayList<String>();
		String line;
		try {
			Process p = Runtime.getRuntime().exec("java " + filename);
			BufferedReader ir = new BufferedReader( new InputStreamReader(p.getInputStream()));
			BufferedReader er = new BufferedReader( new InputStreamReader(p.getErrorStream()));
			while((line=ir.readLine())!=null) {
				if (output != null) {
					output.add(line);	
				}
			}
			while((line=er.readLine())!=null) {
				errArray.add(line);
				System.err.println(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return errArray.size();
	}
	/**
	 * 
	 * @param code
	 * @param filename
	 * @return Output of code when run
	 */
	private ArrayList<String> createAndRun(String code, String filename) {
		int numOfErrors = generateClassFile(code,filename);
		assertEquals(0, numOfErrors,"Error generating class file");
		ArrayList<String> output = new ArrayList<String>();
		numOfErrors = runCode(filename,output);
		assertEquals(0,numOfErrors);
		return output;
	}
	
	@Test
	void increment_positive_1() {
		String fileToTest = "increment_positive_1";
		String code = getOptimizedCode(fileToTest);
		assertTrue(code.indexOf("iinc 0 1") > 0,"iinc not detected in code");
		ArrayList<String> output = createAndRun(code,fileToTest);
		assertTrue(output.get(0).equals("2"));
	}
	
	@Test
	void increment_positive_2() {
		String fileToTest = "increment_positive_2";
		String code = getOptimizedCode(fileToTest);
		assertTrue(code.indexOf("iinc 0 1") > 0,"iinc not detected in code");
		ArrayList<String> output = createAndRun(code,fileToTest);
		assertTrue(output.get(0).equals("2"));
	}
	
	@Test
	void increment_negative() {
		String fileToTest = "increment_negative";
		String code = getOptimizedCode(fileToTest);
		//System.out.println(code);
		assertTrue(code.indexOf("iinc 0 -1") > 0,"iinc not detected in code");
		ArrayList<String> output = createAndRun(code,fileToTest);
		assertTrue(output.get(0).equals("0"));
	}
	
	@Test
	void increment_zero() {
		String fileToTest = "increment_zero";
		String code = getOptimizedCode(fileToTest);
		assertTrue(code.indexOf("iinc") == -1,"iinc detected in code");
		assertTrue(code.indexOf("iload_0\niconst_0\niadd\nistore_0") == -1,"inc by 0 should generate no instructions");
		ArrayList<String> output = createAndRun(code,fileToTest);
		assertTrue(output.get(0).equals("1"));
	}
	
	@Test
	void arrayFill1() {
		String filename = "arrayfill1";
		String code = getOptimizedCode(filename);
		//System.out.println(code);
		assertTrue(code.indexOf("iinc") != -1, "iinc not found");
		int numErrors = generateClassFile(code,filename);
		assertEquals(0, numErrors, "Errors generating class file");
		ArrayList<String> output = new ArrayList<String>();
		numErrors = runCode(filename,output);
		assertEquals(0,numErrors, "Errors running class file");
		assertTrue(output.get(0).equals("1"),"Unexpected output");
	}

	@Test
	void constPropagation1() {
		String filename = "constant_prop_1";
		String code = getOptimizedCode(filename);
		assertTrue(code.indexOf("iconst_1\niconst_5\niadd") > 0);
		int numErrors = generateClassFile(code, filename);
		assertEquals(0,numErrors);
		ArrayList<String> output = new ArrayList<String>();
		numErrors = runCode(filename, output);
		assertEquals(0,numErrors);
		assertTrue(output.get(0).equals("6"));
	}
	
	@Test
	void constPropagation2() {
		String filename = "constant_prop_2";
		String code = getOptimizedCode(filename);
		assertTrue(code.indexOf("bipush -1\niconst_5\niadd") > 0);
		int numErrors = generateClassFile(code, filename);
		assertEquals(0,numErrors);
		ArrayList<String> output = new ArrayList<String>();
		numErrors = runCode(filename, output);
		assertEquals(0,numErrors);
		assertTrue(output.get(0).equals("4"));
	}
	
	@Test
	void loopInversion1() {
		String filename = "loop_inversion_1";
		String code = getOptimizedCode(filename);
		int whileIfIndex = code.indexOf("if_icmpge while_0_out");
		int whileBeginIndex = code.indexOf("while_0_begin:");
		int finalIfIndex = code.indexOf("if_icmplt while_0_begin");
		assertTrue(whileIfIndex < whileBeginIndex);
		assertTrue(whileBeginIndex < finalIfIndex);
		ArrayList<String> output = createAndRun(code,filename);
		assertTrue(output.get(0).equals("10"));
	}

}
