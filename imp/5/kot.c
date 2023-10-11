#include <stdio.h>

void printArray(int t[], int size);
void fill(int t[], int size);
int sum(int t[], int size);
int max(int t[], int size);
int secondMin(int t[], int size);
int weightedSum(int t[], int w[], int size);
double weightedAverage(double t[], double w[], int size);
char *firstInAlphabet(char str1[], char str2[], int size);
int strlength(char str[]);

int main()
{
    // 1. feladat
    int t[10] = {0};
    int w[10] = {1, 1, 2, 3, 5, 0, 4, 4, 4, 1};
    int size = sizeof(t) / sizeof(t[0]);

    double dt[10] = {0.0, 1.0, 2.0, 3.0, 4.0, 5.5, 6.0, 7.0, 8.0, 9.0};
    double dw[10] = {1.1, 1.4, 2.4, 3.4, 5.0, 0.5, 4.3, 4.2, 4.1, 1.1};

    char str1[] = "alma";
    char str2[] = "korte";
    char str3[] = "barack";
    char str4[] = "barack";

    printf("size:\t%d\n", size);

    printf("1fel:\t");
    printArray(t, size);
    fill(t, size);
    printf("\t");
    printArray(t, size);

    // 2. feladat
    int arraySum = sum(t, size);
    printf("2fel:\t%d\n", arraySum);

    // 3. feladat
    int arrayMax = max(t, size);
    printf("3fel:\t%d\n", arrayMax);

    // 4. feladat
    int arraySecondMin = secondMin(t, size);
    printf("4fel:\t%d\n", arraySecondMin);

    // 5. feladat
    int arrayWeightedSum = weightedSum(t, w, size);
    printf("5fel:\t%d\n", arrayWeightedSum);

    // 6. feladat
    double arrayWeightedAverage = weightedAverage(dt, dw, size);
    printf("6fel:\t%.2lf\n", arrayWeightedAverage);

    // 7. feladat
    printf("7fel:");
    char *ak = firstInAlphabet(str1, str2, size);
    printf("\t%s\n", ak);
    char *kb = firstInAlphabet(str2, str3, size);
    printf("\t%s\n", kb);
    char *bb = firstInAlphabet(str3, str4, size);
    printf("\t%s\n", bb);

    // 8. feladat
    char str[100];
    int len;
    printf("8fel:\t");
    scanf("%s", str); // fgets(str, 100, stdin);
    len = strlength(str);
    printf("\t%d\n", len);

    return 0;
}

void printArray(int t[], int size)
{
    for (int i = 0; i < size; i++)
        printf("%d ", t[i]);
    printf("\n");
}

void fill(int t[], int size) // t[] == *t
{
    for (int i = 0; i < size; i++)
    {
        t[i] = i;
        // t[i] == *(t + i)
        // i[t] == *(i + t)
    }
    // t[size - 1] = 0;
}

int sum(int t[], int size)
{
    int sum = 0;
    for (int i = 0; i < size; i++)
        sum += t[i];
    return sum;
}

int max(int t[], int size)
{
    int max = t[0];
    for (int i = 1; i < size; i++)
        if (t[i] > max)
            max = t[i];
    return max;
}

int secondMin(int t[], int size)
{
    int min = t[0];
    int secondMin = t[0] > t[1] ? t[0] : t[1];
    for (int i = 1; i < size; i++)
    {
        if (t[i] < min)
        {
            secondMin = min;
            min = t[i];
        }
        else if (t[i] < secondMin)
        {
            secondMin = t[i];
        }
    }
    return secondMin;
}

int weightedSum(int t[], int w[], int size)
{
    int sum = 0;
    for (int i = 0; i < size; i++)
        sum += t[i] * w[i];
    return sum;
}

double weightedAverage(double t[], double w[], int size)
{
    double sum = 0;
    for (int i = 0; i < size; i++)
        sum += t[i] * w[i];
    return sum / size;
}

char *firstInAlphabet(char str1[], char str2[], int size)
{
    for (int i = 0; i < size; i++)
    {
        char char1 = str1[i] >= 'A' ? str1[i] + 'A' - 'a' : str1[i];
        char char2 = str2[i] >= 'A' ? str2[i] + 'A' - 'a' : str2[i];

        if (char1 < char2)
            return str1;
        else if (char1 > char2)
            return str2;
    }
    return str1;
}

int strlength(char str[])
{
    int i = 0;
    while (str[i] != '\0')
        i++;
    return i;
}
