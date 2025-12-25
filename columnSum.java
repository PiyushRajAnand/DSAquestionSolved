package array;
import java.util.*;
public class columnSum {
	public static void sumColumn(double[][] m) {
		for(int i=0;i<m.length;i++) {
			double sum=0;
			for(int j=0;j<m.length;j++) {
				sum=sum+m[j][i];
			}
			System.out.println(sum+"coulumn"+i);
		}
		
	}

	public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   double a[][]=new double[4][4];
	   for(int i=0;i<a.length;i++) {
		   for(int j=0;j<a.length;j++) {
			   a[i][j]=sc.nextDouble();
		   }
	   }
	   sumColumn(a);
	}

}
