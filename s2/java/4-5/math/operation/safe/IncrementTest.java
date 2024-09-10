package math.operation.safe;

import static check.CheckThat.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.*;
import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import check.*;

public class IncrementTest {
	@ParameterizedTest(name = "increment({0}) == {1}")
	@CsvSource(textBlock = """
		0, 1
		-2147483648, -2147483647
		2147483647, 2147483647
		420, 421
		-542, -541
		-1, 0
	""")
	public void testIncrement(int n, int expectedValue) {
		assertEquals(expectedValue, Increment.increment(n));
	}
}
