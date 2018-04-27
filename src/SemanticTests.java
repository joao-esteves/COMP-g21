package src;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SemanticTests {

	private ArrayList<String> getSemanticErrorsFromFile(String filename) {
		FileInputStream input_file = null;
		try {
			input_file = new FileInputStream("semantic_errors/"+filename);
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
		String expectedErrorMsg = Utils.getErrorMsg(3);
		assertTrue(semanticErrors.get(0).startsWith(expectedErrorMsg));
	}
	
	@Test
	void duplicatedDeclaration() {
		ArrayList<String> semanticErrors = getSemanticErrorsFromFile("error1.yal");
		assertEquals(1, semanticErrors.size());
		String expectedErrorMsg = Utils.getErrorMsg(3);
		assertTrue(semanticErrors.get(0).startsWith(expectedErrorMsg));
	}
	

}
