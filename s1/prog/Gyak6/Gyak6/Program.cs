namespace Elso;

class Program
{
    static void Main()
    {
        Console.WriteLine("Fuggvenyek keszitese");

        int i, j;
        Console.WriteLine("maximum fuggveny tesztelese");
        i = OlvasInt("kerem az elso egesz szamot:");
        j = OlvasInt("kerem a masodik egesz szamot:");
        Console.WriteLine("A nagyobbik: " + Max(i, j));
        float x, y;
        x = OlvasFloat("kerem az elso valos szamot:");
        y = OlvasFloat("kerem a masodik valos szamot:");
        Console.WriteLine("A nagyobbik: " + Max(x, y));

        Console.WriteLine("Csere fuggveny tesztelese");
        Console.WriteLine("csere elott:" + i + " " + j);
        Swap(ref i, ref j);
        Console.WriteLine("csere utan:" + i + " " + j);
        Console.WriteLine("csere elott:" + x + " " + y);
        Swap(ref x, ref y);
        Console.WriteLine("csere utan:" + x + " " + y);

    }

    static int Max(int a, int b)
    {
        return a < b ? b : a;
    }

    static float Max(float a, float b)
    {
        return a < b ? b : a;
    }

    static void Swap(ref int a, ref int b)
    {
        int tmp;
        tmp = a;
        a = b;
        b = tmp;
        return;
    }

    static void Swap(ref float a, ref float b)
    {
        float tmp;
        tmp = a;
        a = b;
        b = tmp;
        return;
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
