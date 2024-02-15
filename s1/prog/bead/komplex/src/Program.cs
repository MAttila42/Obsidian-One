/*
  Készítette: Menyhárt Attila
  Neptun: X5TGH1
  E-mail: menyhartattila42@gmail.com
  Feladat: Nagyon meleg település/ Ahol a minimum nagyobb, mint máshol a maximum
*/

using System;

namespace X5TGH1
{
	internal class Program
	{
		static void Main()
		{
			// deklarálás: bemenet
			int[,] hőmérsékletek;

			// deklarálás: kimenet
			bool van;
			int ind;

			hőmérsékletek = Beolvas();
			(van, ind) = Keres(hőmérsékletek);
			Kiír(van, ind);
		}

		static int[,] Beolvas()
		{
			if (Console.IsInputRedirected)
			{
				return BeolvasBíró();
			}
			else
			{
				return BeolvasKézi();
			}
		}

		static int[,] BeolvasBíró()
		{
			string[] sor = Console.ReadLine().Split();
			int n = int.Parse(sor[0]);
			int m = int.Parse(sor[1]);

			int[,] hőmérsékletek = new int[n, m];
			for (int i = 0; i < n; i++)
			{
				sor = Console.ReadLine().Split();
				for (int j = 0; j < m; j++)
				{
					hőmérsékletek[i, j] = int.Parse(sor[j]);
				}
			}

			return hőmérsékletek;
		}

		static int[,] BeolvasKézi()
		{
			int n, m;
			bool jo;

			do
			{
				Console.ResetColor();
				Console.Write("Települések száma: ");
				jo = int.TryParse(Console.ReadLine(), out n) && n > 0;
				if (!jo)
				{
					Console.ForegroundColor = ConsoleColor.Red;
					Console.WriteLine("Pozitív egész szám kell!");
				}
			} while (!jo);
			do
			{
				Console.ResetColor();
				Console.Write("Települések száma: ");
				jo = int.TryParse(Console.ReadLine(), out m) && m > 0;
				if (!jo)
				{
					Console.ForegroundColor = ConsoleColor.Red;
					Console.WriteLine("Pozitív egész szám kell!");
				}
			} while (!jo);

			int[,] hőmérsékletek = new int[n, m];
			for (int i = 0; i < n; i++)
			{
				for (int j = 0; j < m; j++)
				{
					do
					{
						Console.ResetColor();
						Console.Write($"{i + 1}. település {j + 1}. nap előrejelzése: ");
						jo = int.TryParse(Console.ReadLine(), out hőmérsékletek[i, j]);
						if (!jo)
						{
							Console.ForegroundColor = ConsoleColor.Red;
							Console.WriteLine("Egész szám kell!");
						}
					} while (!jo);
				}
			}

			return hőmérsékletek;
		}

		static (bool van, int ind) Keres(int[,] hőmérsékletek)
		{
			int ind = 0;
			int n = hőmérsékletek.GetLength(0);

			while (ind < n && !NagyonMeleg(hőmérsékletek, ind)) ind++;

			return (ind < n, ind);
		}

		static bool NagyonMeleg(int[,] hőmérsékletek, int ind)
		{
			int i = 0;
			int n = hőmérsékletek.GetLength(0);

			while (i < n && !(Leghidegebb(hőmérsékletek, ind) > Legmelegebb(hőmérsékletek, i))) i++;

			return i < n;
		}

		static int Leghidegebb(int[,] hőmérsékletek, int ind)
		{
			int minért = hőmérsékletek[ind, 0];
			int m = hőmérsékletek.GetLength(1);

			for (int i = 1; i < m; i++)
			{
				if (hőmérsékletek[ind, i] < minért)
				{
					minért = hőmérsékletek[ind, i];
				}
			}

			return minért;
		}

		static int Legmelegebb(int[,] hőmérsékletek, int ind)
		{
			int maxért = hőmérsékletek[ind, 0];
			int m = hőmérsékletek.GetLength(1);

			for (int i = 1; i < m; i++)
			{
				if (hőmérsékletek[ind, i] > maxért)
				{
					maxért = hőmérsékletek[ind, i];
				}
			}

			return maxért;
		}

		static void Kiír(bool van, int ind)
		{

			if (Console.IsInputRedirected)
			{
				KiírBíró(van, ind);
			}
			else
			{
				KiírKézi(van, ind);
			}
		}

		static void KiírBíró(bool van, int ind)
		{
			if (!van)
			{
				Console.WriteLine(-1);
			}
			else
			{
				Console.WriteLine(ind + 1);
			}
		}

		static void KiírKézi(bool van, int ind)
		{
			Console.ForegroundColor = ConsoleColor.Green;

			if (!van)
			{
				Console.WriteLine("Nincs a feltételnek megfelelő település!");
			}
			else
			{
				Console.WriteLine($"A(z) {ind + 1}. település nagyon meleg.");
			}

			Console.ResetColor();
			Console.WriteLine();
			ConsoleColor tempForeground = Console.ForegroundColor;
			Console.ForegroundColor = Console.BackgroundColor;
			Console.BackgroundColor = tempForeground;
			Console.WriteLine("Kérem nyomjon [ENTER]-t a folytatáshoz!");
			Console.ResetColor();
			Console.ReadLine();
		}
	}
}
