package matrix;

public class reverseeachrow {
	//only print value but not affect real data
//	public static void main(String[] args) {
//		int[][]a= {{1,2,3},{4,5,6},{7,8,9}};
//		for(int r=0;r<a.length;r++) {
//			for(int c=a[r].length-1;c>=0;c--) {
//				System.out.print(a[r][c]+" ");
//			}
//			System.out.println();
//		}
//	}
	
	
	//row reversal of 2d Array two pointer Array
	public static void main(String[] args) {
		int [][]a= {{1,2,3},{4,5,6},{7,8,9}};
		for(int r=0;r<a.length;r++) {
			int i=0,j=a[r].length-1;
			while(i<j) {
				int temp=a[r][i];
				a[r][i]=a[r][j];
				a[r][j]=temp;
				i++;j--;
			}
			
		}
		for(int r=0;r<a.length;r++) {
			for(int c=0;c<a[r].length;c++) {
				System.out.print(a[r][c]+" ");
			}
			System.out.println();
		}
	}
}
