namespace PointCircle;

public class Point
{
	#region Properties
	public double X { get; }
	public double Y { get; }
	#endregion

	#region Constructors
	public Point()
	{
		X = 0;
		Y = 0;
	}

	public Point(double x, double y)
	{
		X = x;
		Y = y;
	}
	#endregion

	public static double Distance(Point p, Point q) =>
		Math.Sqrt(Math.Pow(p.X - q.X, 2) + Math.Pow(p.Y - q.Y, 2));

	public override string ToString() =>
		$"({X}, {Y})";
}
