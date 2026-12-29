#include <stdio.h>
#include <pthread.h>
void* Star(void* arg){
	for (int i=0; i<=5; i++){
		printf("*\n");
	}
	return NULL;
}
void* Hash(void* arg){
	for (int i=0; i<=5; i++){
		printf("#\n");
	}
	return NULL;
}
int main(){
	pthread_t t1, t2;
	pthread_create(&t1, NULL, Star,NULL);
	pthread_create(&t2, NULL, Hash,NULL);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	return 0;
}
