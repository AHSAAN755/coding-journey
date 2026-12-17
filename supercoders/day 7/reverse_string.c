//reverse a string
#include<stdio.h>
#include<string.h>
void reverse(char a[]){
	int len=strlen(a),i;
	for(i=0;i<len/2;i++){
		char temp=a[i];
		a[i]=a[len-i-1];
		a[len-i-1]=temp;
	}
}
void display(char a[]){
	printf("%s ",a);
}
 int main(){
	char a[100];
	scanf("%s",&a);
	reverse(a);
//	display(a);
	printf("%s ",a);
	return 0;
}
