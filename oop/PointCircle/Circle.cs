namespace PointCircle;

public class Circle
{
	#region Fields
	private Point origo;
	private double radius;
	#endregion

	#region Constructors
	public Circle(double radius)
	{
		if (radius < 0)
			throw new WrongRadiusException();

		this.origo = new(0, 0);
		this.radius = radius;
	}

	public Circle(Point origo, double radius)
	{
		if (radius < 0)
			throw new WrongRadiusException();

		this.origo = origo;
		this.radius = radius;
	}

	public Circle(double x, double y, double radius)
	{
		if (radius < 0)
			throw new WrongRadiusException();

		this.origo = new(x, y);
		this.radius = radius;
	}
	#endregion

	public bool Contains(Point point) =>
		Point.Distance(this.origo, point) <= this.radius;

	public override string ToString() =>
		$"cp: ({this.origo.X}, {this.origo.Y}), r: {this.radius}";

	public class WrongRadiusException : Exception { }
}
