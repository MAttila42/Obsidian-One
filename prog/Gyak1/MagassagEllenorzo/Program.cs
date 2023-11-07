namespace MagassagEllenorzo;

internal class Program
{
    static void Main()
    {
        Console.Write("Egyik ember neve: ");
        string nev1 = Console.ReadLine();
        Console.Write($"{nev1} magassága: ");
        int magassag1 = int.Parse(Console.ReadLine());
        if (magassag1 <= 50 || magassag1 >= 300)
        {
            Console.WriteLine($"Valotlan magassag");
            Console.ReadKey();
            return;
        }

        Console.Write("Másik ember neve: ");
        string nev2 = Console.ReadLine();
        Console.Write($"{nev2} magassága: ");
        int magassag2 = int.Parse(Console.ReadLine());
        if (magassag2 <= 50 || magassag2 >= 300)
        {
            Console.WriteLine($"Valotlan magassag");
            Console.ReadKey();
            return;
        }

        if (magassag1 == magassag2)
            Console.WriteLine("Egyenlően magasok");
        else if (magassag1 > magassag2)
            Console.WriteLine($"{nev1} a magasabb");
        else
            Console.WriteLine($"{nev2} a magasabb");

        Console.ReadKey();
    }
}