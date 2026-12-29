#include <stdio.h>
#include <unistd.h>
#include <sys/types.h>
#include <sys/wait.h>
void Star(){
	for (int i=0; i<=5; i++){
		printf("*\n");
		fflush(stdout);
	}
}
void Hash(){
	for (int i=0; i<=5; i++){
		printf("#\n");
		fflush(stdout);
	}
}
int main(){
	pid_t pid = fork();
	if (pid < 0){
		perror("fork");
		return 1;
	}
	if (pid == 0){
		Hash();
	} else {
		Star();
		wait(NULL);
	}
	return 0;
}
