package array;
import java.util.*;
public class rowColumnSum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
       int a[][]=new int[3][3];int sum=0;
       for(int i=0;i<3;i++) {
    	  for(int j=0;j<3;j++) {
    		  a[i][j]=sc.nextInt();
    		  sum=sum+a[i][j];
    	  }
       }
       System.out.println(sum);
	}

}
