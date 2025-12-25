package array;

public class addingTwoMatrix {

	public static void main(String[] args) {
		int a[][]= {{1,2,3,4},{5,6,7,8}};
		int b[][]= {{9,10,11,12},{13,14,15,16}};
		int c[][]=new int[2][4];
		for(int i=0;i<2;i++) {
			for(int j=0;j<4;j++) {
				c[i][j]=a[i][j]+b[i][j];
			}                             
		}                                      
		for(int x[]:c) {                                           
			for(int y:x) {
				System.out.print(y+"\t                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   ");
			}
		}
	}                                                                   

}
