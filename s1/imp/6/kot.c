#include <stdio.h>

int sum(int *first, int length);
int sum2(int *first, int *last);
int sum3(int *first, int *last);
double average(int *first, int *last);
double average2(int *first, int *last);
int *f();
int *minp(int *f, int *s);

int main()
{
    // 1. feladat
    int i = 1, j = 2;
    printf("i: %d, j: %d \n", i, j);

    int *p1, *p2;
    p1 = &i, p2 = &j;
    *p1 = 3;
    printf("i: %d, j: %d \n", i, j);

    // 2. feladat
    int **pp;
    pp = &p1;
    **pp = 4;
    printf("i: %d, j: %d \n", i, j);

    *pp = p2;
    **pp = 5;
    printf("i: %d, j: %d \n", i, j);

    pp = &p2;
    p2 = &i;
    **pp = 6;
    printf("i: %d, j: %d \n", i, j);

    // 3. feladat
    void *v;
    v = &v;

    // 4. feladat
    int t[] = {2, 4, 1, 3, 5};
    int length = sizeof(t) / sizeof(t[0]);
    printf("sum: %d \n", sum(t, length));

    // 5. feladat
    printf("sum2: %d \n", sum2(t, t + length));
    printf("sum3: %d \n", sum3(t, t + length));

    // 6. feladat
    printf("average: %.2f \n", average(t, t + length));
    printf("average2: %.2f \n", average2(t, t + length));

    // 7. feladat
    int *p = f();
    printf("p: %d \n", *p);

    // 8. feladat
    int *pr = NULL;
    if (pr)
        printf("%d\n", *p);

    // 10. feladat
    int t2[] = {1, 2, 3, 4, 5, 6};
    printf("minimal index in t2 value: %d\n", *minp(t2 + 2, t2 + 4));
    printf("minimal index in t2: %ld\n", minp(t2 + 2, t2 + 4) - t2);
    printf("minmal pointer: %p\n", (void *)minp(t2 + 2, t2 + 4));
    printf("first pointer: %p\n", (void *)t2);

    return 0;
}

int sum(int *f, int length)
{
    int s = 0;
    for (int i = 0; i < length; i++)
    {
        s += *(f + i);
        // s += f[i];
    }
    return s;
}

int sum2(int *first, int *last)
{
    int s = 0;
    for (int i = 0; i < last - first; i++)
        s += *(first + i);
    return s;
}

int sum3(int *first, int *last)
{
    int s = 0;
    while (first != last)
    {
        s += *first;
        first++;
    }
    return s;
}

double average(int *first, int *last)
{
    double s = 0;
    int length = last - first;
    for (int i = 0; i < length; i++)
        s += *(first + i);
    return s / length;
}

double average2(int *first, int *last)
{
    int sum = sum2(first, last);
    int length = last - first;
    return (double)sum / length;
}

int *f()
{
    int a = 123;
    int *b = &a;
    return b;
}

int *minp(int *f, int *s)
{
    if (f < s)
        return f;
    return s;
}
