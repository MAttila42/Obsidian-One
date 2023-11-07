namespace Idojaras;

internal class Program
{
    static void Main()
    {
        int n;
        int[] napimin = new int[100];
        int[] napimax = new int[100];
        int db;

        n = int.Parse(Console.ReadLine());
        if (n < 1 || n > 100)
            return;

        for (int i = 0; i < n; i++)
        {
            string[] m = Console.ReadLine().Split(' ');
            napimin[i] = int.Parse(m[0]);
            napimax[i] = int.Parse(m[1]);
        }

        db = 0;
        for (int i = 0; i < n; i++)
            if (napimin[i] <= 0)
                db++;

        Console.WriteLine("#");
        Console.WriteLine(db);

        int max, maxErtek;
        max = 0;
        maxErtek = napimax[0] - napimin[0];

        for (int i = 1; i < n; i++)
        {
            int d = napimax[i] - napimin[i];
            if (d > maxErtek)
            {
                max = i;
                maxErtek = d;
            }
        }

        Console.WriteLine("#");
        Console.WriteLine(max + 1);

        bool van;
        int ind;
        int j;

        j = 1;

        while (j <= n && napimax[j] >= napimin[j - 1])
            j++;

        van = j < n;

        if (van)
            ind = j + 1;
        else
            ind = -1;

        Console.WriteLine("#");
        Console.WriteLine(ind);

        db = 0;

        for (int i = 0; i < n; i++)
            if (napimin[i] <= 0 && napimax[i] > 0)
                db++;

        Console.WriteLine("#");
        Console.Write($"{db} ");

        for (int i = 0; i < n; i++)
            if (napimin[i] <= 0 && napimax[i] > 0)
                Console.Write($"{i + 1} ");

        Console.WriteLine();

        Console.ReadKey();
    }
}