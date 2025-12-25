package array;
import java.util.*;
public class majorDiagonalSum {
	public static double sumMajorDiagonal(double[][] m) {
		double sum=0;
		for(int i=0;i<m.length;i++) {
			for(int j=0;j<m.length;j++) {
				if(i==j) {
					sum=sum+m[i][j];
				}
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        double a[][]=new double[4][4];
        for(int i=0;i<a.length;i++) {
        	for(int j=0;j<a.length;j++) {
        		a[i][j]=sc.nextDouble();
        	}
        }
        for(int i=0;i<a.length;i++) {
        	for(int j=0;j<a.length;j++) {
        		System.out.print(a[i][j]+"\t");
        	}
        	System.out.println(" ");
        }
        double m=sumMajorDiagonal(a);
        System.out.println(m);
	}

}
