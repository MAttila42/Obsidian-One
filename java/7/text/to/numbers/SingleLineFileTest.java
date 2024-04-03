package text.to.numbers;

import static check.CheckThat.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.*;
import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import check.*;
import java.io.IOException;

public class SingleLineFileTest {
	@Test
	public void noFile() {
		try {
			SingleLineFile.addNumbers("notExistingFile.txt");
			fail("File shouldn't exist!");
		} catch (IOException e) {
		} catch (Exception e) {
			fail("Wrong exception!");
		}
	}

	@Test
	public void emptyFile() {
		try {
			SingleLineFile.addNumbers("emptyFile.txt");
			fail("File should be empty!");
		} catch (IllegalArgumentException e) {
		} catch (Exception e) {
			fail("Wrong exception!");
		}
	}

	@Test
	public void file() {
		try {
			assertEquals(
				(1 + 2 + 3 - 123),
				SingleLineFile.addNumbers("file.txt"));
		} catch (Exception e) {
			fail(e.getMessage());
		}
	}
}
