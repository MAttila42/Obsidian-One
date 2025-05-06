#include <stdlib.h>
#include <stdio.h>
#include <signal.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <unistd.h>

// SIGUSR1

void handler(int signumber)
{
  printf("Signal with number %i has arrived\n", signumber);
}

int main()
{
  signal(SIGTERM, handler);

  pid_t child1 = fork();
  if (child1 > 0) // parent
  {
    pid_t child2 = fork();
    if (child2 > 0) // parent
    {
      pause();
      pause();
      printf("Parent: Signals arrived\n");
      sleep(1);
      printf("Parent process ended\n");
    }
    else // child2
    {
      printf("Child2: Waits 2 seconds, then send a SIGTERM %i signal\n", SIGTERM);
      sleep(2);
      kill(getppid(), SIGTERM);
      printf("Child2 process ended\n");
    }
  }
  else // child1
  {
    printf("Child1: Waits 1 seconds, then send a SIGTERM %i signal\n", SIGTERM);
    sleep(1);
    kill(getppid(), SIGTERM);
    printf("Child1 process ended\n");
  }

  return 0;
}
