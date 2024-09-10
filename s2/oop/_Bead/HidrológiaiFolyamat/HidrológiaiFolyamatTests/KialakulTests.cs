using HidrológiaiFolyamat;

namespace HidrológiaiFolyamatTests;

[TestClass]
public class KialakulTests
{
	[TestMethod]
	public void EsősPusztaPuszta()
	{
		IIdőjárás idő = Esős.Instance();
		Puszta föld = new("test", 0);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void EsősPusztaZöld()
	{
		IIdőjárás idő = Esős.Instance();
		Puszta föld = new("test", 15);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Zöld>(f);
	}

	[TestMethod]
	public void EsősZöldZöld()
	{
		IIdőjárás idő = Esős.Instance();
		Zöld föld = new("test", 16);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Zöld>(f);
	}

	[TestMethod]
	public void EsősZöldMocsaras()
	{
		IIdőjárás idő = Esős.Instance();
		Zöld föld = new("test", 50);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Mocsaras>(f);
	}

	[TestMethod]
	public void EsősMocsarasMocsaras()
	{
		IIdőjárás idő = Esős.Instance();
		Mocsaras föld = new("test", 51);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Mocsaras>(f);
	}

	[TestMethod]
	public void FelhősPusztaPuszta()
	{
		IIdőjárás idő = Felhős.Instance();
		Puszta föld = new("test", 0);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void FelhősZöldPuszta()
	{
		IIdőjárás idő = Felhős.Instance();
		Zöld föld = new("test", 16);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void FelhősZöldZöld()
	{
		IIdőjárás idő = Felhős.Instance();
		Zöld föld = new("test", 50);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Zöld>(f);
	}

	[TestMethod]
	public void FelhősMocsarasZöld()
	{
		IIdőjárás idő = Felhős.Instance();
		Mocsaras föld = new("test", 51);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Zöld>(f);
	}

	[TestMethod]
	public void FelhősMocsarasMocsaras()
	{
		IIdőjárás idő = Felhős.Instance();
		Mocsaras föld = new("test", 99);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Mocsaras>(f);
	}

	[TestMethod]
	public void NaposPusztaPuszta()
	{
		IIdőjárás idő = Napos.Instance();
		Puszta föld = new("test", 0);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void NaposZöldPuszta()
	{
		IIdőjárás idő = Napos.Instance();
		Zöld föld = new("test", 16);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void NaposZöldZöld()
	{
		IIdőjárás idő = Napos.Instance();
		Zöld föld = new("test", 50);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Zöld>(f);
	}

	[TestMethod]
	public void NaposMocsarasZöld()
	{
		IIdőjárás idő = Napos.Instance();
		Mocsaras föld = new("test", 51);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Zöld>(f);
	}

	[TestMethod]
	public void NaposMocsarasMocsaras()
	{
		IIdőjárás idő = Napos.Instance();
		Mocsaras föld = new("test", 99);

		Földterület f = idő.Kialakul(föld);

		Assert.IsInstanceOfType<Mocsaras>(f);
	}
}
