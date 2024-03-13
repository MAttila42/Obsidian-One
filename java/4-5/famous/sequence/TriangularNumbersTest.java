package famous.sequence;

import static check.CheckThat.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.*;
import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import check.*;

public class TriangularNumbersTest {
	@ParameterizedTest(name = "getTriangularNumber({0}) == {1}")
	@CsvSource(textBlock = """
		0,   0
		1,   1
		2,   3
		3,   6
		4,   10
		100, 5050
		-1,  0
		-42, 0
	""")
	public void testTriangularNumber(int n, int expectedValue) {
		assertEquals(expectedValue, TriangularNumbers.getTriangularNumber(n));
	}
	@ParameterizedTest(name = "getTriangularNumberAlternative({0}) == {1}")
	@CsvSource(textBlock = """
		0,   0
		1,   1
		2,   3
		3,   6
		4,   10
		100, 5050
		-1,  0
		-42, 0
	""")
	public void testAlternativeTriangularNumber(int n, int expectedValue) {
		assertEquals(expectedValue, TriangularNumbers.getTriangularNumberAlternative(n));
	}
}
