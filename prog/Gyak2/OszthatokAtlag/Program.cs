namespace OszthatokAtlag;

internal class Program
{
    static void Main()
    {
        int k;

        do
        {
            Console.Write("k = ");
            k = int.Parse(Console.ReadLine());
        } while (k < 1 || k > 100);

        int szum = 0;
        int db = 0;

        for (int i = k; i <= 100; i += k)
        {
            szum += i;
            db++;
        }

        double atlag = (double)szum / db;

        Console.WriteLine($"Oszthatók átlaga: {atlag}");

        Console.ReadKey();
    }
}