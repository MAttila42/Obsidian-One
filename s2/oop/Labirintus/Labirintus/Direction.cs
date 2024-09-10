namespace Labirintus;

public class Direction
{
    public int X { get; private set; }
    public int Y { get; private set; }

    public Direction(int x, int y)
    {
        if (x * x + y * y != 1)
            throw new ArgumentException("Invalid direction coordinates!");

        X = x;
        Y = y;
    }
}
