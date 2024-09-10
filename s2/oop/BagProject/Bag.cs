using System.Text;

namespace BagProject;

public class Bag
{
	private List<Element> seq;
	private int maxInd;

	public Bag()
	{
		this.seq = new();
		this.maxInd = 0;
	}

	public void SetEmpty() =>
		this.seq.Clear();

	public bool IsEmpty() =>
		this.seq.Count == 0;

	public int Count(string e)
	{
		if (LogSeach(e, out int ind))
			return this.seq[ind].Count;
		else
			return 0;
	}

	public void Insert(string e)
	{
		int ind;
		if (LogSeach(e, out ind))
		{
			this.seq[ind].Count++;
			if (this.seq[ind].Count > this.seq[this.maxInd].Count)
				this.maxInd = ind;
		}
		else
		{
			this.seq.Insert(ind, new(e, 1));
			if (this.maxInd > ind)
				maxInd++;
		}
	}

	public void Remove(string e)
	{
		if (LogSeach(e, out int ind))
		{
			if (this.seq[ind].Count > 1)
				this.seq[ind].Count--;
			else
				this.seq.RemoveAt(ind);

			if (this.seq.Count > 0)
				MaxSearch();
		}
		else
		{
			throw new NonExistingElementException();
		}
	}

	public string Max()
	{
		if (this.seq.Count == 0)
			throw new InvalidOperationException();

		return this.seq[this.maxInd].Data;
	}

	public override string ToString() =>
		$"[{string.Join(", ", this.seq)}]";

	private bool LogSeach(string e, out int ind)
	{
		int upperBound = this.seq.Count - 1;
		int lowerBound = 0;

		while (lowerBound <= upperBound)
		{
			ind = (lowerBound + upperBound) / 2;

			if (this.seq[ind].Data == e)
				return true;
			if (string.Compare(this.seq[ind].Data, e) > 0)
				upperBound = ind - 1;
			else
				lowerBound = ind + 1;
		}
		ind = lowerBound;
		return false;
	}

	private void MaxSearch()
	{
		this.maxInd = 0;
		int max = this.seq[0].Count;

		for (int i = 0; i < this.seq.Count; i++)
		{
			if (this.seq[i].Count > max)
			{
				this.maxInd = i;
				max = this.seq[i].Count;
			}
		}
	}

	public class Element
	{
		public string Data { get; set; }
		public int Count { get; set; }

		public Element(string data, int count)
		{
			Data = data;
			Count = count;
		}

		public static Element operator +(Element e1, Element e2)
		{
			if (e1.Data == e2.Data)
				return new(e1.Data, e1.Count + e2.Count);
			else
				return e1;
		}

		public override string ToString() =>
			$"({Data}: {Count})";
	}

	public class NonExistingElementException : Exception { }
}
