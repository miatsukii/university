#include <stdio.h>
void Star(){
	for (int i=0; i<=5; i++){
		printf("*\n");
	}
}
void Hash(){
	for (int i=0; i<=5; i++){
		printf("#\n");
	}
}
int main(){
	Star();
	Hash();
	return 0;
}
