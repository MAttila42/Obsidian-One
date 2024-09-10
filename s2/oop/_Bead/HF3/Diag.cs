namespace HF3;

public class Diag
{
	private List<double> x;

	public Diag(int n)
	{
		this.x = new();

		for (int i = 0; i < n; i++)
            this.x.Add(0);
	}

	public static Diag operator +(Diag a, Diag b) => Add(a, b);
	public static Diag Add(Diag a, Diag b)
	{
		if (a.x.Count != b.x.Count)
			throw new ArgumentException("The sizes of the input matrixes cannot differ.");

		Diag c = new(a.x.Count);

		for (int i = 0; i < c.x.Count; i++)
			c.x[i] = a.x[i] + b.x[i];

		return c;
	}

	public static Diag operator *(Diag a, Diag b) => Multiply(a, b);
	public static Diag Multiply(Diag a, Diag b)
	{
		if (a.x.Count != b.x.Count)
			throw new ArgumentException("The sizes of the input matrixes cannot differ.");

		Diag c = new(a.x.Count);

		for (int i = 0; i < c.x.Count; i++)
			c.x[i] = a.x[i] * b.x[i];

		return c;
	}

	public override string ToString() =>
		$"[{string.Join(", ", this.x)}]";

	public double Get(int i, int j)
	{
		bool iOutOfRange = !(0 <= i && i < x.Count);
		bool jOutOfRange = !(0 <= j && j < x.Count);

		if (iOutOfRange || jOutOfRange)
            throw new ArgumentOutOfRangeException();

		if (i == j)
			return this.x[i];
		else
			return 0;
	}

	public void Set(int i, int j, double e)
	{
		bool iOutOfRange = !(0 <= i && i < x.Count);
		bool jOutOfRange = !(0 <= j && j < x.Count);

		if (iOutOfRange || jOutOfRange)
			throw new ArgumentOutOfRangeException();

		if (i == j)
			this.x[i] = e;
		else
			throw new NotSupportedException("Diagonal matrix cannot have values outside the diagonal.");
	}
}
