package src;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class SemanticTests {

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
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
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
	void no_error() {
		ASTModule root = (ASTModule) getRootNodeFromFile("no_error.yal");
		root.dump("");
		ArrayList<String> semanticErrors = new ArrayList<String>();
		root.checkSymbolsTable(null, semanticErrors);
		assertEquals(false, root.table.get("a").isArray);
	}

	
	

}
