namespace Szappanadagolo;

public class Program
{
	static void Main()
	{
		Adagolo adagolo = new(50, 3);
		Console.WriteLine(adagolo);

		adagolo.Nyom();
		Console.WriteLine(adagolo);

		adagolo.Feltolt();
		Console.WriteLine(adagolo);

		adagolo.Nyom();
		Console.WriteLine(adagolo);

		for (int i = 0; i < 15; i++)
			adagolo.Nyom();
		Console.WriteLine(adagolo);

		adagolo.Nyom();
		Console.WriteLine(adagolo);
	}
}
