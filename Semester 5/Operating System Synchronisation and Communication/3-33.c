#include <stdio.h>
#include <pthread.h>
#include <semaphore.h>
int x, y;
sem_t s;
void* p1(void* arg){
	x = x + 1;
	sem_post(&s);
	return NULL;
}
void* p2(void* arg){
	x = x + 2;
	sem_post(&s);
	return NULL;
}
void* p3(void* arg){
	sem_wait(&s);
	sem_wait(&s);
	y = x * 3;
	printf("%d\n", y);
	return NULL;
}
int main(){
	pthread_t t1, t2, t3;
	sem_init(&s, 0, 0);
	pthread_create(&t1, NULL, p1, NULL);
	pthread_create(&t2, NULL, p2, NULL);
	pthread_create(&t3, NULL, p3, NULL);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	pthread_join(t3, NULL);
	sem_destroy(&s);
	return 0;
}
