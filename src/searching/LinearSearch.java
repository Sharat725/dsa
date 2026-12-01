package searching;

public class LinearSearch {
	static void linearSearch(int[] arr,int v) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==v) {
				System.out.println("The value found at "+i);
				return;
			}
		}
		System.out.println("Value not found");
	}
	
	public static void main(String[] args) {
		int[] arr= {5,3,2,8,9,4,6,7,1};
		linearSearch(arr,8);
	}
}
