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
			showGuide();
			break;
		case 1:
			generateMatrix(&matrix, &size, &direction, &clockwise);
			break;
		case 2:
			saveMatrix(matrix, size, direction, clockwise);
			break;
		case 3:
			loadMatrix(&matrix, &size, &direction, &clockwise);
			break;
		case 4:
			printf("Print actual matrix\n\n");
			printMatrix(matrix, size, stdout);
			break;
		}

		waitForEnter();
	}

	free(matrix);

	return 0;
}
