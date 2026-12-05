package matrix;

public class ReverseEachColumn {
	//reverse columns
//	public static void main(String[] args) {
//		int[][]a= {{1,2,3},{4,5,6},{7,8,9}};
//		for(int r=a.length-1;r>=0;r--) {
//			for(int c=0;c<a.length;c++) {
//				System.out.print(a[r][c]+" ");
//			}
//			System.out.println();
//		}
//	}
	
	//two pointer Array
	public static void main(String[] args) {
		int[][]a= {{1,2,3},{4,5,6},{7,8,9}};
		for(int col=0;col<a[0].length;col++) {
			int top=0,end=a[col].length-1;
			while(top<end) {
				int temp=a[top][col];
				a[top][col]=a[end][col];
				a[end][col]=temp;
				top++;end--;
			}
		}
		for(int r=0;r<a.length;r++) {
			for(int c=0;c<a.length;c++) {
				System.out.print(a[r][c]+" ");
			}System.out.println();
		}
		
	}
}
