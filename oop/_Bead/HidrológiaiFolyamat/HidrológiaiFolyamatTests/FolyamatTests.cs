using HidrológiaiFolyamat;

namespace HidrológiaiFolyamatTests;

[TestClass]
public class FolyamatTests
{
	[TestMethod]
	public void ZeroFöldterület()
	{
		List<Földterület> földek = [];
		Légkör légkör = new(0, földek);

		légkör.Folyamat();
		string[] t = légkör.GetFöldekTulajdonságai();

		Assert.AreEqual(0, t.Length);
	}

	[TestMethod]
	public void OneFöldterület()
	{
		List<Földterület> földek = [new Puszta("test", 0)];
		Légkör légkör = new(0, földek);

		légkör.Folyamat();
		string[] t = légkör.GetFöldekTulajdonságai();

		Assert.AreEqual(1, t.Length);
		Assert.AreEqual("test - 0 km3", t[0]);
	}

	[TestMethod]
	public void MultipleFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 0),
			new Puszta("test2", 1),
			new Puszta("test3", 4)
		];
		Légkör légkör = new(0, földek);

		légkör.Folyamat();
		string[] t = légkör.GetFöldekTulajdonságai();

		Assert.AreEqual(3, t.Length);
		Assert.AreEqual("test1 - 0 km3", t[0]);
		Assert.AreEqual("test2 - 0 km3", t[1]);
		Assert.AreEqual("test3 - 1 km3", t[2]);
	}

	[TestMethod]
	public void FirstIsChangingFöldterület()
	{
		List<Földterület> földek = [
			new Zöld("test1", 16),
			new Puszta("test2", 0),
			new Puszta("test3", 0)
		];
		Légkör légkör = new(0, földek);

		légkör.Folyamat();
		string[] t = légkör.GetFöldekTulajdonságai();
		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual("test1 - 10 km3", t[0]);
		Assert.AreEqual(f.ToString(), t[0]);
		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void FirstIsNotChangingFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 0),
			new Puszta("test2", 0),
			new Puszta("test3", 0)
		];
		Légkör légkör = new(0, földek);

		légkör.Folyamat();
		string[] t = légkör.GetFöldekTulajdonságai();
		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual("test1 - 0 km3", t[0]);
		Assert.AreEqual(f.ToString(), t[0]);
		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void LastIsChangingFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 0),
			new Puszta("test2", 0),
			new Zöld("test3", 16)
		];
		Légkör légkör = new(0, földek);

		légkör.Folyamat();
		string[] t = légkör.GetFöldekTulajdonságai();
		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual("test3 - 10 km3", t[2]);
		Assert.AreEqual(f.ToString(), t[2]);
		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void LastIsNotChangingFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 0),
			new Puszta("test2", 0),
			new Puszta("test3", 4)
		];
		Légkör légkör = new(0, földek);

		légkör.Folyamat();
		string[] t = légkör.GetFöldekTulajdonságai();
		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual("test3 - 1 km3", t[2]);
		Assert.AreEqual(f.ToString(), t[2]);
		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void ChangingFöldterület()
	{
		List<Földterület> földek = [new Zöld("test", 16)];
		Légkör légkör = new(0, földek);

		légkör.Folyamat();
		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.IsInstanceOfType<Puszta>(f);
	}

	[TestMethod]
	public void NotChangingFöldterület()
	{
		List<Földterület> földek = [new Puszta("test", 0)];
		Légkör légkör = new(0, földek);

		légkör.Folyamat();
		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.IsInstanceOfType<Puszta>(f);
	}
}
