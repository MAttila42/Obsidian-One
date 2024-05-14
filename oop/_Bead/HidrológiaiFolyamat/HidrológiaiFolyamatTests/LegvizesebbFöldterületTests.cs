using HidrológiaiFolyamat;

namespace HidrológiaiFolyamatTests;

[TestClass]
public class LegvizesebbFöldterületTests
{
	[TestMethod]
	public void ZeroFöldterület()
	{
		List<Földterület> földek = [];
		Légkör légkör = new(0, földek);

		Assert.ThrowsException<NotSupportedException>(légkör.LegvizesebbFöldterület);
	}

	[TestMethod]
	public void OneFöldterület()
	{
		List<Földterület> földek = [new Puszta("test", 0)];
		Légkör légkör = new(0, földek);

		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual(f, földek[0]);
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

		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual(f, földek[2]);
	}

	[TestMethod]
	public void FirstIsLegvizesebbFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 1),
			new Puszta("test2", 0),
			new Puszta("test3", 0)
		];
		Légkör légkör = new(0, földek);

		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual(f, földek[0]);
	}

	[TestMethod]
	public void FirstIsNotLegvizesebbFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 0),
			new Puszta("test2", 1),
			new Puszta("test3", 0)
		];
		Légkör légkör = new(0, földek);

		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual(f, földek[1]);
	}

	[TestMethod]
	public void LastIsLegvizesebbFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 0),
			new Puszta("test2", 0),
			new Puszta("test3", 1)
		];
		Légkör légkör = new(0, földek);

		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual(f, földek[2]);
	}

	[TestMethod]
	public void LastIsNotLegvizesebbFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 0),
			new Puszta("test2", 1),
			new Puszta("test3", 0)
		];
		Légkör légkör = new(0, földek);

		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual(f, földek[1]);
	}

	[TestMethod]
	public void SingleLegvizesebbFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 0),
			new Puszta("test2", 1),
			new Puszta("test3", 0)
		];
		Légkör légkör = new(0, földek);

		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual(f, földek[1]);
	}

	[TestMethod]
	public void MultipleLegvizesebbFöldterület()
	{
		List<Földterület> földek = [
			new Puszta("test1", 0),
			new Puszta("test2", 1),
			new Puszta("test3", 1)
		];
		Légkör légkör = new(0, földek);

		Földterület f = légkör.LegvizesebbFöldterület();

		Assert.AreEqual(f, földek[1]);
	}
}
