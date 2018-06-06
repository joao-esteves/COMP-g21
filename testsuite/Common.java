package testsuite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import jasmin.Main;
import src.ASTModule;
import src.ParseException;
import src.SimpleNode;
import src.Utils;
import src.Yal2jvm;

public class Common {
	
	private static ArrayList<File> filesGenerated = new ArrayList<File>();
	
	public static void clearFilesGenerated() {
		filesGenerated.forEach(f -> f.delete());
		filesGenerated.clear();
		System.out.println("Class files deleted");
	}
	
	public static SimpleNode getRootNodeFromFile(String filename, boolean optimized) throws FileNotFoundException {
		FileInputStream inputFile = new FileInputStream(filename);
		Yal2jvm parser = new Yal2jvm(inputFile);
		if (optimized) {
			Yal2jvm.setOptimized();
		}
		try {
			return parser.Module();
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	public static String getOptimizedCode(String filename, String folder) {
		return getGeneratedCode(filename, true, folder);
	}
	
	public static String getGeneratedCode(String filename, boolean optimized, String folder) {
		ASTModule root = null;
		try {
			root = (ASTModule) getRootNodeFromFile(folder + filename + ".yal", optimized);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			fail("File not found");
		}
		Utils.resetLabels();
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		semanticErrors.forEach(e->System.out.println(e));
		assertEquals(0, semanticErrors.size());
		
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file);
		return file.toString().replaceAll("\r", "");
	}
	
	public static String getOptimizedCode(String filename, String folder, Boolean expectedToWork) {
		ASTModule root = null;
		try {
			root = (ASTModule) getRootNodeFromFile(folder + filename + ".yal", true);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			fail("File not found");
		}
		Utils.resetLabels();
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		assertEquals(0, semanticErrors.size());
		StringBuilder file = new StringBuilder();
		boolean worked = root.createJasminFile(file);
		assertEquals(expectedToWork, worked);
		return file.toString().replaceAll("\r", "");
	}
	
	
	/**
	 * 
	 * @param code
	 * @param filename
	 * @param folder folder where .j is located
	 * @return Number of errors when generating class file with jasmin
	 */
	public static int generateClassFile(String code, String filename, String folder) {
		byte data[] = code.toString().getBytes();
		Path p = Paths.get(folder + filename + ".j");
		try {
			Files.write(p, data);
		} catch (IOException e) {
			e.printStackTrace();
		}

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PrintStream ps = new PrintStream(out);

		PrintStream console = System.err;
		System.setErr(ps);

		Main.main(new String[] {folder+filename+".j"});
		filesGenerated.add(new File(filename+".class"));
		
		System.setErr(console);
		ps.close();
		byte[] errors = out.toByteArray();
		String s = new String(errors).replace("\r", "").trim();
		if (s.isEmpty()) return 0;
		System.err.println(s);
		return s.split("\n").length;
	}
	
	public static int runCode(String filename, ArrayList<String> output) {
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
	public static ArrayList<String> createAndRun(String code, String filename, String folder) {
		int numOfErrors = Common.generateClassFile(code,filename, folder);
		assertEquals(0, numOfErrors,"Error generating class file");
		ArrayList<String> output = new ArrayList<String>();
		numOfErrors = Common.runCode(filename,output);
		assertEquals(0,numOfErrors);
		return output;
	}

}
