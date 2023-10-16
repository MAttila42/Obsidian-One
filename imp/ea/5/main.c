#include<stdio.h>

int main()
{
	// Üres utasítás
	int x = 11;
	if (x < 10) {
		;
	} else {
		printf("else branch\n");
	}

	// Az `else` kulcsszó a szintaktikailag legközelebbi if-hez fog tartozni
	int y = 5;
	if (x < 10)
		if (y > 5)
			printf("x < 10 and y > 5\n");
	else // az `y > 5` if-hez fog tartozni!
		printf("!x < 10! and y <= 5\n");

	// C-ben nincs elseif
	if (x < 10 && y > 5) {
		printf("x < 10 and y > 5\n");
	} else if (x < 10 && y <= 5) {
		printf("x < 10 and y <= 5");
	}

	int dayofweek;
	switch (dayofweek) {
		case 1:
			printf("Monday");
			break;
		case 2: printf("Tuesday"); break;
		case 6: /* fallthrough */
		case 7: printf("Weekend"); break;
		default:
			printf("undefined");
			break;
	}
	printf("\n");

	return 0;
}

