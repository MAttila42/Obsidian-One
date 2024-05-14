namespace HidrológiaiFolyamat;

public class Program
{
	static void Main()
	{
		using StreamReader sr = new("földek.txt");

		int kezdetiPára = int.Parse(sr.ReadLine());
		List<Földterület> földek = new();

		while (!sr.EndOfStream)
		{
			string[] m = sr.ReadLine().Split();
			switch (m[1])
			{
				case "p":
					földek.Add(new Puszta(m[0], int.Parse(m[2])));
					break;
				case "z":
					földek.Add(new Zöld(m[0], int.Parse(m[2])));
					break;
				case "t":
					földek.Add(new Mocsaras(m[0], int.Parse(m[2])));
					break;
			}
		}

		Légkör légkör = new(kezdetiPára, földek);

		for (int i = 0; i < 10; i++)
		{
			légkör.Folyamat();
			Console.WriteLine($"{i + 1}. Kör:");
			Console.Write($"\tPáratartalom: {légkör.Páratartalom}%\n\t");
			Console.WriteLine(string.Join("\n\t", légkör.GetFöldekTulajdonságai()));
			Console.WriteLine();
		}
		Console.WriteLine("Legvizesebb földterület:");
		Console.WriteLine($"\t{légkör.LegvizesebbFöldterület()}");
	}
}
