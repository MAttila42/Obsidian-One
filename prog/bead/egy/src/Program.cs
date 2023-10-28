// Menyhárt Attila
// X5TGH1
// menyhartattila42@gmail.com

// A Kínai Nagy Falon N őrhelyet létesítettek. Közülük azonban csak M helyen van őrség. Két szomszédos őrhely közötti fal őrzött, ha legalább az egyik végén van őrség. Őrzött szakasznak nevezzük az egymást követő őrzött falak nem bővíthető sorozatát.
// Készíts programot, amely megadja az őrzött szakaszok számát!

using System;

namespace Bead
{
    internal class Program
    {
        static void Main()
        {
            // Deklaráció
            string be;
            int bastyaDb, orDb;
            int db;
            bool[] p;

            // Beolvasás
            Console.Error.Write("Őrhelyek és őrségek száma: ");
            be = Console.ReadLine();
            string[] m = be.Split();
            bastyaDb = int.Parse(m[0]);
            orDb = int.Parse(m[1]);
            p = new bool[bastyaDb];

            for (int i = 0; i < orDb; i++)
            {
                Console.Error.Write("{0}. őr pozíciója: ", i + 1);
                int ind = int.Parse(Console.ReadLine()) - 1;
                p[ind] = true;
            }

            // Feldolgozás
            db = 0;
            for (int i = 0; i < bastyaDb; i++)
                if (p[i] && ((i == 0) || (i == 1 && !p[0]) || (i > 1 && !p[i - 2] && !p[i - 1])))
                    db++;

            // Kiírás
            Console.Error.Write("Őrzött szakaszok száma: ");
            Console.WriteLine(db);

            Console.ReadKey();
        }
    }
}