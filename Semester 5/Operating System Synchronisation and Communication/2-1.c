#include <stdio.h>
#include <pthread.h>
void* Hello(void* arg){
	printf("HELLO\n");
	return NULL;
}
int main(){
	pthread_t t;
	pthread_create(&t, NULL, Hello, NULL);
	pthread_join(t, NULL);
	return 0;
}
