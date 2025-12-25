package array;
import java.util.*;
public class columnSum2 {
	public static int sumColumn(int[][] m, int columnIndex) {
		int sum=0;
		for(int j=0;j<3;j++) {
			sum=sum+m[j][columnIndex];
		}
		return sum;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a[][]=new int[3][3];
		for(int i=0;i<a.length;i++) {
			   for(int j=0;j<a.length;j++) {
				   a[i][j]=sc.nextInt();
			   }
		}
		int sum=0;
		for(int i=0;i<3;i++) {
			sum=sumColumn(a,i);
			System.out.println(sum+" "+i);
		}

	}

}
