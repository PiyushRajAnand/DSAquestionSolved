package dsaBASics;
import java.util.Scanner;
public class spyNumber {

	public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
     System.out.println("enter a number");
     int n=sc.nextInt();
     int sum=0;int multi=1;int r;
     while(n!=0) {
    	 r=n%10;
    	 sum=sum+r;
    	 multi=multi*r;
    	 n=n/10;
     }
     if(sum==multi) {
    	 System.out.println("spy number");
     }else {
    	 System.out.println("not a spy number");
     }
	}

}
