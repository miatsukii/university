#include <stdio.h>
#include <pthread.h>
#include <stdatomic.h>
int count = 0;
atomic_int flag[2] = {0, 0};
atomic_int turn = 0;
void lock(int id){
	atomic_store(&flag[id], 1);
	atomic_store(&turn, 1 - id);
	while (atomic_load(&flag[1 - id]) && atomic_load(&turn) == 1 - id){
		//busy wait
	}
}
void unlock(int id){
	atomic_store(&flag[id], 0);
}
void* worker(void* arg){
	int id = *(int *)arg;
	for(int i = 0; i < 100000; i++){
		lock(id);
		if(id == 0)
			count ++;
		else
			count --;
		unlock(id);
	}
	return NULL;
}
int main(){
	pthread_t t1, t2;
	int id1 = 0;
	int id2 = 1;
	pthread_create(&t1, NULL, worker, &id1);
	pthread_create(&t2, NULL, worker, &id2);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	printf("The account balance: %d\n", count);
	return 0;
}
