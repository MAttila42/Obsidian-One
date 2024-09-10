using TextFile;

namespace FishingContest;

public class InFile(string fileName)
{
	private readonly TextFileReader reader = new(fileName);

	public bool Read(out Fisher? fisher)
	{
		fisher = null;
		bool l = this.reader.ReadLine(out string line);
		if (l)
		{
			char[] separators = [' ', '\t'];
			string[] tokens = line.Split(
				separators,
				StringSplitOptions.RemoveEmptyEntries);

			fisher = new(tokens[0]);
			for (int i = 1; i < tokens.Length; i += 4)
			{
				fisher.Add(new(
					tokens[i],
					tokens[i + 1],
					double.Parse(tokens[i + 2]),
					double.Parse(tokens[i + 3])));
			}
		}
		return l;
	}
}
