package Questions;

import java.util.Arrays;

public class BestScore {
    public static int[] bestScore(int arr[]) {
    	int max1=arr[0];
    	int max2=arr[0];
    	int f[]=new int[2];
    	for(int i=0;i<arr.length;i++) {
    		if(arr[i]>max1) {
    			max2=max1;
    			max1=arr[i];
    		}
    	}
    	f[0]=max2;
    	f[1]=max1;
    	return f;
    }
	public static void main(String[] args) {
		int score[]= {84,85,86,87,85,90,85,83,23,45,84,1,2,0};
		System.out.println(Arrays.toString(bestScore(score)));
	}
}
