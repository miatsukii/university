#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/mman.h>
#include <sys/wait.h>
#include <pthread.h>
#define N 3
typedef struct{
    pthread_barrier_t barrier;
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
    pthread_barrierattr_t attr;
    pthread_barrierattr_init(&attr);
    pthread_barrierattr_setpshared(
        &attr, PTHREAD_PROCESS_SHARED
    );
    pthread_barrier_init(
        &s->barrier, &attr, N
    );
    pthread_barrierattr_destroy(&attr);
    for(int i = 1; i <= N; i++){
        pid_t pid = fork();
        if(pid == 0){
            printf("P%d: Before rendezvous\n", i);
            fflush(stdout);
            pthread_barrier_wait(&s->barrier);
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
    pthread_barrier_destroy(&s->barrier);
    munmap(s, sizeof(Shared));
    return 0;
}
