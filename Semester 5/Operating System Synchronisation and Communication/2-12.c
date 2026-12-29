#include <stdio.h>
#include <pthread.h>
char m[100];
void* Print(void* arg){
	//char* m = (char*)arg;
	printf("%s\n", m);
	return NULL;
}
int main(){
	//char m[100];
	pthread_t t1, t2;
	printf("Enter a message\n");
	scanf("%[^\n]s", m);
	pthread_create(&t1, NULL, Print, NULL);
	pthread_join(t1, NULL);
	//pthread_create(&t2, NULL, Print, (void*) m);
	//pthread_join(t2, NULL);
	return 0;
}
