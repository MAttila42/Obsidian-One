namespace HF9;

public class Planet
{
	private List<Starship> ships;

	public string Name { get; set; }

	public Planet(string name)
	{
		this.ships = new();
		Name = name;
	}

	public void Defends(Starship s)
	{
		if (this.ships.Contains(s))
			throw new NotSupportedException();
		this.ships.Add(s);
	}

	public void Leaves(Starship s)
	{
		if (!this.ships.Contains(s))
			throw new NotSupportedException();
		this.ships.Remove(s);
	}

	public int ShipCount() => this.ships.Count;

	public int ShieldSum() =>
		this.ships.Sum(e => e.GetShield());

	public (bool, double, Starship) MaxFireP()
	{
		bool l = false;
		double maxFireP = 0;
		Starship max = null;

		foreach (Starship e in this.ships)
		{
			if (l)
			{
				if (maxFireP < e.FireP())
				{
					maxFireP = e.FireP();
					max = e;
				}
			}
			else
			{
				l = true;
				maxFireP = e.FireP();
				max = e;
			}
		}

		return (l, maxFireP, max);
	}
}
