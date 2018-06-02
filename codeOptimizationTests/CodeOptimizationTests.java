package codeOptimizationTests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.io.PrintStream;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import jasmin.Main;
import src.ASTModule;
import src.FileLowercaser;
import src.ParseException;
import src.SimpleNode;
import src.Yal2jvm;

class CodeOptimizationTests {
	
	private static ArrayList<File> filesGenerated = new ArrayList<File>();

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
	
	@Test
	void testiinc_positive() {
		String fileToTest = "iinc_positive";
		String code = getGeneratedCode(fileToTest);
		assertTrue(code.indexOf("iinc 0 1") > 0,"iinc not detected in code");
		int numOfErrors = generateClassFile(code,fileToTest);
		assertEquals(0, numOfErrors,"Error generating class file");
	}
	
	@Test
	void testiinc_negative() {
		String fileToTest = "iinc_negative";
		String code = getGeneratedCode(fileToTest);
		assertTrue(code.indexOf("iinc 0 -1") > 0,"iinc not detected in code");
		int numOfErrors = generateClassFile(code,fileToTest);
		assertEquals(0,numOfErrors,"error generating class file");
	}
	
	@Test
	void testiinc_zero() {
		String fileToTest = "iinc_zero";
		String code = getGeneratedCode(fileToTest);
		assertTrue(code.indexOf("iinc") == -1,"iinc detected in code");
		assertTrue(code.indexOf("iload_0\niconst_0\niadd\nistore_0") == -1,"inc by 0 should generate no instructions");
		int numOfErrors = generateClassFile(code,fileToTest);
		assertEquals(0,numOfErrors,"error generating class file");
	}

}
