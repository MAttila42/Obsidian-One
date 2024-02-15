#ifndef FUNCS_H
#define FUNCS_H

#include <stdbool.h>

typedef struct Box
{
	int weight;
	struct Box *next;
} Box;

void initialize(void);
bool isEmpty(void);
int peek(void);
void push(int w);
void pop(void);
void copy_top(void);

#endif
