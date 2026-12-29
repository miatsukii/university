#include <stdio.h>
#include <pthread.h>
int x = 0;
void* fonc1(void* arg);
void* fonc2(void* arg);
int main(){
	pthread_t t1, t2;
	pthread_create(&t1, NULL, fonc1, NULL);
	pthread_create(&t2, NULL, fonc2, NULL);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	printf("Final value of x after executing threads t1 and t2: %d\n", x);
	return 0;
}
void* fonc1(void* arg){
	x = x + 1;
	printf("Value of x in thread t1: %d\n", x);
	return 0;
}
void* fonc2(void* arg){
	x = x + 2;
	printf("Value of x in thread t2: %d\n", x);
	return NULL;
}
