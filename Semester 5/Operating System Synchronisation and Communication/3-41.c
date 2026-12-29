#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/mman.h>
#include <sys/wait.h>
#include <semaphore.h>
#define N 3
typedef struct{
    sem_t mutex;
    sem_t gate;
    int count;
}Shared;
int main(){
    Shared *s = mmap(NULL, sizeof(Shared),
                     PROT_READ | PROT_WRITE,
                     MAP_SHARED | MAP_ANONYMOUS,
                     -1, 0);
    if(s == MAP_FAILED){
        perror("mmap");
        return 1;
    }
    sem_init(&s->mutex, 1, 1);
    sem_init(&s->gate, 1, 0);
    s->count = 0;
    for(int i = 1; i <= N; i++){
        pid_t pid = fork();
        if(pid == 0){
            printf("P%d: Before rendezvous\n", i);
            fflush(stdout);
            sem_wait(&s->mutex);
            s->count++;
            if(s->count == N){
                for(int j = 0; j < N; j++){
                    sem_post(&s->gate);
                }
            }
            sem_post(&s->mutex);
            sem_wait(&s->gate);
            printf("P%d: After rendezvous\n", i);
            fflush(stdout);
            exit(0);
        }
        if(pid < 0){
            perror("fork");
            return 1;
        }
    }
    for(int i = 0; i < N; i++){
        wait(NULL);
    }
    sem_destroy(&s->mutex);
    sem_destroy(&s->gate);
    munmap(s, sizeof(Shared));
    return 0;
}
