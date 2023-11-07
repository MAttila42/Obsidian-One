namespace LNKO;

internal class Program
{
    static void Main()
    {
        int a, b, oszto;

        do
        {
            Console.Write("a = ");
            a = int.Parse(Console.ReadLine());
        } while (a < 1);

        do
        {
            Console.Write("b = ");
            b = int.Parse(Console.ReadLine());
        } while (b < 1);

        int maradek = a % b;

        while (maradek > 0)
        {
            a = b;
            b = maradek;
            maradek = a % b;
        }

        oszto = b;
        Console.WriteLine($"A legnagyobb közös osztó: {oszto}");

        Console.ReadKey();
    }
}