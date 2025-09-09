#include <stdio.h>
#include <stdlib.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/time.h>
#include <sys/types.h>
#include <time.h>
#include <errno.h>
#include <unistd.h>

int main(int argc, char **argv)
{
  int f = open(argv[1], O_WRONLY | O_CREAT | O_TRUNC, S_IRUSR | S_IWUSR);
  if (f < 0)
  {
    perror("Error at opening the file\n");
    exit(1);
  }

  srand(time(NULL));
  for (int i = 0; i < 10; i++)
  {
    int r = rand() % 100;
    printf("%i. Random number: %i\n", i + 1, r);
    if (write(f, &r, sizeof(r)) != sizeof(r))
    {
      perror("There is a mistake in writing\n");
      exit(1);
    }
  }

  close(f);

  printf("\n");
  int g = open(argv[1], O_RDONLY);
  int num;
  while (read(g, &num, sizeof(num)))
  {
    printf("Reading: %i\n", num);
  }
  close(g);

  return 0;
}