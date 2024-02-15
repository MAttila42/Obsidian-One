using System.Text;

namespace Labirintus;

public class Labirinth
{
    private Field[,] map;

    public enum Field
    {
        Empty,
        Wall,
        Ghost,
        Treause
    };

    public Labirinth(Field[,] map)
    {
        this.map = (Field[,])map.Clone();
    }

    public Field WhatIsThere(uint x, uint y, Direction dir)
    {
        if (0 > x || this.map.GetLength(0) <= x ||
            0 > y || this.map.GetLength(1) <= y)
        {
            throw new ArgumentOutOfRangeException("The field does not exist!");
        }
        if (0 > x + dir.X || this.map.GetLength(0) <= x + dir.X ||
            0 > y + dir.Y || this.map.GetLength(1) <= y + dir.Y)
        {
            throw new ArgumentOutOfRangeException("The field does not exist!");
        }
        return this.map[x + dir.X, y + dir.Y];
    }

    public void CollectTreasure(uint x, uint y)
    {
        if (x >= this.map.GetLength(0) || x < 0 ||
            y >= this.map.GetLength(1) || y < 0)
        {
            throw new ArgumentOutOfRangeException("Invalid coordinates!");
        }

        if (this.map[x, y] != Field.Treause)
            throw new ArgumentException("There is no treasuse there!");

        this.map[x, y] = Field.Empty;
    }

    public override string ToString()
    {
        StringBuilder sb = new();
        for (int i = 0; i < this.map.GetLength(1) + 2; i++)
            sb.Append('#');
        sb.Append('\n');

        for (int i = 0; i < this.map.GetLength(0); i++)
        {
            sb.Append('#');
            for (int j = 0; j < this.map.GetLength(1); j++)
            {
                switch (this.map[i, j])
                {
                    case Field.Empty:
                        sb.Append(' ');
                        break;
                    case Field.Wall:
                        sb.Append('#');
                        break;
                    case Field.Ghost:
                        sb.Append('o');
                        break;
                    case Field.Treause:
                        sb.Append('*');
                        break;
                }
            }
            sb.Append("#\n");
        }

        for (int i = 0; i < this.map.GetLength(1) + 2; i++)
            sb.Append('#');
        sb.Append("\n");

        return sb.ToString();
    }
}
