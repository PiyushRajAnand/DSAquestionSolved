package Questions;

public class FindNumberInArray {
    public static int findNumber(int a[],int target) {
    	for(int i=0;i<a.length;i++) {
    		if(a[i]==target) {
    			return i+1;
    		}
    	}
    	return -1;
    }
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6,7,8,9};
		System.out.println(findNumber(a,4));
	}

}
