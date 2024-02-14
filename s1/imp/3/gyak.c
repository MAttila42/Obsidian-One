#include<math.h>
#include<stdio.h>
#include<stdlib.h>
#include<time.h>

int getDiff(int other);
int getTarget(int difficulty);
_Bool guess(int target);
void eval(int mistakes);

int main()
{
    int difficulty, target, mistakes;
    
    printf("Válassz nehézségi szintet:\n");
    printf("[1] Könnyű:  1 - 10\n");
    printf("[2] Közepes: 1 - 100\n");
    printf("[3] Nehéz:   1 - 1000\n");
    printf("[4] Egyéni:  1 - ?\n");

    difficulty = getDiff(4);
    target = getTarget(difficulty);
    mistakes = 1;

    _Bool correct;
    do {
        correct = guess(target);
        printf("Tipp: ");
        if (!correct) {
            printf("A szám túl %s!\n", correct ? "nagy" : "kicsi");
            ++mistakes;
        }
    } while (!correct);
    printf("Helyes! %d próbálkozásból találtad ki.\n", mistakes);

    eval(mistakes);
    
    return 0;
}

int getDiff(int other)
{
    int d, difficulty;

    d = getchar() - '0';
    if (d != other) {
        difficulty = pow(10, d);
    } else {
        printf("Nehézség: 1 - ");
        scanf("%d", &difficulty);
    }

    return difficulty;
}

int getTarget(int difficulty)
{
    int target;
    srand(time(NULL));
    target = rand() % difficulty + 1;
    return target;
}

_Bool guess(int target)
{
    _Bool correct;
    scanf("%d", &guess);
    correct = guess == target;
    return correct;
}

void eval(int mistakes)
{
    switch (mistakes) {
        case 1:
            printf("Isteni!\n");
            break;
        case 2:
            printf("Elképesztő!\n");
            break;
        case 3:
            printf("Pro!\n");
            break;
        case 4:
            printf("Nagyon jó!\n");
            break;
        case 5:
            printf("Jó!\n");
            break;
        case 6:
            printf("Meh..\n");
            break;
        case 7:
            printf("Szar.\n");
            break;
        case 8:
            printf("Skill issue\n");
            break;

        default:
            printf("Ezzel inkább ne dicsekedj...\n");
            break;
    }
}