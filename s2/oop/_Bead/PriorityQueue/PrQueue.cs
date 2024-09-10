namespace HF4;

public class PrQueue
{
	private List<Element> seq;

	public PrQueue()
	{
		this.seq = new();
	}

	public void SetEmpty() =>
		this.seq.Clear();

	public bool IsEmpty() =>
		!this.seq.Any();

	public void Add(Element e) =>
		this.seq.Add(e);

	public Element GetMax()
	{
		if (IsEmpty())
			throw new InvalidOperationException("The priority queue is empty");

		MaxSelect(out int ind);
		
		return this.seq[ind];
	}

	public Element RemoveMax()
	{
		if (IsEmpty())
			throw new InvalidOperationException("The priority queue is empty");

		MaxSelect(out int ind);
		Element e = this.seq[ind];
		this.seq.RemoveAt(ind);

		return e;
	}

	private int MaxSelect(out int ind)
	{
		if (IsEmpty())
			throw new InvalidOperationException("The priority queue is empty");

		ind = 0;
		int max = this.seq[ind].Priority;
		for (int i = 1; i < this.seq.Count; i++)
		{
			if (this.seq[i].Priority > max)
			{
				max = this.seq[i].Priority;
				ind = i;
			}
		}

		return max;
	}
}
