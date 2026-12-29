#include <stdio.h>
#include <pthread.h>
void* CalcPrint(void* arg){
	int n = *(int*) arg;
	int r = n * 2;
	printf("The double is : %d\n", r);
	return NULL;
}
int main(){
	int n;
	pthread_t t;
	printf("Enter a number\n");
	scanf("%d", &n);
	pthread_create(&t, NULL, CalcPrint, &n);
	pthread_join(t, NULL);
	return 0;
}
