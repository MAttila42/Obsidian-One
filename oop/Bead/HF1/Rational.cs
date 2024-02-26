namespace HF1;

public class Rational
{
	private int numerator;
	private int denominator;

	public Rational(int numerator, int denominator)
	{
		if (denominator == 0)
			throw new ArgumentException("Denominator cannot be 0");

		this.numerator = numerator;
		this.denominator = denominator;
	}

	public static Rational Add(Rational a, Rational b) =>
		new(a.numerator * b.denominator + a.denominator * b.numerator, a.denominator * b.denominator);

	public static Rational Substract(Rational a, Rational b) =>
		new(a.numerator * b.denominator - a.denominator * b.numerator, a.denominator * b.denominator);

	public static Rational Multiply(Rational a, Rational b) =>
		new(a.numerator * b.numerator, a.denominator * b.denominator);

	public static Rational Divide(Rational a, Rational b)
	{
		if (b.numerator == 0)
			throw new DivideByZeroException();

		return new(a.numerator * b.denominator, a.denominator * b.numerator);
	}

	public static Rational operator +(Rational a, Rational b) =>
		Add(a, b);

	public static Rational operator -(Rational a, Rational b) =>
		Substract(a, b);

	public static Rational operator *(Rational a, Rational b) =>
		Multiply(a, b);

	public static Rational operator /(Rational a, Rational b) =>
		Divide(a, b);

	public override string ToString() =>
		$"{this.numerator}/{this.denominator}";
}
