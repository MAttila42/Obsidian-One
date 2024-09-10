package array.util;

import static check.CheckThat.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.*;
import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import check.*;

public class ArrayUtilTest {
	@Test
	public void maxLength0() {
		assertEquals(0, ArrayUtil.max(new int[0]));
		assertEquals(0, ArrayUtil.max2(new int[0]));
		assertEquals(0, ArrayUtil.max3(new int[0]));
		assertEquals(0, ArrayUtil.max4(new int[0]));
	}

	@ParameterizedTest(name = "max(\{{0}\}) == {1}")
	@CsvSource(textBlock = """
		0, 0
		1, 1
		123, 123
		98765, 98765
		-156, -156
		-7856, -7856
	""")
	public void maxLength1(int e1, int res) {
		assertEquals(res, ArrayUtil.max(new int[] {e1}));
		assertEquals(res, ArrayUtil.max2(new int[] {e1}));
		assertEquals(res, ArrayUtil.max3(new int[] {e1}));
		assertEquals(res, ArrayUtil.max4(new int[] {e1}));
	}
}
