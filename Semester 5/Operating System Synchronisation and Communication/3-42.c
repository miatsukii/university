#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/mman.h>
#include <sys/wait.h>
#include <pthread.h>
#define N 3
typedef struct{
    pthread_mutex_t mutex;
    pthread_cond_t cond;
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
    pthread_mutexattr_t ma;
    pthread_mutexattr_init(&ma);
    pthread_mutexattr_setpshared(
        &ma, PTHREAD_PROCESS_SHARED
    );
    pthread_mutex_init(&s->mutex, &ma);
    pthread_mutexattr_destroy(&ma);
    pthread_condattr_t ca;
    pthread_condattr_init(&ca);
    pthread_condattr_setpshared(
        &ca, PTHREAD_PROCESS_SHARED
    );
    pthread_cond_init(&s->cond, &ca);
    pthread_condattr_destroy(&ca);
    s->count = 0;
    for(int i = 1; i <= N; i++){
        pid_t pid = fork();
        if (pid == 0) {
            printf("P%d: Before rendezvous\n", i);
            fflush(stdout);
            pthread_mutex_lock(&s->mutex);
            s->count++;
            if(s->count == N){
                pthread_cond_broadcast(&s->cond);
            }else{
                while(s->count < N){
                    pthread_cond_wait(
                        &s->cond, &s->mutex
                    );
                }
            }
            pthread_mutex_unlock(&s->mutex);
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
    pthread_mutex_destroy(&s->mutex);
    pthread_cond_destroy(&s->cond);
    munmap(s, sizeof(Shared));
    return 0;
}
