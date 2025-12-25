package Questions;

public class minMax {
	public static int max(int arr[],int n) {
		if(n==1) {
			return arr[0];
		}
		return Math.max(arr[n-1], max(arr,n-1));
	}
	public static int min(int arr[],int n) {
		if(n==1) {
			return arr[0];
		}
		return Math.min(arr[n-1], min(arr,n-1));
	}
	public static void main(String[] args) {
		int a[]= {9,8,1,4,6,5,7,3};
		int minimum=min(a,a.length);
		int maximum=max(a,a.length);
		System.out.println("Minimum :"+minimum+"\n"+"Maximum :"+maximum);
	}
}
