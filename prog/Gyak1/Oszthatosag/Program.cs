namespace Oszthatosag;

internal class Program
{
    static void Main()
    {
        Console.Write("Osztandó: ");
        int osztando = int.Parse(Console.ReadLine());

        Console.Write("Osztó: ");
        int oszto = int.Parse(Console.ReadLine());
        if (oszto == 0)
        {
            Console.WriteLine("Nullával csak Chuck Norris tud osztani! >:(");
            Console.ReadKey();
            return;
        }

        bool oszthato = osztando % oszto == 0;
        string kimenet = $"{(oszthato ? "O" : "Nem o")}sztható";
        Console.WriteLine(kimenet);

        Console.ReadKey();
    }
}