#include <stdio.h>
#include <pthread.h>
#define SIZE 6
int tab[SIZE] = {1, 2, 3, 4, 5, 6};
int sum = 0;
void* calculate_sum(void* arg);
int main(){
	pthread_t th1, th2;
	int start1 = 0;
	int start2 = SIZE/2;
	pthread_create(&th1, NULL, calculate_sum, (void*)&start1);
	pthread_create(&th2, NULL, calculate_sum, (void*)&start2);
	pthread_join(th1, NULL);
	pthread_join(th2, NULL);
	printf("The sum is: %d\n", sum);
	return 0;
	
}
void* calculate_sum(void* arg){
	int start = *((int*) arg);
	int end = start + SIZE/2;
	for (int i = start; i < end; i++){
		sum += tab[i];
	}
}
