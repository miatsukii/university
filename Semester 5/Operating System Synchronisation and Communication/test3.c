#include <stdio.h>
int double_value(){
	int a;
	scanf("%d", &a);
	a = a * 2;
	return a;
};
int main() {
	int b = double_value();
	printf("the double of a is : %d\n", b);
	return 0;
}
