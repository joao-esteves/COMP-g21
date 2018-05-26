package src;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jasmin.Main;



import java.io.Console;
import java.io.FileOutputStream;
import java.io.OutputStream;

class CodeGenerationTests {

	

	private SimpleNode getRootNodeFromFile(String filename) {
		FileInputStream input_file = null;
		try {
			input_file = new FileInputStream(filename);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return null;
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

	private Integer getErrorsInGeneratingCode(String filename) {
		SimpleNode root = getRootNodeFromFile("codeGenerationTest/" + filename + ".yal");
		if (root == null) {
			return null;
		}
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		StringBuilder file = new StringBuilder();
		root.createJasminFile(file);
		byte data[] = file.toString().getBytes();
		Path p = Paths.get("codeGenerationTest/" + filename + ".j");
		try {
			Files.write(p, data);
		} catch (IOException e) {
			e.printStackTrace();
		}

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PrintStream ps = new PrintStream(out);

		PrintStream console = System.err;
		System.setErr(ps);

		Main.main(new String[] {"codeGenerationTest/"+filename+".j"});

		System.setErr(console);
		ps.close();
		byte[] errors = out.toByteArray();
		String s = new String(errors);
		System.err.println(s);
		return s.split("\n").length;
	}
	
	private String runGeneratedCode(String filename, String method, Object[] ob) throws ClassNotFoundException, IOException {
		File file = new File(filename+".class");

		// load the compiled class
		URLClassLoader classLoader = URLClassLoader.newInstance(new URL[] { file.toURI().toURL() });
		Class<?> helloClass = classLoader.loadClass(filename);
		
		Class<?>[] args =  new Class[ob.length];
		for(int i = 0; i < ob.length; i++) {
			args[i] = ob[i].getClass();
			System.out.println("*"+args[i]+"*");
		}
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PrintStream ps = new PrintStream(out);

		PrintStream console = System.out;
		System.setOut(ps);

		Method helloMethod = null;
		try {
			helloMethod = helloClass.getDeclaredMethod(method, args);
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (SecurityException e) {
			e.printStackTrace();
		}
		try {
			helloMethod.invoke(null, ob);
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}


		System.setOut(console);
		ps.close();
		byte[] result = out.toByteArray();
		String s = new String(result);
		s = s.replaceAll("\r", "").replaceAll("\n", "");
		s.trim();

		return s;
	}

	@Test
	void array3() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("array3.yal");
		printArrayList(semanticErrors);
		assertEquals(0,semanticErrors.size(),"Expected zero semantic errors");
	}
	@Test
	void array4() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("array4.yal");
		printArrayList(semanticErrors);
		assertEquals(0,semanticErrors.size(),"Expected zero semantic errors");
	}
	@Test
	void array5() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("array5.yal");
		printArrayList(semanticErrors);
		assertEquals(0,semanticErrors.size(),"Expected zero semantic errors");
	}
	
	@Test
	void all_checkpoint_2() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("all.yal");
		printArrayList(semanticErrors);
		assertEquals(0,semanticErrors.size(),"Expected zero semantic errors");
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

	
	@Test
	void arrayFill1() {
		int i = getErrorsInGeneratingCode("arrayFill1");
		assertEquals(1, i, "Errors running Jasmin");
		String codeRes = null;
			try {
				codeRes = runGeneratedCode("arrayFill1", "main", new Object[] {new String[0]});
			} catch (Exception e) {
				e.printStackTrace();
			}
		assertEquals("1", codeRes, "Code is running wrong");
	}



	@Test
	void array1() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("array1");
		assertEquals(1,i,"Errors running Jasmin");

