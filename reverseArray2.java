package Questions;

import java.util.Arrays;

public class reverseArray2 {
    public static void reverse(int a[]) {
    	for(int i=0;i<a.length/2;i++) {
    		int order=a.length-i-1;
    		int temp=a[i];
    		a[i]=a[order];
    		a[order]=temp;
    	}
    	System.out.println(Arrays.toString(a));
    }
	public static void main(String[] args) {
		int f[]= {1,2,3,4,5};
		reverse(f);
	}
}
