// Menyhárt Attila
// X5TGH1
// menyhartattila42@gmail.com

// Egy olimpiai versenyszámban N versenyző szeretne az olimpián indulni. Számukra 5 kvalifikációs versenyt szerveztek, melynek eredményeit ismerjük. Minden versenyen az első K helyezett kap pontot, a K. helyezett 1, az előző 3, az őt megelőző 5 pontot és így tovább, tehát 2 ponttal növekszik a pontszám helyezésenként.
// Írj programot, amely megadja azokat a versenyzőket, akik legalább egy versenyen győztek!

using System;

namespace Bead
{
    internal class Program
    {
        static void Main()
        {
            // Deklaráció
            int n;
            int[,] versenyek;
            int db;
            int[] y;

            // Beolvasás
            string[] be = Console.ReadLine().Split();
            n = int.Parse(be[0]);
            versenyek = new int[100, 5];

            for (int i = 0; i < n; i++)
            {
                string[] m = Console.ReadLine().Split();
                for (int j = 0; j < 5; j++)
                {
                    versenyek[i, j] = int.Parse(m[j]);
                }
            }

            // Feldolgozás
            db = 0;
            y = new int[100];
            for (int i = 0; i < n; i++)
            {
                if (Nyert(i, versenyek))
                {
                    y[db] = i;
                    db++;
                }
            }

            // Kiírás
            Console.WriteLine(db);
            for (int i = 0; i < db; i++)
            {
                Console.Write($"{y[i] + 1} ");
            }
        }

        static bool Nyert(int ind, int[,] versenyek)
        {
            int i = 0;
            while (i < 5 && !(versenyek[ind, i] == 1))
            {
                i++;
            }
            return i < 5;
        }
    }
}