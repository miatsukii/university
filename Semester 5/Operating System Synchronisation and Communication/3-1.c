#include <stdio.h>
#include <pthread.h>
int count = 0;
void* deposit(void* arg){
	for(int i = 0; i < 100000; i++){
		count ++;
	}
	return NULL;
}
void* withdrawal(void* arg){
	for(int i = 0; i < 100000; i++){
		count --;
	}
	return NULL;
}
int main(){
	pthread_t t1, t2;
	pthread_create(&t1, NULL, deposit, NULL);
	pthread_create(&t2, NULL, withdrawal, NULL);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	printf("The account balance: %d\n", count);
	return 0;
}
