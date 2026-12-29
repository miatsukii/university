#include <stdio.h>
#include <pthread.h>
struct num{
	int s;
	int p;
	int a;
	int b;
};
void* Sum(void* arg){
	struct num* n = (struct num*) arg;
	n->s = n->a + n->b;
	return NULL;
}
void* Product(void* arg){
	struct num* n = (struct num*) arg;
	n->p = n->a * n->b;
	return NULL;	
}
int main(){
	pthread_t t1,t2;
	struct num n;
	printf("Enter first number:\n");
	scanf("%d", &n.a);
	printf("Enter second number:\n");
	scanf("%d", &n.b);
	pthread_create(&t1, NULL, Sum, &n);
	pthread_create(&t2, NULL, Product, &n);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	printf("The sum is: %d\n", n.s);
	printf("The product is: %d\n", n.p);
	return 0;
}
