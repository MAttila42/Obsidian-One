using System.Globalization;

namespace FishingContest;

public class Program
{
	static void Main()
	{
		Thread.CurrentThread.CurrentCulture = CultureInfo.InvariantCulture;

		try
		{
			InFile f = new("input.txt");
			Fisher? fisher = Search(f);

			if (fisher is not null)
				Console.WriteLine($"""
					{fisher?.Name} has cought more than 10kg of long carps.
					""");
			else
				Console.WriteLine(
					"Nobody has cought more than 10kg of long carps.");
		}
		catch (FileNotFoundException)
		{
			Console.WriteLine("File not found.");
		}
	}

	public static Fisher? Search(InFile f)
	{
		while (f.Read(out Fisher? fisher))
			if (fisher?.Sum >= 10)
				return fisher;
		return null;
	}
}
