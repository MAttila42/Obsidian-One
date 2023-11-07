namespace Harom;

class Program
{
    static void Main()
    {
        Console.WriteLine("Fuggvenyek keszitese");

        int meddig = OlvasPozitiv("Meddig irjam ki a primszamokat:");
        for (int i = 2; i <= meddig; ++i)
        {
            if (Prim(i))
                Console.Write(i + "\t");
        }
        Console.WriteLine();

        const int maxmeret = 100;
        int[] a = new int[maxmeret];
        int n;
        Olvas(ref a, out n, maxmeret);
        int[] z = new int[n];
        int db;
        Valogat(ref a, n, ref z, out db);
        Kiir(a, n, z, db);

    }

    static bool Prim(int k)
    {
        //Egy számról úgy fogjuk eldönteni, hogy prímszám-e, hogy megvizsgáljuk, hogy van-e osztója a 2 és a szám négyzetgyöke által meghatározott zárt intervallumban.

        if (k < 2) return false;
        for (int i = 2; i <= MathF.Sqrt(k); ++i)
        {
            if (k % i == 0) return false;
        }
        return true;
    }

    static void Valogat(ref int[] honnan, int n, ref int[] hova, out int db)
    {
        db = 0;
        int ind2 = n - 1;
        for (int i = 0; i < n; i++)
        {
            if (Prim(honnan[i]))
            {
                hova[db] = honnan[i];
                db++;
            }
            else
            {
                hova[ind2] = honnan[i];
                ind2--;
            }
        }
    }

    static void Kiir(int[] adatok, int n, int[] indexek, int db)
    {

    }

    static void Olvas(ref int[] mibe, out int meret, int maxmeret)
    {
        bool hiba;
        string sz;
        do
        {
            sz = "Hany adat lesz: ";
            meret = OlvasPozitiv(sz);
            hiba = meret > maxmeret;
            if (hiba)
            {
                Console.WriteLine("Legfeljebb " + maxmeret + " lehet, add meg ujra!");
            }
        } while (hiba);
        Console.WriteLine("Kerem az adatokat");
        for (int i = 0; i < meret; ++i)
        {
            sz = "";
            sz += (i + 1) + ". adat:";
            mibe[i] = OlvasInt(sz);
        }
    }

    static int OlvasPozitiv(string sz)
    {
        bool hiba;
        int e;
        do
        {
            e = OlvasInt(sz);
            hiba = e <= 0;
            if (hiba)
            {
                Console.WriteLine("Pozitiv legyen! Add meg ujra!");
            }
        } while (hiba);
        return e;
    }

    static int OlvasInt(string sz)
    {
        bool hiba;
        int e;
        do
        {
            Console.Write(sz);
            hiba = !int.TryParse(Console.ReadLine(), out e);
            if (hiba)
            {
                Console.WriteLine("Ez nem egesz szam, add meg ujra!");
            }
        } while (hiba);
        return e;
    }

    static float OlvasFloat(string sz)
    {
        bool hiba;
        float e;
        do
        {
            Console.Write(sz);
            hiba = !float.TryParse(Console.ReadLine(), out e);
            if (hiba)
            {
                Console.WriteLine("Ez nem valos szam, add meg ujra!");
            }
        } while (hiba);
        return e;
    }
}