package Questions;

public class FindMissingNumber {
    public static void missingNumber(int a[]) {
    	for(int i=0;i<a.length;i++) {
    		if(a[i]!=i+1) {
    			System.out.println("Missing number is "+(i+1));
    			break;
    		}
    	}
    }
	public static void main(String[] args) {
        int a[]= {1,2,4,5,6};
        missingNumber(a);
	}
}
