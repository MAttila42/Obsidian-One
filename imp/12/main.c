#include "funcs.h"

#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#define STUDENT_NUMBER 100

int main()
{
	srand(time(NULL));

	Student students[] = {
		{1, 20, 4.5, BSc, {.n = 6}},
		{2, 19, 3.7, MSc, {.credI = 5.7}},
		{3, 21, 5.0, BSc, {.n = 8}},
		{4, 22, 4.8, PhD, {.phdData = {3.4, 5}}},
	};

	int length = sizeof(students) / sizeof(students[0]);

	printf("id of maximal average student: %d\n", maxAverage(students, length));

	Student *studentPtrs[STUDENT_NUMBER];
	for (int i = 0; i < STUDENT_NUMBER; i++)
	{
		Type t = rand() % 3;
		studentPtrs[i] = getRandomStudent(t);

		printf("id: %d, avg: %f\n", studentPtrs[i]->id, studentPtrs[i]->average);
	}

	printf(
		"id of maximal average student: %d\n",
		maxAverageByPtrs(studentPtrs, STUDENT_NUMBER)->id);

	for (int i = 0; i < STUDENT_NUMBER; i++)
		free(studentPtrs[i]);

	return 0;
}
