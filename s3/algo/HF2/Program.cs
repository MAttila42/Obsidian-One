namespace HF2;

public class Program
{
  public static void Main()
  {
    Table table = new();
    while (true)
    {
      table.Resize();
      table.SelectStart();
      table.SelectEnd();
      table.ShowPath();
    }
  }

  // public static void Version1()
  // {
  //   Console.Write("Enter the height of the table: ");
  //   int n = int.Parse(Console.ReadLine());
  //   Console.Write("Enter the width of the table: ");
  //   int m = int.Parse(Console.ReadLine());

  //   List<Vert> table = [];
  //   for (int i = 1; i <= n; i++)
  //     for (int j = 1; j <= m; j++)
  //       table.Add(new(i, j));

  //   Console.WriteLine("Enter starting position:");
  //   Console.Write("\tx: ");
  //   int x = int.Parse(Console.ReadLine()) - 1;
  //   Console.Write("\ty: ");
  //   int y = int.Parse(Console.ReadLine()) - 1;

  //   table[x * m + y].Distance = 0;
  //   Queue<Vert> q = new();
  //   q.Enqueue(table[x * m + y]);

  //   while (q.Count != 0)
  //   {
  //     Vert u = q.Dequeue();
  //     foreach (Vert v in table.Where(u.IsNeighbor))
  //     {
  //       if (v.Distance == -1)
  //       {
  //         v.Distance = u.Distance + 1;
  //         v.Pi = u;
  //         q.Enqueue(v);
  //       }
  //     }
  //   }

  //   Console.WriteLine("Enter ending position:");
  //   Console.Write("\tx: ");
  //   x = int.Parse(Console.ReadLine()) - 1;
  //   Console.Write("\ty: ");
  //   y = int.Parse(Console.ReadLine()) - 1;

  //   Vert end = table[x * m + y];
  //   if (end.Distance == -1)
  //   {
  //     Console.WriteLine("There is no path.");
  //     return;
  //   }

  //   Stack<Vert> path = new();
  //   while (end != null)
  //   {
  //     path.Push(end);
  //     end = end.Pi;
  //   }

  //   Console.WriteLine($"Need to make at least {path.Count - 1} moves.");
  //   Console.WriteLine("Shortest path:");
  //   foreach (Vert v in path)
  //     Console.WriteLine($"\t({v.X}, {v.Y})");
  // }
}
