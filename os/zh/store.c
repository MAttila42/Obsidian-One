#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <errno.h>
#include <string.h>
#include <signal.h>
#include <fcntl.h>
#include <time.h>
#include <mqueue.h>
#include <sys/msg.h>
#include <sys/sem.h>
#include <sys/shm.h>
#include <sys/stat.h>
#include <sys/time.h>
#include <sys/types.h>
#include <sys/wait.h>

struct message
{
  long mtype;
  char mtext[1024];
};

void p_handler(int signumber)
{
  printf("Parent: ");
  printf("Signal from customer arrived\n");
}

int main(int argc, char *argv[])
{
  if (argc != 3)
  {
    printf("Usage: %s <item_name> <item_price>\n", argv[0]);
    exit(1);
  }

  char buffer[1024];
  int pipefd[2];
  pid_t pid;
  if (pipe(pipefd) == -1)
  {
    perror("\n!!! Pipe opening was not successful\n");
    exit(1);
  }

  int status;
  pid_t c1 = fork();
  if (c1 < 0)
  {
    perror("\n!!! The fork calling was not succesful\n");
    exit(1);
  }

  key_t key = ftok(argv[0], 1);
  int message_queue = msgget(key, 0600 | IPC_CREAT);
  if (message_queue < 0)
  {
    perror("\n!!! Message queue opening was not successful\n");
    exit(1);
  }

  if (c1 > 0) // store (parent)
  {
    signal(SIGTERM, p_handler);
    close(pipefd[1]);

    printf("Parent: Waiting for customers...\n");
    pause();

    int l;
    read(pipefd[0], &l, sizeof(int));
    int c = read(pipefd[0], buffer, l);
    printf("Parent: Read message: \"%s\"\n", buffer);

    printf("Parent: Sends answer to customer\n");
    struct message msg;
    msg.mtype = 5;
    snprintf(msg.mtext, sizeof(msg.mtext), "A(z) %s akciós ára: %s Ft", argv[1], argv[2]);
    int msg_status = msgsnd(message_queue, &msg, sizeof(struct message) - sizeof(long), 0);
    if (msg_status < 0)
    {
      perror("\n!!! msgsnd");
      exit(1);
    }
    wait(NULL);

    status = msgctl(message_queue, IPC_RMID, NULL);
    close(pipefd[0]);
    fflush(NULL);
    waitpid(c1, &status, 0);
    printf("Parent: Terminated\n");
  }
  else // customer (child)
  {
    close(pipefd[0]);

    sleep(1);
    printf("Child: Sends signal to store\n");
    kill(getppid(), SIGTERM);

    printf("Child: Sends message to store\n");
    int l = strlen("Melyik fűrész akciós, így ár/érték arányban mi a legjobb választás?");
    write(pipefd[1], &l, sizeof(int));
    write(pipefd[1], "Melyik fűrész akciós, így ár/érték arányban mi a legjobb választás?", l);

    struct message msg;
    int msg_status = msgrcv(message_queue, &msg, 1024, 5, 0);
    if (msg_status < 0)
    {
      perror("\n!!! msgrcv");
      exit(1);
    }
    printf("Child: Received message: \"%s\"\n", msg.mtext);

    sleep(1); // Csak hogy látszódjon, hogy a szülő megvárja a gyerek terminálását
    close(pipefd[1]);
    printf("Child: Terminated\n");
  }

  return 0;
}
