#include "funcs.h"

#include <stdio.h>
#include <stdlib.h>

int maxAverage(Student students[], int size)
{
	int maxIndex = 0;
	for (int i = 1; i < size; i++)
		if (students[i].average > students[maxIndex].average)
			maxIndex = i;
	return students[maxIndex].id;
}

Student *maxAverageByPtrs(Student *studentPtrs[], int size)
{
	int maxIndex = 0;
	for (int i = 1; i < size; i++)
		if (studentPtrs[i]->average > studentPtrs[maxIndex]->average)
			maxIndex = i;
	return studentPtrs[maxIndex];
}

Student *getRandomStudent(Type type)
{
	static int counter = 0;

	Student *student = malloc(sizeof(Student));
	if (!student)
	{
		fprintf(stderr, "Not enough memory");
		exit(-1);
	}

	student->id = counter++;
	student->age = 19 + rand() % 10;
	student->average = 1.0 + rand() % 41 / 10.0;
	student->type = type;

	switch (type)
	{
	case BSc:
		student->data.n = rand() % 12;
		break;
	case MSc:
		student->data.credI = 1.0 + rand() % 41 / 10.0;
		break;
	case PhD:
		student->data.phdData.impF = rand() % 50 / 10.0;
		student->data.phdData.erdN = 2 + rand() % 5;
		break;
	}

	return student;
}
