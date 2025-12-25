package Questions;
import java.util.Arrays;
public class arrayPrinting {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6,7};
		int left=0;
		int right=a.length-1;
		int index=0;
		int result[]=new int[a.length];
		while(left<=right) {
			if(index<a.length) {
				result[index++]=a[right--];
			}
			if(index<a.length) {
				result[index++]=a[left++];
			}
		}
		System.out.println(Arrays.toString(result));
	}

}
