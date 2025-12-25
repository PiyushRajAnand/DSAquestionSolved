package Questions;

import java.util.Arrays;

public class TwoSum {
    public static int[] twoSum(int a[],int target) {
    	int b[]=new int[2];
    	int g=-1;int h=-1;
    	for(int i=0;i<a.length;i++) {
    		for(int j=i+1;j<a.length;j++) {
    			if(target==a[i]+a[j]) {
    				return new int[] {i,j};
    			}
    		}
    	}
    	return null;
    }
	public static void main(String[] args) {
		int a[]= {1,7,4,2,3};
		System.out.println(Arrays.toString(twoSum(a,6)));
	}
}
