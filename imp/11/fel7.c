#include "functions.h"

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define BUFFERSIZE 20

int main()
{
	char buffer[BUFFERSIZE];
	int n = 1;

	int counter = 0;
	char **t = (char **)malloc(n * sizeof(char *));

	while (fgets(buffer, BUFFERSIZE, stdin))
	{
		endStringAtNewLine(buffer);

		if (counter == n)
		{
			n *= 2;
			t = (char **)realloc(t, n * sizeof(char *));

			if (!t)
			{
				fprintf(stderr, "Not enough memory\n");
				return 1;
			}
		}

		int len = strlen(buffer);
		t[counter] = (char *)malloc((len + 1) * sizeof(char));

		if (!t[counter])
		{
			fprintf(stderr, "Not enough memory\n");
			return 1;
		}

		strcpy(t[counter], buffer);
		counter++;
	}

	for (int i = counter - 1; i >= 0; i--)
		printf("%s\n", t[i]);

	for (int i = 0; i < n; i++)
		free(t[i]);

	return 0;
}
