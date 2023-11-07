namespace FagyosAtlag;

internal class Program
{
    static void Main()
    {
        //Tömb lefoglalása
        const int max_meret = 100; //tömb elemeinek maximális száma
        float[] h = new float[max_meret]; //hõmérsékleteket tartalmazó tömb
        int n = -1; //hány eleme van a tömbnek (n>=0) -1 jelzi, hogy még nem volt beolvasás
        bool hiba; //ellenőrzött beolvasáshoz
                   //Menü rendszer
        int mdb = 9; //Menüpontok száma
        int v; //Melyik pontot választja
        do
        {
            //Menu kiirása
            Console.WriteLine("\nMenu:");
            Console.WriteLine("1. Adatok beolvasasa");
            Console.WriteLine("2. Adatok kiirasa");
            Console.WriteLine("3. Fagyos napok atlaga");
            Console.WriteLine("4. Van-e olyan ertek, amelyik kisebb a szomszedai atlaganal");
            Console.WriteLine("5. Melyik ket nap kozott a legnagyobb az elteres");
            Console.WriteLine("6. Melyik volt az utolso fagyos nap");
            Console.WriteLine("7. Lehuleses napok darabszama es sorszamai");
            Console.WriteLine("8. Lehuleses napok elotti napok kozul a legmelegebb");
            Console.WriteLine("9. Kilepes");
            do
            {
                Console.Write("Melyiket valasztod:");
                hiba = !int.TryParse(Console.ReadKey().KeyChar.ToString(), out v) || v < 1 || v > mdb;
                if (hiba)
                    Console.WriteLine("1 es " + mdb + " kozotti egesz szamot kerek, add meg ujra!");
                if (n == -1 && v != mdb && v != 1)
                {
                    hiba = true;
                    Console.WriteLine("\nMeg nem olvastal be adatot, valaszd az 1. vagy " + mdb + ". pontot!");
                }
            } while (hiba);
            Console.WriteLine();
            switch (v)
            {
                case 1:
                    {//Végjelig történő olvasás (az utolsó adat után nem számot ütünk)
                        bool vege = false;
                        n = 0;
                        Console.WriteLine("Adja meg az adatokat sorban, a vegen usson egy betut.");
                        do
                        {
                            do
                            {
                                Console.WriteLine(n + 1 + ". adat:");
                                vege = !float.TryParse(Console.ReadLine(), out h[n]);
                                hiba = false;
                                if (!vege)
                                { //számot írt be
                                    hiba = h[n] < -30 || h[n] > 20; //ellenõrizzük az elõfeltételt
                                    if (hiba)
                                    {
                                        Console.WriteLine("Helytelen az adat, vagy extra karakterek, add meg ujra (-30 es 20 kozott legyen)!");
                                    }
                                }
                            } while (hiba);
                            if (!vege)
                            {
                                n++;
                                if (n == max_meret)
                                {
                                    Console.WriteLine("Tobb adatot nem tudok feldolgozni, a beolvasas leall!");
                                    vege = true;
                                }
                            }
                        } while (!vege);

                        break;
                    }
                case 2:
                    {//Az adatok visszaírása
                        Console.WriteLine("Adatok szama: " + n);
                        Console.WriteLine("A beolvasott adatok: ");
                        for (int i = 0; i < n; ++i)
                            Console.Write(h[i] + "\t");
                        Console.WriteLine();
                        break;
                    }
                case 3:
                    {//Megszámolás és összegzés
                        int db = 0;
                        double sum = 0;

                        for (int i = 0; i < n; i++)
                        {
                            if (h[i] < 0)
                            {
                                sum += h[i];
                                db++;
                            }
                        }

                        if (db == 0)
                        {
                            Console.WriteLine("Nem volt fagyos nap");
                        }
                        else
                        {
                            Console.WriteLine($"A fagyos napok átlaga: {sum / db}");
                        }

                        break;
                    }
                case 4:
                    {//Kereses
                        int i = 1;
                        while (i <= n - 2 && h[i] >= (h[i - 1] + h[i + 1]) / 2) ++i;
                        if (i > n - 2)
                        {
                            Console.WriteLine("nincs");
                        }
                        else
                        {
                            Console.WriteLine($"{i} {i + 1} {i + 2}");
                        }

                        break;
                    }
                case 5:
                    {//Maximum kivalasztas
                        if (n < 2)
                        {
                            Console.WriteLine("Kevés adat");
                        }
                        else
                        {
                            int max = 1;
                            double maxertek = Math.Abs(h[0] - h[1]);
                            for (int i = 1; i < n - 1; i++)
                            {
                                double d = Math.Abs(h[i] - h[i + 1]);
                                if (d > maxertek)
                                {
                                    max = i;
                                    maxertek = d;
                                }
                            }
                            Console.WriteLine($"Maxertek: {maxertek}");
                            Console.WriteLine($"{max + 1} {max + 2}");
                        }
                        break;
                    }
                case 6:
                    {//Kereses
                        if (h[n - 1] < 0)
                        {
                            Console.WriteLine("Nem volt ilyen nap");
                        }
                        else
                        {
                            int i = n - 1;
                            while (h[i] >= 0) i--;
                            Console.WriteLine(i + 1);
                        }
                        break;
                    }
                case 7:
                case 8:
                    {//Kivalogatas
                        int db = 0;
                        int elso = -1;

                        for (int i = 1; i < n; i++)
                        {
                            if (h[i] + 5 <= h[i - 1])
                            {
                                if (elso == -1)
                                {
                                    elso = i;
                                }
                                db++;
                                Console.Write($"{i}\t");
                            }
                        }
                        Console.WriteLine($"\ndb: {db}");

                        if (v == 7) break;
                        //Maximum kiválasztas a kiválogatás eredményén
                        if (elso == 0)
                        {
                            Console.WriteLine("Nincs ilyen nap");
                        }
                        else
                        {
                            int max = 0;
                            double maxertek = h[0];
                            for (int i = 0; i < elso; i++)
                            {
                                double d = h[i];
                                if (d > maxertek)
                                {
                                    max = i;
                                    maxertek = d;
                                }
                            }
                            Console.WriteLine($"Max: {max + 1}\nMaxertek: {maxertek}");
                        }

                        break;
                    }

                default:
                    {
                        Console.WriteLine("Viszontlatasra!");
                        break;
                    }
            }

        } while (v != mdb);
    }
}