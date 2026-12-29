#include <stdio.h>
#include <pthread.h>
int a, b;
void* Sum(void* arg){
	int s;
	s = a + b;
	printf("The sum is: %d\n", s);
	return NULL;
}
void* Product(void* arg){
	int p;
	p = a * b;
	printf("The product is: %d\n", p);
	return NULL;	
}
int main(){
	pthread_t t1,t2;
	printf("Enter first number:\n");
	scanf("%d", &a);
	printf("Enter second number:\n");
	scanf("%d", &b);
	pthread_create(&t1, NULL, Sum, NULL);
	pthread_create(&t2, NULL, Product, NULL);
	pthread_join(t1, NULL);
	pthread_join(t2, NULL);
	return 0;
}
