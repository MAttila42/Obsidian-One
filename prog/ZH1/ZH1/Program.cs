// Menyhárt Attila
// X5TGH1

using System;

namespace ZH1
{
    internal class Program
    {
        static void Main()
        {
            char repeat;
            do
            {
                // Deklaráció
                int n;
                int[] t = new int[100];
                int db;
                int[] m = new int[100];
                bool van;
                int ind1, ind2;

                // Beolvasás
                bool hiba;
                do
                {
                    Console.Write("Elemek száma: ");
                    int.TryParse(Console.ReadLine(), out n);
                    hiba = n < 3 || n > 100;

                    if (hiba)
                    {
                        Console.WriteLine("Minimum 3, legfeljebb 100 lehet az érték.");
                    }
                } while (hiba);

                int tDb = 0;
                while (tDb < n)
                {
                    Console.Write($"{tDb + 1}. elem: ");
                    string be = Console.ReadLine();
                    int.TryParse(be, out t[tDb]);
                    hiba = t[tDb] < 0 || t[tDb] > 100 || be == "";

                    if (hiba)
                    {
                        Console.WriteLine("Minimum 0, legfeljebb 100 lehet az érték.");
                    }
                    else
                    {
                        tDb++;
                    }
                }
                Console.WriteLine();

                // Megoldás
                db = 0;
                int max = t[0];
                for (int i = 1; i < n - 1; i++)
                {
                    if (t[i] > max && t[i] > t[i + 1])
                    {
                        m[db] = i;
                        db++;
                    }

                    if (t[i] > max)
                    {
                        max = t[i];
                    }
                }

                int i2 = 0;
                int j = 0;
                ind1 = 0;
                ind2 = 0;
                van = false;
                while (i2 <= n - 1 && !van)
                {
                    j = i2 + 1;
                    while (j <= n && t[i2] != t[j])
                    {
                        j++;
                    }

                    van = j <= n;
                    if (!van)
                    {
                        i2++;
                    }
                }
                if (van)
                {
                    ind1 = i2;
                    ind2 = j;
                }

                //  Kiírás
                Console.Write($"{db} ilyen elem van{(db == 0 ? "." : $", sorszám{(db == 1 ? "a" : "uk")}: ")}");
                for (int i = 0; i < db; i++)
                {
                    Console.Write($"{m[i] + 1} ");
                }
                Console.WriteLine();

                if (van)
                {
                    Console.Write($"Van ismétlődő szám: {t[ind1]}\t");
                    Console.Write($"Első előfordulás: {ind1 + 1}.\t");
                    Console.Write($"Második előfordulás: {ind2 + 1}.");
                    Console.WriteLine();
                }
                else
                {
                    Console.WriteLine($"Nincs ismétlődő szám.");
                }
                Console.WriteLine();

                // Újrakezdés
                Console.Write("Kívánja megoldani a feladatot új adatokkal? (i/N): ");
                repeat = Console.ReadKey().KeyChar;
                repeat = char.ToLower(repeat);
                Console.WriteLine("\n");
            }
            while (repeat == 'i');
        }
    }
}