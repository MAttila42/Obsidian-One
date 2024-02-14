#ifndef MATRIX_H
#define MATRIX_H

#include <stdbool.h>
#include <stdio.h>

void showGuide(void);
void generateMatrix(int **m, int *s, char *d, bool *cw);
void saveMatrix(int *matrix, int size, char direction, bool clockwise);
void loadMatrix(int **m, int *s, char *d, bool *cw);
void printMatrix(int *matrix, int size, FILE *const stream);

#endif
