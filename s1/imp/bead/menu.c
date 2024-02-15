#include "help.h"
#include "menu.h"

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define BUFFERSIZE 20

int selectionMenu(void)
{
	int selectedOption = -1;

	while (selectedOption < 0 || selectedOption > 5)
	{
		system("clear");

		printf("Spiral Matrix Generator\n\n");

		printf("0 - User Guide\n");
		printf("1 - Generate a matrix\n");
		printf("2 - Save the matrix\n");
		printf("3 - Load a matrix\n");
		printf("4 - Print the matrix\n");
		printf("5 - Exit\n\n");

		printf("Select an option: ");

		selectedOption = getNumber();
	}

	return selectedOption;
}
