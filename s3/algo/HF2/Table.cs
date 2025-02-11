namespace HF2;

public class Table
{
  private readonly List<Vert> table;

  private int n;
  private int m;

  private Vert start;
  private Vert end;
  private Vert[] path;

  public Table() : this(8, 8) { }

  public Table(int n, int m)
  {
    this.table = [];
    this.n = n;
    this.m = m;
    this.path = [];
    InitTable();
  }

  public void Resize()
  {
    InitTable();
    ConsoleKeyInfo key;
    do
    {
      Console.Clear();
      Console.WriteLine("Use the arrow keys to resize the table.");
      Console.WriteLine("Press [Enter] to confirm.");
      Draw();
      key = Console.ReadKey();
      if (key.Key == ConsoleKey.UpArrow)
        n = Math.Max(1, n - 1);
      else if (key.Key == ConsoleKey.DownArrow)
        n++;
      else if (key.Key == ConsoleKey.LeftArrow)
        m = Math.Max(1, m - 1);
      else if (key.Key == ConsoleKey.RightArrow)
        m++;
      InitTable();
    } while (key.Key != ConsoleKey.Enter);
  }

  public void SelectStart()
  {
    int x = n / 2;
    int y = m / 2;
    this.start = table[x * m + y];
    ConsoleKeyInfo key;
    do
    {
      Console.Clear();
      Console.WriteLine("Use the arrow keys to select the starting position.");
      Console.WriteLine("Press [Enter] to confirm.");
      Draw();
      key = Console.ReadKey();
      if (key.Key == ConsoleKey.UpArrow)
        x = Math.Max(0, x - 1);
      else if (key.Key == ConsoleKey.DownArrow)
        x = Math.Min(n - 1, x + 1);
      else if (key.Key == ConsoleKey.LeftArrow)
        y = Math.Max(0, y - 1);
      else if (key.Key == ConsoleKey.RightArrow)
        y = Math.Min(m - 1, y + 1);
      this.start = table[x * m + y];
    } while (key.Key != ConsoleKey.Enter);
  }

  public void SelectEnd()
  {
    int x = n / 2;
    int y = m / 2;
    this.end = table[x * m + y];
    ConsoleKeyInfo key;
    do
    {
      Console.Clear();
      Console.WriteLine("Use the arrow keys to select the ending position.");
      Console.WriteLine("Press [Enter] to confirm.");
      Draw();
      key = Console.ReadKey();
      if (key.Key == ConsoleKey.UpArrow)
        x = Math.Max(0, x - 1);
      else if (key.Key == ConsoleKey.DownArrow)
        x = Math.Min(n - 1, x + 1);
      else if (key.Key == ConsoleKey.LeftArrow)
        y = Math.Max(0, y - 1);
      else if (key.Key == ConsoleKey.RightArrow)
        y = Math.Min(m - 1, y + 1);
      this.end = table[x * m + y];
    } while (key.Key != ConsoleKey.Enter);
  }

  public void ShowPath()
  {
    ProcessTable();
    Console.Clear();

    Vert v = this.end;
    if (v.Distance == -1)
    {
      Console.WriteLine("There is no path from start to end.");
      Console.WriteLine("Press any key to retry.");
      Draw();
      Console.ReadKey();
      return;
    }

    Stack<Vert> path = [];
    while (v != null)
    {
      path.Push(v);
      v = v.Pi;
    }
    this.path = [.. path];

    Console.WriteLine($"Need to make at least {this.end.Distance} moves.");
    Console.WriteLine("Shortest path:");
    Draw();
    Console.WriteLine();
    Console.WriteLine("Press any key to retry.");
    Console.ReadKey();
  }

  private void InitTable()
  {
    this.table.Clear();
    for (int i = 1; i <= n; i++)
      for (int j = 1; j <= m; j++)
        this.table.Add(new(i, j));
    this.start = null;
    this.end = null;
    this.path = [];
  }

  private void Draw()
  {
    ConsoleColor defaultColor = Console.BackgroundColor;
    Console.WriteLine();
    Console.Write("   ");
    for (int i = 0; i < m; i++)
      Console.Write($"{i + 1,-2}");
    Console.WriteLine();
    for (int i = 0; i < n; i++)
    {
      Console.Write($"{i + 1,2} ");
      for (int j = 0; j < m; j++)
      {
        Vert v = table[i * m + j];
        if (this.end == v)
          Console.BackgroundColor = ConsoleColor.Red;
        else if (this.start == v)
          Console.BackgroundColor = ConsoleColor.Green;
        else if (this.path.Contains(v))
          Console.BackgroundColor = ConsoleColor.Blue;
        else if (i % 2 == j % 2)
          Console.BackgroundColor = ConsoleColor.Black;
        else
          Console.BackgroundColor = ConsoleColor.White;
        Console.Write("  ");
      }
      Console.BackgroundColor = defaultColor;
      Console.WriteLine();
    }
  }

  private void ProcessTable()
  {
    this.start.Distance = 0;
    Queue<Vert> q = new();
    q.Enqueue(this.start);

    while (q.Count != 0)
    {
      Vert u = q.Dequeue();
      foreach (Vert v in table.Where(u.IsNeighbor))
      {
        if (v.Distance == -1)
        {
          v.Distance = u.Distance + 1;
          v.Pi = u;
          q.Enqueue(v);
        }
      }
    }
  }
}
