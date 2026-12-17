#include<stdio.h>
void main(){
	int i,n,left=0,temp;
	scanf("%d",&n);
	int a[n],right=n-1;
	for(i=0;i<n;i++){
		scanf("%d",&a[i]);
	}
	for(i=0;i<n;i++){
		if(a[i]!=0){
//			temp=a[left];
//			a[left]=a[i];
//			a[i]=temp;
			a[left]=a[i];
			left++;
		  }
	}
	for(i=left;i<n;i++){
		a[i]=0;
	}
	for(i=0;i<n;i++){
	printf("%d ",a[i]); 
	}
}

