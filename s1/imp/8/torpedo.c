#include <stdio.h>

#define HEIGHT 10
#define WIDTH 10

void init(int t[HEIGHT][WIDTH], int n[4]);
void printTable(int t[HEIGHT][WIDTH], int n[4]);
int submit(
	int t[HEIGHT][WIDTH],
	int n[4],
	char c,
	int r,
	int len,
	char dir);
int isValid(int t[HEIGHT][WIDTH], int rInd, int cInd);
int validate(int n[4]);

int main()
{
	int table[HEIGHT][WIDTH];
	int numberOfShips[4];

	init(table, numberOfShips);
	submit(table, numberOfShips, 'A', 1, 3, '|');
	submit(table, numberOfShips, 'C', 6, 5, '-');
	printTable(table, numberOfShips);

	return 0;
}

void init(int t[HEIGHT][WIDTH], int n[4])
{
	for (int i = 0; i < HEIGHT; i++)
		for (int j = 0; j < WIDTH; j++)
			t[i][j] = 0;

	for (int i = 0; i < 4; i++)
		n[i] = 0;
}

void printTable(int t[HEIGHT][WIDTH], int n[4])
{
	for (int i = 0; i < HEIGHT; i++)
	{
		for (int j = 0; j < WIDTH; j++)
			printf("%c ", t[i][j] ? 'H' : '~');
		printf("\n");
	}

	for (int i = 0; i < 4; i++)
		printf("%d ", n[i]);
	printf("\n");
}

/* Return values:
 * 0 - Succesful placement
 * 1 - Not proper length
 * 2 - Out of bounds horizontally
 * 3 - Out of bounds vertically
 * 4 - Neighbouring ship
 * 5 - Not a valid direction
 */
int submit(int t[HEIGHT][WIDTH], int n[4], char c, int r, int len, char dir)
{
	if (len < 2 || len > 5)
	{
		fprintf(stderr, "Not proper length\n");
		return 1;
	}

	int rInd = r - 1;
	int cInd = c - 'A';

	if ('-' == dir)
	{
		if (cInd + len > WIDTH)
		{
			fprintf(stderr, "Out of bounds horizontally\n");
			return 2;
		}

		for (int i = 0; i < len; i++)
			if (!isValid(t, rInd, cInd + i))
			{
				fprintf(stderr, "Neighbouring ship\n");
			}
		for (int i = 0; i < len; i++)
			t[rInd][cInd + i] = 7; // Bármi lehet, csak ne 0 (Szimplán True értéket tárolunk)
		n[len - 2] += 1;
	}
	else if ('|' == dir)
	{
		if (rInd + len > HEIGHT)
		{
			fprintf(stderr, "Out of bounds vertically\n");
			return 2;
		}

		for (int i = 0; i < len; i++)
			if (!isValid(t, rInd + i, cInd))
			{
				fprintf(stderr, "Neighbouring ship\n");
				return 4;
			}
		for (int i = 0; i < len; i++)
			t[rInd + i][cInd] = 7;
		n[len - 2] += 1;
	}
	else
	{
		fprintf(stderr, "Not a valid direction\n");
		return 5;
	}
	return 0;
}

/* Return values:
 * 0 - False -> Ship not placeable
 * 1 - True -> Ship placeable
 */
int isValid(int t[HEIGHT][WIDTH], int rInd, int cInd)
{
	for (int i = -1; i <= 1; i++)
		for (int j = -1; j <= 1; j++)
			if (
				0 <= rInd + i && rInd + i < HEIGHT &&
				0 <= cInd + i && cInd + i < WIDTH &&
				t[rInd + i][cInd + j])
				return 0;
	return 1;
}

/* Return values:
 * 0 - False -> Not a valid table
 * 1 - True -> Valid table
 */
int validate(int n[4])
{
	int validNs[4] = {1, 2, 1, 1};
	for (int i = 0; i < 4; i++)
		if (validNs[i] != n[i])
			return 0;
	return 1;
}
