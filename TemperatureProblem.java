package Questions;
import java.util.*;

public class TemperatureProblem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of days do you want to insert temperature:");
        int days=sc.nextInt();
        int a[]=new int[days];
        int input;int sum=0;
        for(int i=0;i<days;i++) {
        	System.out.print("Temperature of day "+(i+1));
        	input=sc.nextInt();
        	a[i]=input;
        	sum+=input;
        }
        int average=sum/days;
        int counter=0;
        for(int i=0;i<days;i++) {
        	if(a[i]>average) {
        		counter++;
        	}
        }
        System.out.println("Average temperature: "+average);
        System.out.println("No of days above average temperatur: "+counter);
	}

}
