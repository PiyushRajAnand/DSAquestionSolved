package array;
import java.util.*;
public class arraylist {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<String>a=new ArrayList<String>();
		String s;
		while(!(s=sc.nextLine()).isEmpty()) {
			a.add(s);
		}
        for(int i=a.size()-1;i>=0;i--) {
        	System.out.println(a.get(i));
        }
	}
}
