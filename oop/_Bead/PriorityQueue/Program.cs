// Órai önálló kidolgozás alapján

namespace PriorityQueue;

public class Program
{
	static void Main()
	{
		PriorityQueue pq = new();
		Console.WriteLine(pq.IsEmpty());
		Console.WriteLine();

		pq.Add(new(1, "d"));
		pq.Add(new(2, "c"));
		pq.Add(new(3, "a"));
		pq.Add(new(2, "b"));
		Console.WriteLine(pq.GetMax());
		Console.WriteLine();

		Console.WriteLine(pq.RemoveMax());
		Console.WriteLine(pq.RemoveMax());
		Console.WriteLine(pq.RemoveMax());
		Console.WriteLine(pq.IsEmpty());
		Console.WriteLine();

		pq.SetEmpty();
		Console.WriteLine(pq.IsEmpty());

		try
		{
			pq.GetMax();
		}
		catch (InvalidOperationException e)
		{
			Console.WriteLine(e.Message);
		}

		try
		{
			pq.RemoveMax();
		}
		catch (InvalidOperationException e)
		{
			Console.WriteLine(e.Message);
		}
	}
}
