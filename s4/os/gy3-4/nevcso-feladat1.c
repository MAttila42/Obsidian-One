#include <stdio.h>
#include <unistd.h>
#include <stdlib.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <errno.h> // for errno, the number of last error
#include <string.h>

int main(int argc, char *argv[])
{
    int pid, fd;
    printf("Fifo start!\n");
    char pipename[20];
    // In most of system not required full path,
    // enough a simple name, eg. alma.fa
    // In Debian must define full path name,
    // so best place is in Debian the /tmp dir.
    sprintf(pipename, "/tmp/%d", getpid());
    int fid = mkfifo(pipename, S_IRUSR | S_IWUSR); // creating named pipe file
    // S_IWGRP, S_IROTH (other jog), file permission mode
    // the file name: fifo.ftc
    // the real fifo.ftc permission is: mode & ~umask
    if (fid == -1)
    {
        printf("Error number: %i", errno);
        perror("Gaz van:");
        exit(EXIT_FAILURE);
    }
    printf("Mkfifo vege, fork indul!\n");
    pid = fork();

    if (pid > 0) // parent
    {
        printf("Szulo!\n");
        char s[1024] = "Semmi";
        // printf("Csonyitas eredmenye szuloben: %d!\n", fid);
        fd = open(pipename, O_RDONLY);
        while (strcmp(s, "over") != 0)
        {
            read(fd, s, sizeof(s));
            printf("Szulo - Olvas: %s\n", s);
        }
        close(fd);
        printf("A szulonek is annyi!\n");
        // remove fifo.ftc
        unlink(pipename);
    }
    else // child
    {
        printf("Gyerek!\n");
        // printf("Csonyitas eredmenye: %d!\n", fid);
        fd = open(pipename, O_WRONLY);
        char s[1024];
        while (strcmp(s, "over") != 0)
        {
            printf("Gyerek - Kovetkezo uzi:\n");
            scanf("%s", s);
            write(fd, s, sizeof(s));
        }
        // write(fd, "Hajra Fradi!\n", 12);
        close(fd);
        printf("A gyereknek annyi!\n");

        // char s[1024];
        // scanf("%s", &s);
        // int i;
        // scanf("%i", &i);
        // while (fgetc(stdin) != '\n')
        //     ;

        // fgets(s, sizeof(s), stdin);
        // int i = atoi(s);
        // s[strlen(s) - 1] = '\0';
    }

    return 0;
}
