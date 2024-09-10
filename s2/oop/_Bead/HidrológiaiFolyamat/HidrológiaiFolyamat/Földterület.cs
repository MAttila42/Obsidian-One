namespace HidrológiaiFolyamat;

public abstract class Földterület
{
	protected string név;

	public int Vízmennyiség { get; protected set; }

	public Földterület(string név, int vízmennyiség)
	{
		this.név = név;
		Vízmennyiség = vízmennyiség;
	}

	public override string ToString() => $"{this.név} - {Vízmennyiség} km3";

	public abstract int NövelPára();
	public abstract Földterület Változik(Esős idő);
	public abstract Földterület Változik(Felhős idő);
	public abstract Földterület Változik(Napos idő);
}

public class Puszta : Földterület
{
	public Puszta(string név, int vízmennyiség) : base(név, vízmennyiség) { }

	public override int NövelPára() => 3;

	public override Földterület Változik(Esős idő)
	{
		Vízmennyiség += 5;
		if (Vízmennyiség > 15)
			return new Zöld(név, Vízmennyiség);
		return this;
	}

	public override Földterület Változik(Felhős idő)
	{
		Vízmennyiség = int.Max(Vízmennyiség - 1, 0);
		return this;
	}

	public override Földterület Változik(Napos idő)
	{
		Vízmennyiség = int.Max(Vízmennyiség - 3, 0);
		return this;
	}
}

public class Zöld : Földterület
{
	public Zöld(string név, int vízmennyiség) : base(név, vízmennyiség) { }

	public override int NövelPára() => 7;

	public override Földterület Változik(Esős idő)
	{
		Vízmennyiség += 10;
		if (Vízmennyiség > 50)
			return new Mocsaras(név, Vízmennyiség);
		return this;
	}

	public override Földterület Változik(Felhős idő)
	{
		Vízmennyiség = int.Max(Vízmennyiség - 2, 0);
		if (Vízmennyiség < 16)
			return new Puszta(név, Vízmennyiség);
		return this;
	}

	public override Földterület Változik(Napos idő)
	{
		Vízmennyiség = int.Max(Vízmennyiség - 6, 0);
		if (Vízmennyiség < 16)
			return new Puszta(név, Vízmennyiség);
		return this;
	}
}

public class Mocsaras : Földterület
{
	public Mocsaras(string név, int vízmennyiség) : base(név, vízmennyiség) { }

	public override int NövelPára() => 10;

	public override Földterület Változik(Esős idő)
	{
		Vízmennyiség += 15;
		return this;
	}

	public override Földterület Változik(Felhős idő)
	{
		Vízmennyiség = int.Max(Vízmennyiség - 3, 0);
		if (Vízmennyiség < 51)
			return new Zöld(név, Vízmennyiség);
		return this;
	}

	public override Földterület Változik(Napos idő)
	{
		Vízmennyiség = int.Max(Vízmennyiség - 10, 0);
		if (Vízmennyiség < 51)
			return new Zöld(név, Vízmennyiség);
		return this;
	}
}
