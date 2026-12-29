#include <stdio.h>
#include <pthread.h>
struct num{
	int s;
	int n;
};
void* Calc(void* arg){
	struct num* n = (struct num*) arg;
	n->s = n->n * 2;
	return NULL;
}
int main(){
	struct num n;
	pthread_t t;
	printf("Enter a number\n");
	scanf("%d", &n.n);
	pthread_create(&t, NULL, Calc, &n);
	pthread_join(t, NULL);
	printf("The double is : %d\n", n.s);
	return 0;
}
