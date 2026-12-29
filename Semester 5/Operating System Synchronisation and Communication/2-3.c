#include <stdio.h>
#include <pthread.h>
int n;
void* ReadCalc(void* arg){
	printf("Enter a number\n");
	scanf("%d", &n);
	n = n * 2;
	return NULL;
}
void* Print(void* arg){	
	printf("The double is : %d\n", n);
	return NULL;
}
int main(){
	pthread_t t1, t2;
	pthread_create(&t1, NULL, ReadCalc, NULL);
	pthread_join(t1, NULL);
	pthread_create(&t2, NULL, Print,NULL);
	pthread_join(t2, NULL);
	return 0;
}
