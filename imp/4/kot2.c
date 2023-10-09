#include<stdio.h>

#define DIF ('A' - 'a')

int main()
{
    char a;

    printf("Enter characters: ");
    
    while ((a = getchar()) != EOF)
    {
        _Bool islowercase = a >= 'a' && a <= 'z';
        _Bool isuppercase = a >= 'A' && a <= 'Z';
        _Bool isnewline = a == '\n';
        
        if (!(islowercase || isuppercase) && !isnewline)
            printf("Only use letters!\n");

        if (islowercase)
            printf("%c", a + DIF);
        else if (isuppercase)
            printf("%c", a - DIF);
    }

    printf("\n");

    return 0;
}
