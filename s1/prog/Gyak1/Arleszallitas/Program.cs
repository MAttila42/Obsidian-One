namespace Arleszallitas;

internal class Program
{
    static void Main()
    {
        Console.Write("Ár: ");
        int ar = int.Parse(Console.ReadLine());
        if (ar <= 0)
        {
            Console.WriteLine("Az ár csak pozitív lehet");
            Console.ReadKey();
            return;
        }

        Console.Write("Százalék: ");
        int szazalek = int.Parse(Console.ReadLine());
        if (szazalek <= 0 || szazalek >= 100)
        {
            Console.WriteLine("A százalék csak 0 és 100 között lehet");
            Console.ReadKey();
            return;
        }

        int ujAr = ar * (100 - szazalek) / 100;
        Console.WriteLine($"Új ár: {ujAr}");

        Console.ReadKey();
    }
}