package array;

public class reversing {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		int b[]=new int[a.length];int m=0;
		for(int i=a.length-1;i>=0;i--) {
			b[m++]=a[i];			
		}
        for(int k:b) {
        	System.out.println(k);
        }
	}
}
