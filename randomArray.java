package array;
import java.util.*;
public class randomArray {
	public static void main(String[] args) {
	   Random rc=new Random();
	   int a[][]=new int[4][4];
	   for(int i=0;i<a.length;i++) {
		   for(int j=0;j<a.length;j++) {
			   a[i][j]=rc.nextInt(2);
		   }
	   }
	   for(int i=0;i<a.length;i++) {
		   for(int j=0;j<a.length;j++) {
			   System.out.print(a[i][j]+"\t");
		   }
		   System.out.println(" ");
	   }
	   int maxR=0;int indexR=0;
	   for(int i=0;i<a.length;i++) {
		   int rCount=0;
		   for(int j=0;j<a.length;j++) {
			   if(a[i][j]==1) {
				   rCount++;
			   }
		   }
		   if(rCount>maxR) {
			   indexR=i;
		   }
	   }
	   System.out.println("largest row index is "+indexR);
	   int minR=0;int indexC=0;
	   for(int i=0;i<a.length;i++) {
		   int Ccount=0;
		   for(int j=0;j<a.length;j++) {
			   if(a[j][i]==1) {
				   Ccount++;
			   }
			   if(minR<Ccount) {
				   indexC=j;
			   }
		   }
	   }
	   System.out.println("largest coulumn index is "+indexC);
	}
}
