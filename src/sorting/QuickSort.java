package sorting;

import java.util.Arrays;

public class QuickSort {
	public static int getPivote(int[] arr,int li,int hi) {
		int pivote=hi;
		int j=li-1;
		for(int i=li;i<=hi;i++) {
			if(arr[i]<=arr[pivote]) {
				j++;
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
		return j;
	}
	
	public static void divide(int[] arr,int li,int hi) {
		if(li<hi) {
			int pivoteLocation=getPivote(arr,li,hi);
				divide(arr,li,pivoteLocation-1); //left array
				divide(arr,pivoteLocation+1,hi); // right array
		}
	}
	
	public static void main(String[] args) {
		int[] arr= {6,3,5,7,2,1,4};
		System.out.println("Before Quick Sort:\n"+Arrays.toString(arr));
		divide(arr,0,arr.length-1);
		System.out.println("After Quick Sort:\n"+Arrays.toString(arr));
	}
}
