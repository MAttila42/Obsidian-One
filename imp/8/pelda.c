#include <ctype.h>
#include <stdio.h>

int main()
{
    char ch;
    ch = getchar();

    switch (ch)
    {
    case 'A':
    case 'B':
    case 'C':
    case 'D':
    case 'E':
    case 'F':
    case 'a':
    case 'b':
    case 'c':
    case 'd':
    case 'e':
    case 'f':
    case '0':
    case '1':
    case '2':
    case '3':
    case '4':
    case '5':
    case '6':
    case '7':
    case '8':
    case '9':
        printf("Hexadecimal\n");
        break;
    default:
        printf("Not hexadecimal\n");
    }

    if (isxdigit(ch))
        printf("Hexadecimal\n");
    else
        printf("Not hexadecimal\n");
}
