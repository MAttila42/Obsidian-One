#include<stdio.h>

int main()
{
    double a1, a2, b1, b2, c1, c2, d1, d2;

    scanf("%lf %lf %lf %lf", &a1, &a2, &b1, &b2);
    scanf("%lf %lf %lf %lf", &c1, &c2, &d1, &d2);

    double scalar = (a1 - b1) * (c1 - d1) + (a2 - b2) * (c2 - d2);

    if (scalar <= 0.000001 && scalar >= -0.000001)
        printf("Perpendicular\n");
    else
        printf("Not perpendicular\n");
    
    return 0;
}