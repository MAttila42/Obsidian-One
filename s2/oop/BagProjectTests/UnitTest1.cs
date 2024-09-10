using BagProject;

namespace BagProjectTests;

[TestClass]
public class UnitTest1
{
	[TestMethod]
	public void Test_SetEmpty_IsEmpty()
	{
		Bag b = new();
		Assert.IsTrue(b.IsEmpty());
		Assert.AreEqual("[]", b.ToString());

		b.Insert("b");
		Assert.IsFalse(b.IsEmpty());
		Assert.AreEqual("[(b: 1)]", b.ToString());

		b.SetEmpty();
		Assert.IsTrue(b.IsEmpty());
		Assert.AreEqual("[]", b.ToString());
	}

	[TestMethod]
	public void Test_Count()
	{
		Bag b = new();
		Assert.AreEqual(0, b.Count("b"));

		b.Insert("b");
		Assert.AreEqual(1, b.Count("b"));

		b.Insert("c");
		Assert.AreEqual(1, b.Count("b"));

		b.Insert("b");
		b.Insert("b");
		b.Insert("b");
		Assert.AreEqual(4, b.Count("b"));

		b.Remove("b");
		Assert.AreEqual(3, b.Count("b"));

		b.Remove("c");
		Assert.AreEqual(3, b.Count("b"));
	}

	[TestMethod]
	public void Test_Max()
	{
		Bag b = new();
		Assert.ThrowsException<InvalidOperationException>(b.Max);
	}
}
