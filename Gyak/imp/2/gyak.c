#include<stdbool.h>
#include<stdio.h>
#include<string.h>

int main()
{
    // 1. feladat
    for (int f = -20; f <= 200; f += 10) {
        double c = (f - 32) / 1.8;
        printf("Fahr: %3d Cels: %6.2f\n", f, c);
    }

    // 2. feladat
    printf("Hello\nworld\n");

    // 3. feladat ???
    char strSzam[20];
    printf("Megfordítani: ");
    scanf("%s", strSzam);
    for (int i = strlen(strSzam) - 1; i >= 0; i--) {
        printf("%c", strSzam[i]);
    }
    printf("\n");

    // 4. feladat
    int x;
    printf("Osztóinak keresése: ");
    scanf("%d", &x);
    for (int i = 1; i <= x / 2; i++)
        if (x % i == 0)
            printf("%d, ", i);
    printf("%d\n", x);

    // 5. feladat
    int a, b;
    int maradek;
    printf("LNKO: ");
    scanf("%d %d", &a, &b);    
    maradek = a % b;
    while (maradek > 0) {
        a = b;
        b = maradek;
        maradek = a % b;
    }
    printf("%d\n", b);
    
    // 6. feladat
    for (int i = 0; i <= 10; i++) {
        printf("%4d", i);
        for (int j = 1; j <= 10; j++) {
            if (i == 0) {
                printf("%4d", j);
            } else {
                printf("%4d", i * j);
            }
        }
        printf("\n");
    }

    // 7. feladat
    for (float i = 0; i <= 1; i += 0.1)
        printf("%.1f, ", i);
    printf("1.0\n");

    // 8. feladat
    for (int i = 0; i < 8; i++) {
        for (int j = 0; j < 8; j++) {
            if (i % 2 == j % 2)
                printf("  ");
            else
                printf("[]");
        }
        printf("\n");
    }

    // 9. feladat
    printf("int: %ld\n", sizeof(int));
    printf("long int: %ld\n", sizeof(long int));
    printf("unsigned int: %ld\n", sizeof(unsigned int));
    printf("unsigned long int: %ld\n", sizeof(unsigned long int));
    printf("char: %ld\n", sizeof(char));
    printf("bool: %ld\n", sizeof(bool));
    printf("float: %ld\n", sizeof(float));
    printf("double: %ld\n", sizeof(double));
    printf("long double: %ld\n", sizeof(long double));

    // 10. feladat ???

    return 0;
}
