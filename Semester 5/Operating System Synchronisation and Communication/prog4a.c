#include <stdio.h>
#include <unistd.h>
int x = 0;
int main(){
	pid_t p1, p2;
	p1 = fork();
	if (p1 == 0){
		x = x + 1;
		printf("Value of x in process p1: %d\n", x);
		return 0;
	} else if (p1 > 0){
		sleep(1);
		p2 = fork();
		if (p2 == 0){
			x = x + 2;
			printf("Value of x in process p2: %d\n", x);
			return 0;
		} else if (p2 > 0){
			sleep(1);
			printf("Value of x in the main process: %d\n", x);
		} else {
			printf("Error creating process p2\n");
			return 1;
		}
	} else {
		printf("Error creating process p1\n");
		return 1;
	}
	printf("Final value of x after executing processes p1 and p2: %d\n", x);
	return 0;
}
