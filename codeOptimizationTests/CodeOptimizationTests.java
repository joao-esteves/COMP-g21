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
	
	private String getGeneratedCode(String filename) {
		ASTModule root = (ASTModule) getRootNodeFromFile("codeOptimizationTests/" + filename + ".yal");
		if (root == null) {
			return null;
		}
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file, 0, 0, 0);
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
	
	@Test
	void testiinc_positive() {
		String fileToTest = "iinc_positive";
		String code = getGeneratedCode(fileToTest);
		assertTrue(code.indexOf("iinc 0 1") > 0,"iinc not detected in code");
		int numOfErrors = generateClassFile(code,fileToTest);
		assertEquals(0, numOfErrors,"Error generating class file");
		numOfErrors = runCode(fileToTest,null);
		assertEquals(0,numOfErrors);
	}
	
	@Test
	void testiinc_negative() {
		String fileToTest = "iinc_negative";
		String code = getGeneratedCode(fileToTest);
		assertTrue(code.indexOf("iinc 0 -1") > 0,"iinc not detected in code");
		int numOfErrors = generateClassFile(code,fileToTest);
		assertEquals(0,numOfErrors,"error generating class file");
		numOfErrors = runCode(fileToTest,null);
		assertEquals(0,numOfErrors);
	}
	
	@Test
	void testiinc_zero() {
		String fileToTest = "iinc_zero";
		String code = getGeneratedCode(fileToTest);
		assertTrue(code.indexOf("iinc") == -1,"iinc detected in code");
		assertTrue(code.indexOf("iload_0\niconst_0\niadd\nistore_0") == -1,"inc by 0 should generate no instructions");
		int numOfErrors = generateClassFile(code,fileToTest);
		assertEquals(0,numOfErrors,"error generating class file");
		numOfErrors = runCode(fileToTest,null);
		assertEquals(0,numOfErrors);
	}
	
	@Test
	void arrayFill1() {
		String filename = "arrayfill1";
		String code = getGeneratedCode(filename);
		//System.out.println(code);
		assertTrue(code.indexOf("iinc") != -1, "iinc not found");
		int numErrors = generateClassFile(code,filename);
		assertEquals(0, numErrors, "Errors generating class file");
		ArrayList<String> output = new ArrayList<String>();
		numErrors = runCode(filename,output);
		assertEquals(0,numErrors, "Errors running class file");
		assertEquals(output.get(0),"1","Unexpected output");
	}

}
