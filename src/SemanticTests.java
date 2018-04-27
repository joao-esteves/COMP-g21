package src;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SemanticTests {

	private ArrayList<String> readFile(String filename) {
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
		ArrayList<String> semanticErrors = readFile("error0.yal");
		assert(semanticErrors.size() == 1);
		String expectedErrorMsg = Utils.getErrorMsg(new TokenPosition(7,27));
		assert(semanticErrors.get(0).startsWith(expectedErrorMsg));
	}
	

}
