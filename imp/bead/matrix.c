#include "help.h"
#include "matrix.h"

#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define BUFFERSIZE 20

void showGuide(void)
{
	printf("User Guide\n\n");

	printf("This program generates a spiral matrix.\n");
	printf("You can generate a matrix, save it to a file, load a matrix from a file, and print the matrix.\n\n");
	printf("There are 5 options available:\n\n");
	printf("User Guide:\n");
	printf("    Prints this guide.\n\n");
	printf("Generate a matrix:\n");
	printf("    Generates a matrix with the given size, direction and rotation.\n");
	printf("    Each parameter's asked seperately.\n");
	printf("    The size must be between 1 and 20.\n");
	printf("    The direction must be one of the following: u, r, d, l. They stand for: Up, Right, Down and Left.\n");
	printf("    The rotation is a question wheter the matrix should be clockwise or counter-clockwise. The default option is clockwise\n\n");
	printf("Save the matrix:\n");
	printf("    Saves the matrix to a file. The filename is generated from the size, direction and rotation.\n");
	printf("    The filename format is: spiral<Size><Direction><Rotation>.txt\n\n");
	printf("Load a matrix:\n");
	printf("    Loads a matrix from a file.\n");
	printf("    The filename must be entered.\n");
	printf("    It must be in the same format as the save option.\n\n");
	printf("Print the matrix:\n");
	printf("    Prints the matrix to the console.\n\n");
	printf("Exit:\n");
	printf("    Exits the program.\n");
}

void generateMatrix(int **m, int *s, char *d, bool *cw)
{
	printf("Generate a matrix\n\n");

	printf("Enter the size of the matrix: ");
	int size = getNumber();

	if (size < 1 || size > 20)
	{
		printf("Invalid size!\n");
		return;
	}

	printf("Start direction [u/r/d/l]: ");
	char direction;
	char buffer[BUFFERSIZE];
	fgets(buffer, BUFFERSIZE, stdin);
	sscanf(buffer, "%c", &direction);

	if (direction != 'u' && direction != 'r' && direction != 'd' && direction != 'l')
	{
		printf("Invalid direction!\n");
		return;
	}

	printf("Clockwise? [Y/n]: ");
	char clockwise;
	fgets(buffer, BUFFERSIZE, stdin);
	sscanf(buffer, "%c", &clockwise);

	if (clockwise == 'n' || clockwise == 'N')
		clockwise = false;
	else
		clockwise = true;

	int *matrix = (int *)malloc(size * size * sizeof(int));
	if (!matrix)
	{
		fprintf(stderr, "Not enough memory\n");
		return;
	}

	for (int i = 0; i < size * size; i++)
		matrix[i] = 0;

	// access [x][y] element:
	// matrix[x * size + y]

	printf("\nTemp matrix generated\n");

	*m = matrix;
	*s = size;
	*d = direction;
	*cw = clockwise;
}

void saveMatrix(int *matrix, int size, char direction, bool clockwise)
{
	printf("Save a matrix\n\n");

	if (!matrix)
	{
		printf("No matrix loaded/generated!\n");
		return;
	}

	char filename[17];
	sprintf(filename, "spiral%d%c%s.txt", size, direction, clockwise ? "cw" : "ccw");

	FILE *file = fopen(filename, "w");
	if (!file)
	{
		fprintf(stderr, "Cannot open file\n");
		return;
	}

	printMatrix(matrix, size, file);

	fclose(file);
}

void loadMatrix(int **m, int *s, char *d, bool *cw)
{
	printf("Load a matrix\n\n");

	char filename[BUFFERSIZE];
	printf("Enter the filename: ");
	fgets(filename, BUFFERSIZE, stdin);

	filename[strcspn(filename, "\n")] = 0;

	FILE *file = fopen(filename, "r");
	if (!file)
	{
		fprintf(stderr, "Cannot open file %s\n", filename);
		return;
	}

	int size;
	char direction;
	char clockwise[8];

	if (sscanf(filename, "spiral%d%c%s", &size, &direction, clockwise) != 3)
	{
		fprintf(stderr, "Invalid file format\n");
		return;
	}

	bool isClockwise = clockwise[1] == 'w';

	int *matrix = (int *)malloc(size * size * sizeof(int));
	if (!matrix)
	{
		fprintf(stderr, "Not enough memory\n");
		return;
	}

	for (int i = 0; i < size * size; i++)
	{
		if (fscanf(file, "%d", &matrix[i]) != 1)
		{
			fprintf(stderr, "Invalid file format\n");
			return;
		}
	}

	fclose(file);

	printf("\nMatrix loaded\n");

	*m = matrix;
	*s = size;
	*d = direction;
	*cw = isClockwise;
}

void printMatrix(int *matrix, int size, FILE *const stream)
{
	if (!matrix)
	{
		printf("No matrix loaded/generated!\n");
		return;
	}

	for (int i = 0; i < size * size; i++)
	{
		if (matrix[i] < 10)
			fprintf(stream, "  %d", matrix[i]);
		else if (matrix[i] < 100)
			fprintf(stream, " %d", matrix[i]);
		else
			fprintf(stream, "%d", matrix[i]);

		if ((i + 1) % size == 0)
			fprintf(stream, "\n");
		else
			fprintf(stream, " ");
	}
}
