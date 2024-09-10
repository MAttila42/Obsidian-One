namespace HF9;

public class Solarsystem
{
	public List<Planet> Planets { get; set; }

	public Solarsystem()
	{
		Planets = new();
	}

	public (bool, Starship) MaxFireP()
	{

		bool l = false;
		double maxFireP = 0;
		Starship ship = null;

		foreach (Planet e in Planets)
		{
			if (l)
			{
				(bool currentL, double currentMax, Starship currentShip) = e.MaxFireP();
				if (currentL && maxFireP < currentMax)
				{
					maxFireP = currentMax;
					ship = currentShip;
				}
			}
			else
			{
				(bool currentL, double currentMax, Starship currentShip) = e.MaxFireP();
				if (currentL)
				{
					l = true;
					maxFireP = currentMax;
					ship = currentShip;
				}
			}
		}

		return (l, ship);
	}

	public List<Planet> Defenseless()
	{
		List<Planet> temp = new();

		foreach (Planet e in Planets)
		{
			if (e.ShipCount() == 0)
				temp.Add(e);
		}

		return temp;
	}
}
