#ifndef FUNCS_H
#define FUCNS_H

typedef enum Type
{
	BSc,
	MSc,
	PhD
} Type;

typedef struct Student
{
	int id;
	int age;
	double average;
	Type type;
	union Data {
		int n;
		double credI;
		struct PhdData {
			double impF;
			int erdN;
		} phdData;
	} data;
} Student;

int maxAverage(Student students[], int size);
Student *maxAverageByPtrs(Student *studentPtrs[], int size);
Student *getRandomStudent(Type type);

#endif
