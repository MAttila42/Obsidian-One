namespace FishingContest;

public class Fisher(string name)
{
	private readonly List<Catch> loot = [];

	public string Name { get; } = name;
	public double Sum { get; private set; } = 0;

	public void Add(Catch c)
	{
		this.loot.Add(c);
		if (c.Species == "carp" && c.Length >= 0.5)
		{
			Sum += c.Weight;
		}
	}

	public class Catch(string datetime, string species, double length, double weight)
	{
		public string Datetime { get; } = datetime;
		public string Species { get; } = species;
		public double Length { get; } = length;
		public double Weight { get; } = weight;
	}
}
