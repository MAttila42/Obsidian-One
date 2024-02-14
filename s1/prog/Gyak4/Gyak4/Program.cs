using System.Data;

namespace Gyak4;

internal class Program
{
    private static readonly string[] kartyak = { "VII", "VIII", "IX", "X", "Also", "Felso", "Kiraly", "Asz" };
    private static readonly int[] ertekek = { 7, 8, 9, 10, 2, 3, 4, 11 };

    static void Main()
    {
        Console.Write("Huszonegy");

        int n, sum = 0;
        string lap, s;
        bool hiba;
        char c;

        do
        {
            int[] db = new int[8];
            Console.Write("\nLehetseges lapok:");
            for (int i = 0; i < 8; i++)
                Console.Write(kartyak[i] + " ");

            Console.Write("\nA lapok ertekei:");
            for (int i = 0; i < 8; i++)
                Console.Write(ertekek[i] + " ");

            do
            {
                Console.WriteLine("\nmennyi");
                int.TryParse(Console.ReadLine(), out n);
                hiba = n < 1 || n > 32;
            } while (hiba);

            sum = 0;

            for (int i = 1; i <= n; i++)
            {
                int j;
                do
                {
                    Console.Write(i + ". lapod: ");
                    lap = Console.ReadLine();
                    j = 0;
                    while (j < 8 && kartyak[j] != lap) j++;
                    hiba = (j == 8) || db[j] == 4;
                    if (hiba)
                    {
                        if (j == 8)
                            Console.WriteLine("Ilyen lap nincs");
                        else
                            Console.WriteLine("Nincs több ilyen lap a pakliban");
                    }
                } while (hiba);
                Console.WriteLine("Erteke: " + ertekek[j]);
                sum += ertekek[j];
                db[j]++;
            }


            Console.WriteLine("\nLapjaid osszerteke:" + sum);
            do
            {
                Console.Write("\nFutassuk ujra (i/n):");
                c = Console.ReadKey().KeyChar;
                hiba = (c != 'i' && c != 'n');
                if (hiba)
                    Console.WriteLine("Helyes valasz: i/n");
            } while (hiba);

        }
        while (c == 'i');
        Console.WriteLine("Viszontlatasra");
    }
}