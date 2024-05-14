namespace HidrológiaiFolyamat;

public class Légkör
{
	private List<Földterület> földek;

	public int Páratartalom { get; private set; }

	public Légkör(int páratartalom, List<Földterület> földek)
	{
		Páratartalom = páratartalom;
		this.földek = földek;
	}

	public void Folyamat()
	{
		for (int i = 0; i < this.földek.Count; i++)
		{
			Földterület föld = this.földek[i];
			Páratartalom += föld.NövelPára();
			this.földek[i] = Időjárás().Kialakul(föld);
		}
	}

	private IIdőjárás Időjárás()
	{
		if (Páratartalom > 70)
		{
			Páratartalom = 30;
			return Esős.Instance();
		}
		else if (Páratartalom < 40)
		{
			return Napos.Instance();
		}

		int r = new Random().Next(0, 101);
		if (r > (Páratartalom - 40) * 3.3)
			return Felhős.Instance();
		else
		{
			Páratartalom = 30;
			return Esős.Instance();
		}
	}

	public string[] GetFöldekTulajdonságai() =>
		this.földek.Select(f => f.ToString()).ToArray();

	public Földterület LegvizesebbFöldterület()
	{
		if (földek.Count == 0)
			throw new NotSupportedException();
		
		return this.földek.MaxBy(f => f.Vízmennyiség);
	}
}
