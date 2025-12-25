package array;

public class addingteoISUINGMETHOD {
    public static int[][] sum(int a[][],int b[][]) {
    	int result[][]=new int[3][3];
    	for(int i=0;i<a.length;i++) {
    		for(int j=0;j<a.length;j++) {
    			result[i][j]=a[i][j]+b[i][j];
    		}
    	}
    	return result;
    }
	public static void main(String[] args) {
		int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int b[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int summ[][]=sum(a,b);
		for(int x[]:summ) {
			for(int y:x) {
				System.out.print(y+"\t");
			}
			System.out.println(" ");
		}
	}

}
