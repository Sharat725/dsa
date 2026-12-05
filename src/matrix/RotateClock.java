package matrix;

public class RotateClock {
	//rotate 90 deg
//	public static void main(String[] args) {
//		int[][]a= {{1,2,3},{4,5,6},{7,8,9}};
//		for(int r=0;r<a.length;r++) {
//			for(int c=a.length-1;c>=0;c--) {
//				System.out.print(a[c][r]+" ");
//			}System.out.println();
//		}
//	}
	
	
//	rotate 90 deg
	public static void main(String[] args) {
		int[][]a= {{1,2,3},{4,5,6},{7,8,9}};
		for(int r=0;r<a.length;r++) {
			int i=0,j=a[r].length-1;
			while(i<j) {
				int t=a[i][r];
				a[i][r]=a[j][r];
				a[j][r]=t;
				i++;j--;
			}
		}
		
		for(int r=0;r<a.length;r++) {
			for(int c=r+1;c<a[r].length;c++) {
				int t=a[r][c];
				a[r][c]=a[c][r];
				a[c][r]=t;
			}
		}
		for(int r=0;r<a.length;r++) {
			for(int c=0;c<a.length;c++) {
				System.out.print(a[r][c]+" ");
			}System.out.println();
		}
	}

}
