namespace BagProject;

public class Program
{
	static void Main()
	{
		Bag.Element e1 = new("a", 1);
		Bag.Element e2 = new("a", 2);
		Bag.Element e3 = new("b", 1);

		Console.WriteLine($"{e1 + e2}, {e1 + e3}");

		Bag a = new();
		Bag b = new();

		Console.WriteLine(a);

		try
		{
			b.Remove("x");
		}
		catch
		{
			Console.WriteLine("Error");
		}

		b.Insert("a");
		b.Insert("a");
		b.Insert("b");
		b.Insert("c");
		b.Insert("a");
		b.Insert("b");

		Console.WriteLine(b);
		Console.WriteLine(b.Max());
	}
}
