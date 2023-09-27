#include<stdbool.h>
#include<stdbool.h>
#include<stdio.h>

// 2. feladat
bool prim(int number)
{
    for (int i = 2; i * i <= number; i = i + 1)
        if (number % i == 0)
            return false;
    return true;
}

int main()
{
    // 1. feladat
    int a, b;
    int aOsztokSzum, bOsztokSzum;
    bool baratsagosak;
    
    printf("Barátságos számok: ");
    scanf("%d %d", &a, &b);

    for (int i = 1; i < a; i++)
        if (a % i == 0)
            aOsztokSzum += i;

    for (int i = 1; i < b; i++)
        if (b % i == 0)
            bOsztokSzum += i;

    baratsagosak = aOsztokSzum == b || bOsztokSzum == a;

    printf("%sBarátságosak\n", baratsagosak ? "" : "Nem ");

    // 2. feladat
    int szam;
    printf("Prím: ");
    scanf("%d", &szam);
    printf("%sPrím\n", prim(szam) ? "" : "Nem ");
    for (int i = 2; i <= 1000; i++)
        if (prim(i))
            printf("%d, ", i);
    printf("\n");

    return 0;
}
