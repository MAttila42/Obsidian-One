using TextFile;

namespace PointCircle;

public class Program
{
	static void Main()
	{
		try
		{
			// "összegzés"
			TextFileReader reader = new("input.txt");
			reader.ReadDouble(out double x);
			reader.ReadDouble(out double y);
			reader.ReadDouble(out double r);

			Circle circle = new(x, y, r);
			List<Point> vec = new();

			while (reader.ReadDouble(out x) && reader.ReadDouble(out y))
				vec.Add(new(x, y));

			// "számlálás"
			int counter = 0;
			foreach (Point point in vec)
				if (circle.Contains(point))
					counter++;

			Console.WriteLine($"Number of points in circle: {counter}");
		}
		catch (FileNotFoundException)
		{
			Console.WriteLine("Wrong file name!");
		}
		catch (Circle.WrongRadiusException)
		{
			Console.WriteLine("The radius cannot be negative!");
		}
	}
}
