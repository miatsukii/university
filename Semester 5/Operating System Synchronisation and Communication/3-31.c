#include <stdio.h>
#include <pthread.h>
#include <semaphore.h>
int x, y;
sem_t s1, s2;
void* p1(void* arg){
	x = 5;
	sem_post(&s1);
	return NULL;
}
void* p2(void* arg){
	sem_wait(&s1);
	y = x * 2;
	sem_post(&s2);
	return NULL;
}
void* p3(void* arg){
	sem_wait(&s2);
	printf("%d\n", y);
	return NULL;
}
int main(){
	pthread_t t1, t2, t3;
	sem_init(&s1, 0, 0);
	sem_init(&s2, 0, 0);
	pthread_create(&t1, NULL, p1, NULL);
	pthread_create(&t2, NULL, p2, NULL);
	pthread_create(&t3, NULL, p3, NULL);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	pthread_join(t3, NULL);
	sem_destroy(&s1);
	sem_destroy(&s2);
	return 0;
}
