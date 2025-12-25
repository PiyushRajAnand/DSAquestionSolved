package Questions;
import java.util.Arrays;
public class ReverseArray {
    public static int[] reverseArray(int arr[]) {
		for(int i=0;i<arr.length/2;i++) {
			int order=arr.length-i-1;
			int temp=arr[i];
			arr[i]=arr[order];
			arr[order]=temp;
		}
//		System.out.println(Arrays.toString(arr));
		return arr;
    }
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6,7,8,9};
		int b[]=new int[arr.length];
		b=reverseArray(arr);
		System.out.println(Arrays.toString(b));
	}
}
