#include "my_utils.h"

#include <stdio.h>

void printArray(int arr[], int len)
{
	for (int i = 0; i < len; i++)
	{
		printf("%d ", arr[i]);
	}
	printf("\n");
}

int sum(int a, int b)
{
	return a + b;
}

void staticFunction(void)
{
	static int a = 0;
	a++;
	printf("%d ", a);
}

void swap(int *a, int *b)
{
	int tmp = *a;
	*a = *b;
	*b = tmp;
}

int *bigger(int *a, int *b)
{
	if (*a > *b)
		return a;
	return b;
}
 