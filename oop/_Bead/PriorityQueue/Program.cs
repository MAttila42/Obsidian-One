using System.Xml.Linq;

namespace HF4
{
	internal class Program
	{
		static void Main(string[] args)
		{
			string[]? input;
			input = Console.ReadLine()?.Split();
			PrQueue testQ = new PrQueue();
			switch (input[0])
			{
				case "Hozzáad":
					Console.WriteLine("A sor üres:");
					Console.WriteLine(testQ.IsEmpty());
					Console.WriteLine("Prioritás Adat bemenet:");
					input = Console.ReadLine()?.Split();
					int pr1 = int.Parse(input[0]);
					Element toAdd1 = new();
					toAdd1.Priority = pr1;
					toAdd1.Data = input[1];
					testQ.Add(toAdd1);
					Console.WriteLine("A sor nem üres:");
					Console.WriteLine(!testQ.IsEmpty());
					break;
				case "Üres":
					Console.WriteLine("A sor üres:");
					Console.WriteLine(testQ.IsEmpty());
					try
					{
						testQ.GetMax();
					}
					catch
					{
						Console.WriteLine("Hiba - GetMax");
					}
					try
					{
						testQ.RemoveMax();
					}
					catch
					{
						Console.WriteLine("Hiba - RemMax");
					}
					break;
				case "Kiürítés":
					Console.WriteLine("A sor üres:");
					Console.WriteLine(testQ.IsEmpty());
					Console.WriteLine("Prioritás Adat bemenet:");
					input = Console.ReadLine()?.Split();
					int pr2 = int.Parse(input[0]);
					Element toAdd2 = new();
					toAdd2.Priority = pr2;
					toAdd2.Data = input[1];
					testQ.Add(toAdd2);
					Console.WriteLine("A sor nem üres:");
					Console.WriteLine(!testQ.IsEmpty());
					Console.WriteLine("Kiürítés...");
					testQ.SetEmpty();
					Console.WriteLine("Újra hozzáadás...");
					testQ.Add(toAdd2);
					Element e = testQ.RemoveMax();
					Console.WriteLine(e.Data);
					Console.WriteLine("A sor üres:");
					Console.WriteLine(testQ.IsEmpty());
					try
					{
						testQ.GetMax();
					}
					catch
					{
						Console.WriteLine("Hiba - GetMax");
					}
					try
					{
						testQ.RemoveMax();
					}
					catch
					{
						Console.WriteLine("Hiba - RemMax");
					}
					break;
				case "Maximumkiválasztás":
					Console.WriteLine("Elemek hozzáadása...");
					Console.WriteLine("Prioritás Adat bemenet:");
					input = Console.ReadLine()?.Split();
					int pr3 = int.Parse(input[0]);
					Element toAdd3 = new();
					toAdd3.Priority = pr3;
					toAdd3.Data = input[1];
					Console.WriteLine("Prioritás Adat bemenet:");
					input = Console.ReadLine()?.Split();
					pr3 = int.Parse(input[0]);
					Element toAdd4 = new();
					toAdd4.Priority = pr3;
					toAdd4.Data = input[1];
					Console.WriteLine("Prioritás Adat bemenet:");
					input = Console.ReadLine()?.Split();
					pr3 = int.Parse(input[0]);
					Element toAdd5 = new();
					toAdd5.Priority = pr3;
					toAdd5.Data = input[1];
					testQ.Add(toAdd3);
					testQ.Add(toAdd4);
					testQ.Add(toAdd5);
					Console.WriteLine("Max lekérdezése:");
					Element toGet = testQ.GetMax();
					Console.WriteLine(toGet.Data);
					Console.WriteLine("Max eltávolítása:");
					toGet = testQ.RemoveMax();
					Console.WriteLine(toGet.Data);
					Console.WriteLine("Max lekérdezése:");
					toGet = testQ.GetMax();
					Console.WriteLine(toGet.Data);
					break;
			}
		}
	}
}
