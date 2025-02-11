namespace HF2;

public class Vert(int x, int y)
{
  public int X { get; set; } = x;
  public int Y { get; set; } = y;

  public int Distance { get; set; } = -1;
  public Vert Pi { get; set; }

  public bool IsNeighbor(Vert v)
  {
    return Math.Abs(X - v.X) == 1 && Math.Abs(Y - v.Y) == 2 ||
      Math.Abs(X - v.X) == 2 && Math.Abs(Y - v.Y) == 1;
  }
}
