namespace Labirintus;

internal class Program
{
    static void Main()
    {
        Labirinth.Field[,] map = new Labirinth.Field[2, 2]
        {
                {
                    Labirinth.Field.Empty,
                    Labirinth.Field.Wall
                },
                {
                    Labirinth.Field.Ghost,
                    Labirinth.Field.Treause
                }
        };
        Labirinth lab = new(map);
        Console.WriteLine($"{lab}");

        try
        {
            Console.WriteLine("\nMi van ott? (0, 0, Le)");
            Console.WriteLine(lab.WhatIsThere(0, 0, new(1, 0)));
        }
        catch (ArgumentOutOfRangeException ex)
        {
            Console.WriteLine(ex.Message);
        }
        catch (Exception)
        {
            Console.WriteLine("Unknown error.");
        }
        Console.WriteLine($"\n{lab}");

        try
        {
            Console.WriteLine("Kincs begyűjtése (1, 1)");
            lab.CollectTreasure(1, 1);
        }
        catch (ArgumentOutOfRangeException ex)
        {
            Console.WriteLine(ex.Message);
        }
        catch (ArgumentException ex)
        {
            Console.WriteLine(ex.Message);
        }
        catch (Exception)
        {
            Console.WriteLine("Unknown error.");
        }
        Console.WriteLine($"\n{lab}");

        try
        {
            Console.WriteLine("Kincs begyűjtése (1, 0)");
            lab.CollectTreasure(1, 1);
        }
        catch (ArgumentOutOfRangeException ex)
        {
            Console.WriteLine(ex.Message);
        }
        catch (ArgumentException ex)
        {
            Console.WriteLine(ex.Message);
        }
        catch (Exception)
        {
            Console.WriteLine("Unknown error.");
        }
        Console.WriteLine($"\n{lab}");
    }
}