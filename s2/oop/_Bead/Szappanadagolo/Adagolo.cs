namespace Szappanadagolo;

public class Adagolo
{
	private uint akt;
	private readonly uint tele;
	private readonly uint adag;

	public Adagolo(uint tele, uint adag)
	{
		this.tele = tele;
		this.adag = adag;
	}

	public void Nyom()
	{
		if (this.adag > this.akt)
			this.akt = 0;
		else
			this.akt -= this.adag;
	}

	public void Feltolt() =>
		this.akt = this.tele;

	public override string ToString() =>
		$"Aktuális töltöttség: {this.akt}/{this.tele}";
}
