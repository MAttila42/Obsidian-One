namespace Faktorialis;

internal class Program
{
    static void Main()
    {
        int fakt = 1;

        for (int i = 1; i <= 15; i++)
        {
            fakt *= i;
            Console.WriteLine(fakt);
        }

        Console.ReadKey();
    }
}