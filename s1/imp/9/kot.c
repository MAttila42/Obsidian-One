#include <stdbool.h>
#include <stdio.h>

#include "my_utils.h"

int array[10];

int main()
{
	staticFunction();
	staticFunction();
	staticFunction();
	staticFunction();
	printf("\n");

	array[0] = sum(1, 2);
	swap(&array[0], &array[1]);

	printArray(array, 10);

	int a = 3;
	int b = 2;

	int *c = bigger(&a, &b);

	printf("%d\n", *c);

	// void swap2(int *a, int *b)
	// {
	// 	int tmp = *a;
	// 	*a = *b;
	// 	*b = tmp;
	// }

	return 0;
}