		String s = runGeneratedCode("array1","main", new Object[] {new String[0]});
		assertEquals("a: 0a: 1a: 2a: 3a: 4a: 5a: 6a: 7a: 8a: 9",s,"Code is running wrong");


	}
	@Test
	void array2() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("array2");
		assertEquals(1,i,"Errors running Jasmin");

		String s = runGeneratedCode("array2","main", new Object[] {new String[0]});
		assertEquals("sum of array elements = 16",s,"Code is running wrong");

	}
	@Test
	void aval1() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("aval1");
		assertEquals(1,i,"Errors running Jasmin");

		String s = runGeneratedCode("aval1","main", new Object[] {new String[0]});
		assertEquals("6",s,"Code is running wrong");

	}

	@Test
	void aval2() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("aval2");
		assertEquals(1,i,"Errors running Jasmin");
		String s = runGeneratedCode("aval2","main", new Object[] {new String[0]});
		assertEquals("223",s,"Code is running wrong");

	}@Test
	void aval3() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("aval3");
		assertEquals(1,i,"Errors running Jasmin");
		String s = runGeneratedCode("aval3","main", new Object[] {new String[0]});
		assertEquals("42",s,"Code is running wrong");

	}@Test
	void aval4() {
		int i = getErrorsInGeneratingCode("aval4");
		assertEquals(1,i,"Errors running Jasmin");
		//		TODO: necessita de read

	}@Test
	void aval5() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("aval5");
		assertEquals(1,i,"Errors running Jasmin");
		String s = runGeneratedCode("aval5","main", new Object[] {new String[0]});
		assertEquals("940",s,"Code is running wrong");

	}@Test
	void aval6() throws ClassNotFoundException, IOException {
		ArrayList<String> a = getSemanticErrorsFromFile("codeGenerationTest/aval6.yal");
		printArrayList(a);
		assertEquals(0, a.size(), "SEMANTICA");
		
		int i = getErrorsInGeneratingCode("aval6");
		assertEquals(1,i,"Errors running Jasmin");
		String s = runGeneratedCode("aval6","main", new Object[] {new String[0]});
		assertEquals("4",s,"Code is running wrong");

	}@Test
	void aval7() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("aval7");
		assertEquals(1,i,"Errors running Jasmin");
		String s = runGeneratedCode("aval7","main", new Object[] {new String[0]});
		assertEquals("2",s,"Code is running wrong");

	}@Test
	void aval8() {
		int i = getErrorsInGeneratingCode("aval8");
		assertEquals(1,i,"Errors running Jasmin");
		//TODO: read
	}

	@Test
	void library1() {
		int i = getErrorsInGeneratingCode("library1");
		assertEquals(1,i,"Errors running Jasmin");


	}
	@Test
	void max_array() {
		int i = getErrorsInGeneratingCode("max_array");
		assertEquals(1,i,"Errors running Jasmin");
	}
	@Test
	void max() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("max");
		assertEquals(1,i,"Errors running Jasmin");
		String s = runGeneratedCode("max","main", new Object[] {new String[0]});
		assertEquals("46",s,"Code is running wrong");
	}
	@Test
	void max1() {
		int i = getErrorsInGeneratingCode("max1");
		assertEquals(1,i,"Errors running Jasmin");
	}
	@Test
	void maxmin() {
		int i = getErrorsInGeneratingCode("maxmin");
		assertEquals(1,i,"Errors running Jasmin");


	}
	@Test
	void programa1() {
		int i = getErrorsInGeneratingCode("programa1");
		assertEquals(1,i,"Errors running Jasmin");
	}
	@Test
	void programa2() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("programa2");
		assertEquals(1,i,"Errors running Jasmin");
		String s = runGeneratedCode("programa2","main", new Object[] {new String[0]});
		assertEquals("first: 1last: 2first: 1last: 1",s,"Code is running wrong");

	}
	@Test
	void programa3() throws MalformedURLException, ClassNotFoundException {
		int i = getErrorsInGeneratingCode("programa3");
		assertEquals(1,i,"Errors running Jasmin");
	}
	@Test
	void sqrt() throws MalformedURLException, ClassNotFoundException {
		int i = getErrorsInGeneratingCode("sqrt");
		assertEquals(1,i,"Errors running Jasmin");
	}

	@Test
	void call1() throws MalformedURLException, ClassNotFoundException {
		int i = getErrorsInGeneratingCode("call1");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void static1() throws MalformedURLException, ClassNotFoundException {
		int i = getErrorsInGeneratingCode("static1_a");
		assertEquals(1, i, "Errors running Jasmin");
	}
	@Test
	void anabela() throws ClassNotFoundException, IOException {
		int i = getErrorsInGeneratingCode("anabela");
		assertEquals(1,i,"Errors running Jasmin");

		String s = runGeneratedCode("anabela","main", new Object[] {new String[0]});
		assertEquals("10",s,"Code is running wrong");

	}

}
