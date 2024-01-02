#include "help.h"

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define BUFFERSIZE 20

int getNumber(void)
{
	char buffer[BUFFERSIZE];
	fgets(buffer, BUFFERSIZE, stdin);

	int result = 0;
	int i = 0;
	while (buffer[i] != '\n' && buffer[i] != '\0')
	{
		if (buffer[i] < '0' || buffer[i] > '9')
			return -1;
		result = result * 10 + (buffer[i] - '0');
		i++;
	}

	return result;
}

void waitForEnter(void)
{
	printf("\033[7m");
	printf("\nPress [ENTER]\n");
	printf("\033[0m");

	getchar();
}
