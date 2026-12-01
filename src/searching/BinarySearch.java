package searching;

public class BinarySearch {
	static void binarySearch(int[] arr,int v) {
		int li=0,hi=arr.length-1;
		while(li<=hi) {
			int mid=(li+hi)/2;
			if(arr[mid]==v) {
				System.out.println("The value is found at "+mid);
				return;
			}
			else if(arr[mid]<v) {
				li=mid+1;
			}
			else {
				hi=mid-1;
			}
		}
		System.out.println("value not found");
	}
	
	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7,8,9};
		binarySearch(arr,6);
	}
}
