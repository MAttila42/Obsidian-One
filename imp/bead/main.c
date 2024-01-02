#include "help.h"
#include "matrix.h"
#include "menu.h"

#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>

int main()
{
	int *matrix = NULL;
	int size = 0;
	char direction = '\0';
	bool clockwise = false;
	int selectedOption;

	while ((selectedOption = selectionMenu()) != 5)
	{
		system("clear");
		switch (selectedOption)
		{
		case 0:
			printf("User Guide\n\n");
			showGuide();
			break;
		case 1:
			printf("Generate a matrix\n\n");
			free(matrix);
			generateMatrix(&matrix, &size, &direction, &clockwise);
			break;
		case 2:
			printf("Save the matrix\n\n");
			saveMatrix(matrix, size, direction, clockwise);
			break;
		case 3:
			printf("Load a matrix\n\n");
			free(matrix);
			loadMatrix(&matrix, &size, &direction, &clockwise);
			break;
		case 4:
			printf("Print the matrix\n\n");
			printMatrix(matrix, size, stdout);
			break;
		}

		waitForEnter();
	}

	free(matrix);

	return 0;
}
