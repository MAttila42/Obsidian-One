#include<math.h>
#include<stdbool.h>
#include<stdio.h>

int main() {
    // 1. feladat
    int a;
    char b;

    printf("Alapérték: %d\n", a);

    // 2. feladat
    printf("Adj meg egy számot: ");
    scanf("%d", &a);
    printf("A szám: %s\n", a % 2 == 0 ? "Páros" : "Páratlan");

    // 3. feladat
    printf("A szám: ");
    if (a < 0)
        printf("Negatív\n");
    else if (a == 0)
        printf("Nulla\n");
    else
        printf("Pozitív\n");

    // 4. feladat + 5. feladat
    a = 1.2;
    printf("Float->Int: %d\n", a); // lekerekít
    a = 'a';
    printf("Char->Int: %d\n", a); // ascii értéke
    a = true;
    printf("Bool->Int: %d\n", a); // false -> 0; true -> 1
    a = "string";
    printf("String->Int: %d\n", a); // memória cím
    b = 109;
    printf("b(109): %c\n", b);
    b = 2090;
    printf("b(2090): %c\n", b);

    // 6. feladat
    int intSize, intMax;
    
    intSize = sizeof(int);
    printf("intSize: %d\n", intSize);
    intMax = pow(2, intSize * 8) / 2 - 1;
    printf("intMax: %d\n", intMax);
    intMax++;
    printf("intMax+1: %d\n", intMax);

    // 7. feladat
    float x, y;
    float average;

    printf("Kérek két számot: ");
    scanf("%f %f", &x, &y);
    average = (x + y) / 2;
    printf("Átlaguk: %.2f\n", average);

    return 0;
}
