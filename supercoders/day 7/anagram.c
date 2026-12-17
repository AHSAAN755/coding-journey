//reverse each word in a string
#include<stdio.h>
#include<string.h>
int isAnagram(char a[],char b[]){
	int lena=strlen(a),lenb=strlen(b),i,j;
	int f[255]={0};
	if(lena!=lenb)
	return 0;
	for(i=0;a[i]!="\0";i++){
		f[a[i]]++;
	}
	for(i=0;b[i]!="\0";i++){
		f[b[i]]--;
	}
	for(i=0;i<255;i++){
		if(f[i]!=0)
		return 0;
	}
	return 1;
}
 int main(){
	char a[100],b[100];
	scanf("%s",a);
	scanf("%s",b);
	if(isAnagram(a,b)){
	printf("anagram");
	}
	else{
	printf("not anagram");
	}return 0;
}
