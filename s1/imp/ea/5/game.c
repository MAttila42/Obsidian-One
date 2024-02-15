#include<stdio.h>

void init();
char change(char c);

static char table[256];

int main()
{
	int c;
	init();
	while ((c = getchar()) != EOF)
		putchar(change(c));
	return 0;
}

void init()
{
	int i;
	for (i = 0; i < 256; ++i)
		table[i] = i;
	table['a'] = 'e';
}

char change(char c)
{
	return table[c];
}
