namespace Map;

public class Map
{
	private List<Element> seq;

	public Map()
	{
		this.seq = [];
	}

	public void SetEmpty() =>
		this.seq.Clear();

	public int Count() =>
		this.seq.Count;

	public void Insert(Element e)
	{
		bool l = LogSeach(e.Key, out int ind);

		if (l)
			throw new ArgumentException("The element already exists in the map");

		this.seq.Insert(ind, e);
	}

	public void Remove(int key)
	{
		bool l = LogSeach(key, out int ind);

		if (!l)
			throw new ArgumentException("The element cannot be found in the map");

		this.seq.RemoveAt(ind);
	}

	public bool In(int key) =>
		LogSeach(key, out int _);

	public string Select(int key)
	{
		bool l = LogSeach(key, out int ind);
		
		if (!l)
			throw new NonExistingKeyException();

		return this.seq[ind].Data;
	}

	public string this[int key]
	{
		get => Select(key);
	}

	private bool LogSeach(int key, out int ind)
	{
		int upperBound = this.seq.Count - 1;
		int lowerBound = 0;

		while (lowerBound <= upperBound)
		{
			ind = (lowerBound + upperBound) / 2;

			if (this.seq[ind].Key == key)
				return true;
			if (this.seq[ind].Key - key > 0)
				upperBound = ind - 1;
			else
				lowerBound = ind + 1;
		}

		ind = lowerBound;

		return false;
	}

	public class NonExistingKeyException : Exception { }

	public class Element
	{
		public int Key { get; private set; }
		public string Data { get; private set; }

		public Element(int key, string data)
		{
			Key = key;
			Data = data;
		}
	}
}
