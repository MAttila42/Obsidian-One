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

#define DATA_FILE "easter.data"

struct bunny_data
{
  char name[50];
  char poem[200];
  int eggs;
};

void handler(int signumber)
{
  printf("The bunnies arrived to the house!\n\n");
}

void save_data(struct bunny_data *bunnies, int count)
{
  int file = open(DATA_FILE, O_WRONLY | O_CREAT | O_TRUNC, S_IRUSR | S_IWUSR);
  if (file < 0)
  {
    perror("\n!!! Error opening file for saving");
    return;
  }

  write(file, &count, sizeof(count));
  write(file, bunnies, count * sizeof(struct bunny_data));
  close(file);
}

int load_data(struct bunny_data **bunnies)
{
  // Első feladatrész

  int file = open(DATA_FILE, O_RDONLY);
  if (file < 0)
  {
    if (errno == ENOENT)
    {
      *bunnies = NULL;
      return 0;
    }
    perror("\n!!! Error opening file for loading");
    return -1;
  }

  int count;
  if (read(file, &count, sizeof(count)) != sizeof(count))
  {
    perror("\n!!! Error reading count");
    close(file);
    return -1;
  }

  *bunnies = (struct bunny_data *)malloc(count * sizeof(struct bunny_data));
  if (*bunnies == NULL)
  {
    perror("\n!!! Memory allocation failed");
    close(file);
    return -1;
  }

  if (read(file, *bunnies, count * sizeof(struct bunny_data)) != count * sizeof(struct bunny_data))
  {
    perror("\n!!! Error reading bunny data");
    free(*bunnies);
    *bunnies = NULL;
    close(file);
    return -1;
  }

  close(file);
  return count;
}

