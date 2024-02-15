#include <stdbool.h>
#include <stdio.h>

#include "funcs.h"

int main()
{
	initialize();

	printf("%d\n", peek());
	push(1);
	printf("%d\n", peek());
	push(2);
	printf("%d\n", peek());
	push(3);
	printf("%d\n", peek());
	push(4);
	printf("%d\n", peek());
	push(5);
	printf("%d\n", peek());
	pop();
	printf("%d\n", peek());
	copy_top();
	printf("%d\n", peek());
	copy_top();
	printf("%d\n", peek());
	copy_top();
	printf("%d\n", peek());
	printf("\n");
	pop();
	printf("%d\n", peek());
	pop();
	printf("%d\n", peek());
	// pop();
	// printf("%d\n", peek());
	// pop();
	// printf("%d\n", peek());
	// pop();
	// printf("%d\n", peek());
	// pop();
	// printf("%d\n", peek());
	// pop();
	// printf("%d\n", peek());
	// pop();
	// printf("%d\n", peek());

	while (!isEmpty())
		pop();

	return 0;
}
