package array;

public class deleting {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6,7,8,9};
		int delete=5;
		int b=a[delete];
		for(int i=delete;i<a.length-1;i++) {
			a[i]=a[i+1];
		}
		for(int x:a) {
			System.out.println(x);
		}
	}

}