int main(int argc, char **argv)
{
  struct bunny_data *bunnies = NULL;
  int bunny_count = load_data(&bunnies);

  // Temporary data for demonstration
  // if (bunny_count <= 0)
  // {
  //   bunny_count = 11;
  //   bunnies = malloc(bunny_count * sizeof(struct bunny_data));
  //   strcpy(bunnies[0].name, "Bunny1");
  //   strcpy(bunnies[0].poem, "I love Easter eggs");
  //   bunnies[0].eggs = 10;
  //   strcpy(bunnies[1].name, "Bunny2");
  //   strcpy(bunnies[1].poem, "Easter is a time for joy");
  //   bunnies[1].eggs = 20;
  //   strcpy(bunnies[2].name, "Bunny3");
  //   strcpy(bunnies[2].poem, "Hippity hoppity Easter's on its way");
  //   bunnies[2].eggs = 30;
  //   strcpy(bunnies[3].name, "Bunny4");
  //   strcpy(bunnies[3].poem, "Bunny hops with joy");
  //   bunnies[3].eggs = 40;
  //   strcpy(bunnies[4].name, "Bunny5");
  //   strcpy(bunnies[4].poem, "Easter eggs are so sweet");
  //   bunnies[4].eggs = 50;
  //   strcpy(bunnies[5].name, "Bunny6");
  //   strcpy(bunnies[5].poem, "Bunny loves to hop");
  //   bunnies[5].eggs = 60;
  //   strcpy(bunnies[6].name, "Bunny7");
  //   strcpy(bunnies[6].poem, "Easter is a time for fun");
  //   bunnies[6].eggs = 70;
  //   strcpy(bunnies[7].name, "Bunny8");
  //   strcpy(bunnies[7].poem, "Hippity hoppity Easter's on its way");
  //   bunnies[7].eggs = 80;
  //   strcpy(bunnies[8].name, "Bunny9");
  //   strcpy(bunnies[8].poem, "Easter is a time for joy");
  //   bunnies[8].eggs = 90;
  //   strcpy(bunnies[9].name, "Bunny10");
  //   strcpy(bunnies[9].poem, "I love Easter eggs");
  //   bunnies[9].eggs = 100;
  //   strcpy(bunnies[10].name, "Bunny11");
  //   strcpy(bunnies[10].poem, "Easter is a time for joy");
  //   bunnies[10].eggs = 110;
  //   save_data(bunnies, bunny_count);
  // }

  char input;
  int current_page = 0;
  int items_per_page = 5;
  int total_pages = 0;
  while (1)
  {
    total_pages = (bunny_count + items_per_page - 1) / items_per_page;

    printf("--------------------------\n");
    printf("Page %d of %d\n\n", current_page + 1, total_pages);
    printf("[0] New data\n");
    for (int i = current_page * items_per_page; i < (current_page + 1) * items_per_page && i < bunny_count; i++)
    {
      printf("[%d] %s\n", i % items_per_page + 1, bunnies[i].name);
      printf("    \"%s\"\n", bunnies[i].poem);
      printf("    %d\n", bunnies[i].eggs);
    }

    printf("[p] Previous page\n");
    printf("[n] Next page\n");
    printf("[a] Print all data\n");
    printf("[s] Start simulation\n");
    printf("--------------------------\n");

    input = getchar();
    while (getchar() != '\n')
      ;

    if (input == '0')
    {
      struct bunny_data *new_bunnies = (struct bunny_data *)realloc(bunnies, (bunny_count + 1) * sizeof(struct bunny_data));
      if (new_bunnies == NULL)
      {
        perror("\n!!! Failed to allocate memory for new bunny");
        continue;
      }
      bunnies = new_bunnies;
      memset(&bunnies[bunny_count], 0, sizeof(struct bunny_data));

      printf("--------------------------\n");
      printf("Enter new bunny data:\n\n");
      printf("Name: ");
      fgets(bunnies[bunny_count].name, sizeof(bunnies[bunny_count].name), stdin);
      bunnies[bunny_count].name[strcspn(bunnies[bunny_count].name, "\n")] = 0;

      printf("Poem: ");
      fgets(bunnies[bunny_count].poem, sizeof(bunnies[bunny_count].poem), stdin);
      bunnies[bunny_count].poem[strcspn(bunnies[bunny_count].poem, "\n")] = 0;

      bunnies[bunny_count].eggs = 0;
      printf("Eggs: %d\n", bunnies[bunny_count].eggs);
      printf("--------------------------\n");
      printf("New bunny added!\n");

      bunny_count++;
      save_data(bunnies, bunny_count);
    }
    else if (input == 'p' && current_page > 0)
      current_page--;
    else if (input == 'n' && current_page < total_pages - 1)
      current_page++;
    else if (input == 'a')
    {
      printf("--------------------------\n");
      for (int i = 0; i < bunny_count; i++)
        printf("%s - \"%s\" - %d\n", bunnies[i].name, bunnies[i].poem, bunnies[i].eggs);
      printf("\n[0] Go back\n");
      printf("--------------------------\n");
      while (getchar() != '\n')
        ;
    }
    else if (input == 's')
      break;
    else
    {
      int inputNum = input - '1';
      int index = inputNum + current_page * items_per_page;
      if (index >= 0 && (index < bunny_count && inputNum < 5))
      {
        printf("--------------------------\n");
        printf("Select what to change:\n\n");
        printf("[1] Name (%s)\n", bunnies[index].name);
        printf("[2] Poem (\"%s\")\n", bunnies[index].poem);
        printf("[3] Eggs (%d)\n", bunnies[index].eggs);
        printf("\n[0] Go back\n");
        printf("[x] Delete bunny\n");
        printf("--------------------------\n");

        char changeInput = getchar();
        while (getchar() != '\n')
          ;

        if (changeInput == '1')
        {
          printf("New name: ");
          fgets(bunnies[index].name, sizeof(bunnies[index].name), stdin);
          bunnies[index].name[strcspn(bunnies[index].name, "\n")] = 0;
          save_data(bunnies, bunny_count);
        }
        else if (changeInput == '2')
        {
          printf("New poem: ");
          fgets(bunnies[index].poem, sizeof(bunnies[index].poem), stdin);
          bunnies[index].poem[strcspn(bunnies[index].poem, "\n")] = 0;
          save_data(bunnies, bunny_count);
        }
        else if (changeInput == '3')
        {
          printf("New eggs: ");
          scanf("%d", &bunnies[index].eggs);
          while (getchar() != '\n')
            ;
          save_data(bunnies, bunny_count);
        }
        else if (changeInput == 'x')
        {
          for (int i = index; i < bunny_count - 1; i++)
            bunnies[i] = bunnies[i + 1];
          bunny_count--;
          save_data(bunnies, bunny_count);
          printf("Bunny deleted!\n");
        }
        else if (changeInput == '0')
          continue;
        else
          printf("Invalid selection!\n");
      }
      else
        printf("Invalid selection!\n");
    }
  }

  // Második feladatrész
  printf("--------------------------\n");

  int pipefd[2];
  pid_t pid;
  if (pipe(pipefd) == -1)
  {
    perror("\n!!! Pipe opening was not successful\n");
    return -1;
  }

  int status;
  pid_t c = fork();
  if (c < 0)
  {
    perror("\n!!! The fork calling was not succesful\n");
    return -1;
  }

  if (c > 0) // parent
  {
    signal(SIGTERM, handler);
    close(pipefd[1]);
    pause();

    int highest_id = 0;
    int value;
    for (int i = 0; i < bunny_count; i++)
    {
      read(pipefd[0], &value, sizeof(int));
      bunnies[i].eggs = value;
      if (value > bunnies[highest_id].eggs)
        highest_id = i;
    }
    save_data(bunnies, bunny_count);

    printf("--------------------------\n");
    printf("Húsvéti Locsolókirály: %s with %i eggs\n",
           bunnies[highest_id].name, bunnies[highest_id].eggs);
    printf("--------------------------\n");

    close(pipefd[0]);
    waitpid(c, &status, 0);
  }
  else // child
  {
    close(pipefd[0]);
    sleep(1); // "A nyuszik elmennek a házhoz..."
    kill(getppid(), SIGTERM);

    sleep(1);
    srand(time(NULL));
    for (int i = 0; i < bunny_count; i++)
    {
      printf("%s: \"%s\"\n", bunnies[i].name, bunnies[i].poem);
      int r = rand() % 20 + 1;
      printf("Recieved: %i eggs\n\n", r);
      write(pipefd[1], &r, sizeof(int));
    }

    printf("The bunnies finished with the sprinkling!\n");
    close(pipefd[1]);
  }

  free(bunnies);
  return 0;
}