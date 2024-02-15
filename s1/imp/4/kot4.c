#include<stdio.h>

int main()
{
    int r;

    scanf("%d", &r);

    printf("Enter radius: ");
    printf("d = %d\n", 2 * r);
    printf("K = %f\n", 2 * r * 3.14);
    printf("T = %f\n", r * r * 3.14);
    
    return 0;
}