using System.Globalization;

namespace Bead5;

public class Program
{
	static void Main(string[] args)
	{
		if (args.Length == 0)
			args = new string[] { "input.txt" };

		if (!File.Exists(args[0]))
			throw new ArgumentException("Cannot find the given input file!");

		double s = 0;
		int db = 0;
		double e;

		using StreamReader sr = new(args[0]);

		e = double.Parse(sr.ReadLine(), CultureInfo.InvariantCulture);
		while (!sr.EndOfStream && e >= 0)
		{
			s += e;
			db++;

			if (!sr.EndOfStream)
				e = double.Parse(sr.ReadLine(), CultureInfo.InvariantCulture);
		}

		double a = s / db;
		bool l = true;
		double kicsi = e;

		do
		{
			e = double.Parse(sr.ReadLine(), CultureInfo.InvariantCulture);
			l = l && e < 0;

			if (e < kicsi)
				kicsi = e;
		} while (!sr.EndOfStream);

		Console.WriteLine(a);
		Console.WriteLine(l);
		Console.WriteLine(kicsi);
	}
}
