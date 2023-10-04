#include<stdio.h>

int main()
{
    int date;
    int year, month, day;

    scanf("%d", &date); // 2023 10 04

    year = date / 10000;
    month = (date % 10000) / 100;
    day = date % 100;

    printf("%d. %d. %d.\n", year, month, day);
    
    return 0;
}