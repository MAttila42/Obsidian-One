#include <stdio.h>

#define INPUT_LENGTH 30

void swap(char *a, char *b);

int main()
{
    char ch;
    char input[INPUT_LENGTH];
    int counter = 0;

    while ((ch = getchar()) != EOF && counter < INPUT_LENGTH - 1)
    {
        if ('0' <= ch && ch <= '9')
        {
            input[counter++] = ch;
        }
        else
        {
            fprintf(stderr, "Not a valid dec digit");
        }
    }
    input[counter] = '\0';

    // swap (input, input + counter - 1);
    swap(&input[0], &input[counter - 1]);

    printf("\n%s\n", input);

    return 0;
}

void swap(char *a, char *b)
{
    char temp = *a;
    *a = *b;
    *b = temp;
}
