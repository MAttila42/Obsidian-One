namespace TeglalapKeruletTerulet;

internal class Program
{
    static void Main()
    {
        float k, t;

        Console.Write("A oldal: ");
        float.TryParse(Console.ReadLine(), out float a);
        if (a <= 0)
        {
            Console.WriteLine("Csak pozitív lehet!");
            Console.ReadKey();
            return;
        }

        Console.Write("B oldal: ");
        float.TryParse(Console.ReadLine(), out float b);
        if (a <= 0)
        {
            Console.WriteLine("Csak pozitív lehet!");
            Console.ReadKey();
            return;
        }

        k = 2 * (a + b);
        t = a * b;

        Console.WriteLine($"Kerület: {k}");
        Console.WriteLine($"Terület: {t}");

        Console.ReadKey();
    }
}