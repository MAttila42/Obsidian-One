package famous.sequence;

public class TriangularNumbers {
	public static int getTriangularNumber(int n) {
		if (n <= 0)
			return 0;
		
		return getTriangularNumber(n - 1) + n;
	}

	public static int getTriangularNumberAlternative(int n) {
		return n * (n + 1) / 2;
	}
}
