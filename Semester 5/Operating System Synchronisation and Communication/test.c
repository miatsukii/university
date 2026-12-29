#include <stdio.h>
#include <pthread.h>
#include <semaphore.h>
int result = 0;
sem_t s;
void* calculate(void* arg){
	int N = *(int *) arg;
	for(int i = 1; i <= N; i++){
		if(i % 2 == 0){
			result += i;
		}
	}
	sem_post(&s);
	return NULL;
}
void* display(void* arg){
	sem_wait(&s);
	printf("The result is %d\n", result);
	return NULL;
}
int main(){
	int N;
	pthread_t t1, t2;
	sem_init(&s, 0, 0);
	printf("Enter a number:\n");
	scanf("%d", &N);
	pthread_create(&t1, NULL, calculate, &N);
	pthread_create(&t2, NULL, display, NULL);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	sem_destroy(&s);
	return 0;
}
