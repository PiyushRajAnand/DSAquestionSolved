package array;

public class increasingSize {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		System.out.println(a.length);
		int b[]=new int[10];
		a=b;
		
		System.out.println(a.length);
	}

}
