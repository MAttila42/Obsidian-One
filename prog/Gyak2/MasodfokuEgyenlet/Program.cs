namespace MasodfokuEgyenlet;

internal class Program
{
    static void Main()
    {
        double a, b, c;
        string sz;
        double x1, x2;

        Console.Write("a = ");
        a = int.Parse(Console.ReadLine());
        Console.Write("b = ");
        b = int.Parse(Console.ReadLine());
        Console.Write("c = ");
        c = int.Parse(Console.ReadLine());

        if (a == 0)
            if (b == 0)
                if (c == 0)
                {
                    sz = "Azonosság";
                    Console.WriteLine(sz);
                }
                else
                {
                    sz = "Ellentmondás";
                    Console.WriteLine(sz);
                }
            else
            {
                sz = "Lineáris";
                x1 = -c / b;
                Console.WriteLine($"{sz}\nx = {x1}");
            }
        else
        {
            double d = b * b - 4 * a * c;
            if (d < 0)
            {
                sz = "Nincs valós megoldás";
                Console.WriteLine(sz);
            }
            if (d == 0)
            {
                sz = "Kétszeres multiplicitású a gyök";
                x1 = b / (2 * a);
                Console.WriteLine($"{sz}\nx = {x1}");
            }
            if (d > 0)
            {
                x1 = (-b - Math.Sqrt(d)) / (2 * a);
                x2 = (-b + Math.Sqrt(d)) / (2 * a);
                Console.WriteLine($"x1 = {x1}\nx2 = {x2}");
            }
        }

        Console.ReadKey();
    }
}