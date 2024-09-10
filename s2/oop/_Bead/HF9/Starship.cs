namespace HF9;

public class Starship
{
	private Planet planet;
	private string name;

	protected int shield;
	protected int armor;
	protected int guardian;

	public Starship(string name, int shield, int armor, int guardian)
	{
		this.name = name;
		this.shield = shield;
		this.armor = armor;
		this.guardian = guardian;
	}

	public int GetShield() => this.shield;

	public void StaysAtPlanet(Planet p)
	{
		if (planet is not null)
			this.planet.Leaves(this);

		this.planet = p;
		this.planet.Defends(this);
	}

	public void LeavesPlanet()
	{
		if (planet is null)
			throw new NotSupportedException();
		this.planet.Leaves(this);
		this.planet = null;
	}

	public virtual double FireP() => 0; // A kiinduló Program.cs példányosítani akarja az osztályt. Ez sajna lehetetlen, ha követni akarom a tervet és absztraktra teszem!!
}
