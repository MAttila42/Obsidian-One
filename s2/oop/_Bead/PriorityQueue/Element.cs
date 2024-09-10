namespace HF4;

public class Element
{
	public int Priority { get; set; }
	public string Data { get; set; }

	public Element() { }

	public Element(int priority, string data)
	{
		this.Priority = priority;
		this.Data = data;
	}
}
