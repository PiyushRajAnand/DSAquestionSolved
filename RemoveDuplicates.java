package Questions;

import java.util.Arrays;

public class RemoveDuplicates {
    public static int[] removeDuplicates(int arr[]) {
       int a[]=new int[arr.length];int g=0;
       for(int i=0;i<arr.length;i++) {
    	   boolean s=false;
    	   for(int j=i+1;i<arr.length;j++) {
    		   if(arr[i]==arr[j]) {
    			   s=true;
    			   break;
    		   }
    	   }
    	   if(!s) {
    		   a[g++]=arr[i];
    	   }
       }
       return Arrays.copyOf(a,g);
    }
	public static void main(String[] args) {
         int a[]= {1,1,2,2,3,4,5};
         System.out.println((removeDuplicates(a)));
	}

}
