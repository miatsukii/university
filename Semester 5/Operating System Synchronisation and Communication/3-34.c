#include <stdio.h>
#include <pthread.h>
int x = 0;
pthread_mutex_t mutex;
void* p1(void* arg){
	pthread_mutex_lock(&mutex);
	x = x + 1;
	pthread_mutex_unlock(&mutex);
	return NULL;
}
void* p2(void* arg){
	pthread_mutex_lock(&mutex);
	x = x + 2;
	pthread_mutex_unlock(&mutex);
	return NULL;
}
void* p3(void* arg){
	pthread_mutex_lock(&mutex);
	x = x + 3;
	printf("%d\n", x);
	pthread_mutex_unlock(&mutex);
	return NULL;
}
int main(){
	pthread_t t1, t2, t3;
	pthread_mutex_init(&mutex, NULL);
	pthread_create(&t1, NULL, p1, NULL);
	pthread_create(&t2, NULL, p2, NULL);
	pthread_create(&t3, NULL, p3, NULL);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	pthread_join(t3, NULL);
	pthread_mutex_destroy(&mutex);
	return 0;
}
