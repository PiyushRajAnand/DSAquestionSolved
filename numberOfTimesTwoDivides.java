package dsaBASics;
import java.util.Scanner;
public class numberOfTimesTwoDivides {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int m=n;
		int count=0;
		while(n>2) {
			n=n/2;
			count++;
		}
		System.out.println("2 divides "+m+" "+count+"times");
	}
}
