#include "tasks.h"

#include <ctype.h>
#include <stdio.h>
#include <string.h>

#define BUFFERSIZE 100

void feladat1(void)
{
	char buffer[BUFFERSIZE];
	fgets(buffer, BUFFERSIZE, stdin);
	wc(buffer);
}

void wc(const char s[])
{
	int chars = 0;
	int words = 0;

	while (*s != '\0')
	{
		if (isalpha(*s))
		{
			chars++;
			if (!isalpha(*(s + 1)))
				words++;
		}

		s++;
	}

	printf("chars: %d\n", chars);
	printf("words: %d\n", words);
}

void feladat2(void)
{
	char buffer1[BUFFERSIZE];
	char buffer2[BUFFERSIZE];

	fgets(buffer1, BUFFERSIZE, stdin);
	fgets(buffer2, BUFFERSIZE, stdin);

	printf("compare: %d\n", compare(buffer1, buffer2));
	printf("strcmp: %d\n", strcmp(buffer1, buffer2));
}

int compare(const char *s1, const char *s2)
{
	while (*s1 == *s2 && *s1 != '\0' && *s2 != '\0')
	{
		s1++;
		s2++;
	}
	return *s1 - *s2;
}

void feladat3(void)
{
	char buffer1[BUFFERSIZE];
	char buffer2[BUFFERSIZE];
	char buffer3[BUFFERSIZE];

	fgets(buffer1, BUFFERSIZE, stdin);
	copy(buffer1, buffer2);
	printf("buffer2: %s", buffer2);
	strcpy(buffer3, buffer1);
	printf("buffer3: %s", buffer3);
}

void copy(const char *from, char *to)
{
	for (int i = 0; from[i] != '\0'; i++)
		to[i] = from[i];
}

void feladat4(void)
{
	char t1[] = "alma";
	char *t2 = "alma";
	const char *t3 = "alma";

	t1[0] = 'b';
	t2[0] = 'l';

	printf("t1: %s\n", t1);
	printf("t2 ?= t3: %d\n", t2 == t3);
}

void feladat5(void)
{
	const char *input_name = "szoveg.txt";
	char buffer[BUFFERSIZE];
	FILE *input = fopen(input_name, "r");

	if (input)
	{
		while (fgets(buffer, BUFFERSIZE, input))
		{
			to_upper(buffer);
			printf("%s", buffer);
		}
		fclose(input);
	}
	else
		fprintf(stderr, "Unable to open file.");
}

void to_upper(char *s)
{
	while (*s != '\0')
	{
		if ('a' <= *s && *s <= 'z')
			*s += 'A' - 'a';
		s++;
	}
}
