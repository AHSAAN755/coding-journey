//ENCRIPT GIVEN STRING	
#include<stdio.h>
#include<string.h>
int encript(char a[]){
	int len=strlen(a),i,count=1;
	for(i=0;i<len;i++){
		if(a[i]==a[i+1]){
			count++;
		}
		else{
			printf("%c%d",a[i],count);
			count=1;
			}
	}
}
 int main(){
	char a[100];
	scanf("%s",a);
	encript(a);
	return 0;
}
