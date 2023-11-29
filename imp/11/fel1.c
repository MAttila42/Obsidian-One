#include "functions.h"

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define BUFFERSIZE 20

int main(int argc, char **argv)
{
	char buffer[BUFFERSIZE];
	int n;

	if (argc > 1)
	{
		n = atoi(argv[1]);
		if (n < 1)
			return 3;
	}
	else
	{
		printf(stderr, "Please give a number as parameter\n");
		return 2;
	}

	fgets(buffer, BUFFERSIZE, stdin);
	endStringAtNewLine(buffer);

	int length = strlen(buffer);
	char *copy = (char *)malloc((length + 1) * sizeof(char));

	if (copy == NULL)
	{
		fprintf(stderr, "Not enough memory\n");
		exit(1);
	}

	strcpy(copy, buffer);

	fprintf(stdout, "buffer: %s\n", buffer);
	fprintf(stdout, "copy: %s\n", copy);

	reverse(copy);
	printf("reversed: %s\n", copy);

	free(copy);

	char *reversedBuffer = reversed(buffer);
	printf("reversedBuffer: %s\n", reversedBuffer);

	free(reversedBuffer);

	char buff[BUFFERSIZE];
	int counter = 0;
	char **t = (char **)malloc(n * sizeof(char *));

	while (counter < n)
	{
		fgets(buff, BUFFERSIZE, stdin);
		endStringAtNewLine(buff);

		if (0 == strcmp(buff, "end"))
			n = counter;
		else
		{
			int len = strlen(buff);
			t[counter] = (char *)malloc((len + 1) * sizeof(int));

			if (!t[counter])
				return 1;

			strcpy(t[counter], buff);
			counter++;
		}
	}

	for (int i = n - 1; i >= 0; i++)
		printf("%s\n", t[i]);

	for (int i = 0; i < n; i++)
		free(t[i]);

	return 0;
}
