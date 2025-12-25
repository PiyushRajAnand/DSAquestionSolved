package dsaBASics;
import java.util.Scanner;
public class maxMin {
	public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("enter size: ");
	  int s=sc.nextInt();
	  int a[]=new int[s];
	  int max=a[0];int min=a[0];
	  int count1=0;int count2=0;
	  int index1=0;int index2=0;
	  for(int i=0;i<a.length;i++) {
		  a[i]=sc.nextInt();
	  }
	  for(int i=0;i<a.length;i++) {
		  if(a[i]>max) {
			  max=a[i];
			  index1=i;
		  }else if(a[i]==max){
			 count1++;  
		  }
	  }
	  for(int i=0;i<a.length;i++) {
		  if(a[i]<min) {
			  min=a[i];
			  index2=i;
		  }else if(min==a[i]) {
			  count2++;
			  index2=i;
		  }
	  }
	  System.out.println("size: "+s);
	  System.out.println("maximum element is "+max+" occurs "+count1+ "times");
	  System.out.println("minimum element is "+min+" occurs "+count2+ "times");
	  System.out.println("first occurance of max elemnt is "+(index1+1));
	  System.out.println("last occurance of min element is "+(index2+1));
	}
}
