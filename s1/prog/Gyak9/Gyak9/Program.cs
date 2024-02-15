namespace Gyak9
{
    class Program
    {
        static readonly char[] mh = { 'a', 'e', 'i', 'o', 'u' };
        static readonly string[] kmh = { "cs", "gy", "dz", "ly", "ny", "sz", "ty", "zs" };

        static void Main(string[] args)
        {
            string s, s2, sz;
            char ch;
            do
            {
                //magánhangzók megszámolása
                //számlálók nullára állítása
                int[] mhdb = new int[5];
                int egyeb = 0;
                for (int i = 0; i < 5; ++i) mhdb[i] = 0;

                //Szöveg bekérése (lehet benne szóköz, ezért getline!
                Console.WriteLine("Add meg a mondatot:");
                s = Console.ReadLine();

                //Átalakítás kis-betűsre
                Kisbetus(s, out sz);
                Console.WriteLine("Kis betus szoveg: " + sz);

                //Számlálás
                for (int i = 0; i < sz.Length; ++i)
                {
                    int k = Eldontes(mh, 5, sz[i]);
                    if (k > -1)
                        mhdb[k]++;
                    else
                        egyeb++;
                }

                Console.WriteLine("\nMaganhangzok:");
                for (int i = 0; i < 5; ++i)
                    Console.WriteLine(mh[i] + " betuk szama: " + mhdb[i]);
                Console.WriteLine("egyeb karakterek szama: " + egyeb);

                //Milyen jelek fordulnak elo a szovegben?
                //Itt most az eredeti szövegen dolgozunk!
                char[] jel = new char[256];
                int db;
                Kigyujt(s, jel, out db);
                Kiir(jel, db, "\nAz elso szovegben elofordulo jelek:");

                Console.WriteLine("\nKerem a masodik szoveget:");
                s2 = Console.ReadLine();
                char[] jel2 = new char[256];
                int db2;
                Kigyujt(s2, jel2, out db2);
                Kiir(jel2, db2, "\nA masodik szovegben elofordulo jelek:");

                //Mely jelek fordulnak elő mindkét szövegben
                char[] jel3 = new char[256];
                int db3;
                Metszet(jel, db, jel2, db2, jel3, out db3);
                Kiir(jel3, db3, "\nMindket szovegben elofordulo jelek:");

                //van-e benne kétjegyû mássalhangzó
                int hol, mi;
                bool van = Keres(kmh, 8, sz, out hol, out mi);
                if (van)
                    Console.WriteLine("\nTalaltam " + kmh[mi] + " betut a/az " + (hol + 1) + ". helyen.");
                else
                    Console.WriteLine("\nNem talaltam kettos massalhangzot a szovegben.");

                do
                {
                    Console.Write("\nKivanja ujra futtatni a programot? (i/I/n/N): ");
                    ch = Console.ReadKey().KeyChar;
                    ch = char.ToLower(ch);
                } while (ch != 'i' && ch != 'n');

            } while (ch == 'i');
        }

        static void Kisbetus(string s, out string sz)
        {
            sz = "";
            for (int i = 0; i < s.Length; ++i)
            {
                sz += char.ToLower(s[i]);
            }
        }

        static int Eldontes(char[] t, int n, char c)
        {
            int j = 0;
            while (j < n && c != t[j])
                ++j;
            if (j < n) return j;
            else return -1;
        }

        static void Kigyujt(string s, char[] jel, out int db)
        {
            db = 0;
            for (int i = 0; i < s.Length; ++i)
            {
                int k = Eldontes(jel, db, s[i]);
                if (k == -1)
                    jel[db++] = s[i];
            }
            return;
        }

        static void Kiir(char[] jel, int db, string szoveg)
        {
            Console.Write(szoveg);
            for (int i = 0; i < db; ++i)
            {
                if (jel[i] == ' ')
                    Console.Write("szokoz ");
                else
                    Console.Write(jel[i] + " ");
            }
            Console.WriteLine();
            return;
        }

        static void Metszet(char[] t1, int n1, char[] t2, int n2, char[] t3, out int n3)
        {
            n3 = 0;
            for (int i = 0; i < n1; ++i)
            {
                int k = Eldontes(t2, n2, t1[i]);
                if (k != -1)
                    t3[n3++] = t1[i];
            }
            return;
        }

        static bool Keres(string[] kmh, int n, string sz, out int ind, out int mit)
        {
            int i = 0;

            int hossz = sz.Length;
            bool van = false;
            mit = 0; ind = 0;

            while (i < hossz - 1 && !van)
            {
                van = Eldontes(kmh, 8, sz[i], sz[i + 1], out mit);
                ind = i++;
            }

            return van;
        }

        static bool Eldontes(string[] t, int n, char a, char b, out int ind)
        {
            int j = 0;
            bool van = false;
            ind = 0;
            while (j < n && !van)
            {

            }

            return van;
        }

    }

}