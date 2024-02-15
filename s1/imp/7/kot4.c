#include <stdio.h>

void printpowers(int a, int n);

int main()
{
    int a, n;

    scanf("%d", &a);
    scanf("%d", &n);

    printpowers(a, n);

    return 0;
}

void printpowers(int a, int n)
{
    unsigned long long int q = 1;
    for (int i = 0; i <= n; i++)
    {
        printf("%d ^ %d = %lld\n", a, i, q);
        q *= a;
    }
}
