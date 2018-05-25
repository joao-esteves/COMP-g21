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

	@Test
	void array1() {
		int i = getErrorsInGeneratingCode("array1");
		assertEquals(1, i, "Errors running Jasmin");

	}

	@Test
	void array2() {
		int i = getErrorsInGeneratingCode("array2");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void arrayFill1() {
		int i = getErrorsInGeneratingCode("arrayFill1");
		assertEquals(1, i, "Errors running Jasmin");
		int codeRes = 0;
		try {
			codeRes = runGeneratedCode("arrayFill1", "main");
		} catch (MalformedURLException | ClassNotFoundException | NoSuchMethodException | SecurityException
				| IllegalAccessException | IllegalArgumentException | InvocationTargetException
				| InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		assertEquals(1, codeRes, "Code is running wrong");
	}

	@Test
	void aval1() {
		int i = getErrorsInGeneratingCode("aval1");
		assertEquals(1, i, "Errors running Jasmin");
		try {
			assertEquals(6,runGeneratedCode("aval1","main"),"Code is running wrong");
		} catch (MalformedURLException | ClassNotFoundException |
				NoSuchMethodException | SecurityException
				| IllegalAccessException | IllegalArgumentException |
				InvocationTargetException
				| InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Test
	void anabela() {
		int i = getErrorsInGeneratingCode("anabela");
		assertEquals(1, i, "Errors running Jasmin");
		try {
			assertEquals(10, runGeneratedCode("anabela", "main"), "Code is running wrong");
		} catch (MalformedURLException | ClassNotFoundException | NoSuchMethodException | SecurityException
				| IllegalAccessException | IllegalArgumentException | InvocationTargetException
				| InstantiationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void aval2() {
		int i = getErrorsInGeneratingCode("aval2");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void aval3() {
		int i = getErrorsInGeneratingCode("aval3");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void aval4() {
		int i = getErrorsInGeneratingCode("aval4");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void aval5() {
		int i = getErrorsInGeneratingCode("aval5");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void aval6() {
		int i = getErrorsInGeneratingCode("aval6");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void aval7() {
		int i = getErrorsInGeneratingCode("aval7");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void aval8() {
		int i = getErrorsInGeneratingCode("aval8");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void library1() {
		int i = getErrorsInGeneratingCode("library1");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void max_array() {
		int i = getErrorsInGeneratingCode("max_array");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void max() {
		int i = getErrorsInGeneratingCode("max");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void max1() {
		int i = getErrorsInGeneratingCode("max1");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void maxmin() {
		int i = getErrorsInGeneratingCode("maxmin");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void programa1() {
		int i = getErrorsInGeneratingCode("programa1");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void programa2() {
		int i = getErrorsInGeneratingCode("programa2");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void programa3() {
		int i = getErrorsInGeneratingCode("programa3");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void sqrt() {
		int i = getErrorsInGeneratingCode("sqrt");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void call1() {
		int i = getErrorsInGeneratingCode("call1");
		assertEquals(1, i, "Errors running Jasmin");
	}

	@Test
	void static1() {
		int i = getErrorsInGeneratingCode("static1");
		assertEquals(1, i, "Errors running Jasmin");
	}

	private int runGeneratedCode(String filename, String method)
			throws MalformedURLException, ClassNotFoundException, NoSuchMethodException, SecurityException,
			IllegalAccessException, IllegalArgumentException, InvocationTargetException, InstantiationException {
		File file = new File(filename + ".class");

		// load the compiled class
		URLClassLoader classLoader = URLClassLoader.newInstance(new URL[] { file.toURI().toURL() });
		Class<?> helloClass = classLoader.loadClass(filename);

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PrintStream ps = new PrintStream(out);

		PrintStream console = System.out;
		System.setOut(ps);

		Method helloMethod = helloClass.getDeclaredMethod(method, String[].class);
		helloMethod.invoke(null, new Object[] { new String[0] });

		System.setOut(console);
		ps.close();
		byte[] result = out.toByteArray();
		String s = new String(result);
		s = s.replaceAll("\r", "");
		s = s.replaceAll("\n", "");
		s.trim();

		return Integer.valueOf(s);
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

		Main.main(new String[] { "codeGenerationTest/" + filename + ".j" });

		System.setErr(console);
		ps.close();
		byte[] errors = out.toByteArray();
		String s = new String(errors);
		System.err.println(s);
		return s.split("\n").length;
	}
}
