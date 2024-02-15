#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>

#include "funcs.h"

Box *top;

int peekIn(Box *b);

void initialize(void)
{
	top = NULL;
}

bool isEmpty(void)
{
	return top == NULL;
}

int peek(void)
{
	if (isEmpty())
		return -1;

	return top->weight;
}

void push(int w)
{
	Box *box = malloc(sizeof(Box));
	box->weight = w;
	box->next = top;
	top = box;
}

void pop(void)
{
	if (top == NULL)
		return;

	Box *temp = top->next;
	free(top);
	top = temp;
}

void copy_top(void)
{
	push(top->weight);
}
