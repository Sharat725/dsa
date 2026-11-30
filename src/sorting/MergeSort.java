package sorting;

import java.util.Arrays;

public class MergeSort {
	
	public static void divide(int[] a,int li, int hi) {
		if(li<hi) {
			int mid=(li+hi)/2;
			divide(a,li,mid);
			divide(a,mid+1,hi);
			merge(a,li,mid,hi);
		}
	}
	
	public static void merge(int[] a,int li,int mid,int hi) {
		int[] temp=new int[hi-li+1];
		int left=li, right=mid+1;
		int index=0;
		
		while(left<=mid && right<=hi) {
			if(a[left]<=a[right]) {
				temp[index]=a[left];
				left++;
			}else {
				temp[index]=a[right];
				right++;
			}
			index++;
		}
		
		while(left<=mid) {
			temp[index++]=a[left++];
		}
		
		while(right<=hi) {
			temp[index++]=a[right++];
		}
		
		for(int i=0;i<temp.length;i++) {
			a[li+i]=temp[i];
		}
	}
	
	public static void main(String[] args) {
		int[] a= {7,3,9,1,2,4,5,6,8};
		System.out.println(Arrays.toString(a));
		divide(a,0,a.length-1);
		System.out.println("After Sorting");
		System.out.println(Arrays.toString(a));
		
	}
}
