namespace PriorityQueue;

public class PriorityQueue
{
	private List<Item> seq;

	public PriorityQueue()
	{
		this.seq = new();
	}

	public void SetEmpty() =>
		this.seq.Clear();

	public bool IsEmpty() =>
		!this.seq.Any();

	public void Add(Item e)
	{
		int ind = Search(e.Priority);
		this.seq.Insert(ind, e);
	}

	public string GetMax()
	{
		if (IsEmpty())
			throw new InvalidOperationException("The priority queue is empty");

		return this.seq.First().Data;
	}

	public string RemoveMax()
	{
		if (IsEmpty())
			throw new InvalidOperationException("The priority queue is empty");

		string d = this.seq.First().Data;
		this.seq.RemoveAt(0);

		return d;
	}

	private int Search(int priority)
	{
		int ind = 0;
		while (ind < this.seq.Count && this.seq[ind].Priority > priority) ind++;
		return ind;
	}

	public class Item
	{
		public int Priority { get; private set; }
		public string Data { get; private set; }

		public Item(int priority, string data)
		{
			this.Priority = priority;
			this.Data = data;
		}
	}
}
