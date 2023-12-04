#include "functions.h"

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

void endStringAtNewLine(char *s)
{
	while (*s != '\0')
	{
		if (*s == '\n')
		{
			*s = '\0';
			return;
		}
		s++;
	}
}

void reverse(char *s)
{
	int len = strlen(s);
	for (int i = 0; i < len / 2; i++)
	{
		char temp = s[i];
		s[i] = s[len - i - 1];
		s[len - i - 1] = temp;
	}
}

char *reversed(const char *s)
{
	int len = strlen(s);
	char *mem = (char *)malloc((len + 1) * sizeof(char));

	if (!mem)
	{
		fprintf(stderr, "Not enough memory\n");
		exit(1);
	}

	for (int i = 0; i < len; i++)
		mem[i] = s[len - i - 1];

	return mem;
}

void increase(int *pn, char ***pt)
{
	*pn *= 2;
	*pt = (char **)realloc(*pt, (*pn) * sizeof(char *));
	if (!*pt)
		exit(1);
}
