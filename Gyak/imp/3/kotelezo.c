#include<math.h>
#include<stdio.h>

int main()
{
    // 1. feladat
    printf("int: %ld\n", sizeof(int));
    printf("long int: %ld\n", sizeof(long int));
    printf("unsigned int: %ld\n", sizeof(unsigned int));
    printf("unsigned long int: %ld\n", sizeof(unsigned long int));
    printf("char: %ld\n", sizeof(char));
    printf("bool: %ld\n", sizeof(_Bool));
    printf("float: %ld\n", sizeof(float));
    printf("double: %ld\n", sizeof(double));
    printf("long double: %ld\n", sizeof(long double));

    // 2. feladat
    int a, b, c;
    a = b = c = 1;
    printf("a = %d\nb = %d\nc = %d\n", a, b, c);
    
    b = 2;
    c = 3;
    printf("%s\n", a < b < c ? "True" : "False"); // --> (a < b) < c
    printf("%s\n", a == b == c ? "True" : "False"); // --> (a == b) == c

    // 3. feladat
    unsigned int uIntSize, uIntMax;
    uIntSize = sizeof(unsigned int);
    printf("uIntSize: %u\n", uIntSize);
    uIntMax = pow(2, uIntSize * 8) - 1;
    printf("uIntMax: %u\n", uIntMax);
    uIntMax++;
    printf("uIntMax+1: %u\n", uIntMax);
    
    // 4. feladat
    int x;
    _Bool szokoev;
    printf("Szökőév: ");
    scanf("%d", &x);
    szokoev = x % 4 == 0 && x % 100 != 0 || x % 400 == 0;
    printf("%sSzököév\n", szokoev ? "" : "Nem ");
}