package Questions;

import java.util.Arrays;

class MF{
	static int middle[];
	public static int[] middleFunction(int arr[]){
		middle=new int[arr.length-2];
		for(int i=0;i<arr.length-2;i++) {
			middle[i]=arr[i+1];
		}
		return middle;
	}
}
public class MiddleFunction {
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6,7,8,9};
		System.out.println(Arrays.toString(MF.middleFunction(a)));
	}
}
