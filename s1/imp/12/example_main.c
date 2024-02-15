#include <stdio.h>

typedef struct Point
{
	double w;
	int x;
	int y;
	struct ColorRGB
	{
		char red;
		char green;
		char blue;
	} c;
} Point;

enum Colors
{
	RED,
	GREEN,
	BLUE,
	YELLOW,
	BLACK,
	GRAY
};

enum Numbers
{
	ZERO = 0,
	NULLA = 0,
	EGY = 1,
	ONE = 1
};

union Data
{
	float f;
	double d;
	int i;
	char c;
};

int main()
{
	Point p;
	p.x = 12;

	Point p3 = {0.12, 14, -18};

	printf("sizeof(Point): %ld\n", sizeof(Point));

	struct Pair
	{
		int fst;
		int snd;
	} pair = {12, 23};
	typedef struct Pair Pair;

	Pair pair2;

	union Data d;

	d.f = 12.3;
	d.d = 23.2;

	union Data d2 = {.f = 1.7};

	return 0;
}
