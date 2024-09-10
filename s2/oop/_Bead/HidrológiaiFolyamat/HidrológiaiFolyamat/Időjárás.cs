namespace HidrológiaiFolyamat;

public interface IIdőjárás
{
	public Földterület Kialakul(Földterület föld);
}

public class Esős : IIdőjárás
{
	private static Esős instance = null;

	private Esős() { }

	public static Esős Instance()
	{
		instance ??= new();
		return instance;
	}

	public Földterület Kialakul(Földterület föld) => föld.Változik(this);
}

public class Felhős : IIdőjárás
{
	private static Felhős instance = null;

	private Felhős() { }

	public static Felhős Instance()
	{
		instance ??= new();
		return instance;
	}
	public Földterület Kialakul(Földterület föld) => föld.Változik(this);

}

public class Napos : IIdőjárás
{
	private static Napos instance = null;

	private Napos() { }

	public static Napos Instance()
	{
		instance ??= new();
		return instance;
	}
	public Földterület Kialakul(Földterület föld) => föld.Változik(this);

}
