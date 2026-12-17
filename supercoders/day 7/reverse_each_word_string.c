//reverse each word in a string
#include<stdio.h>
#include<string.h>
void reverseEachWord(char a[],char b[]){
	int len=strlen(a),i,j,k=0,left=0;
	for(i=0;i<len-1;i++){
		if(a[i]==' '){
			int right=i-1;
			for(j=right;j>left;j--){
				b[k++]=a[j];
			}
			b[k++]='\0';
		}
	}
}
 int main(){
	char a[100];
	char b[100];
	gets(a);
	reverseEachWord(a,b);
//	display(a);
	printf("%s ",b);
	return 0;
