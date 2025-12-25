package dsaBASics;

public class AgainSumAgain {
    public static int digitSum(int n) {
    	while(n>=10) {
    		n=sum(n);
    	}
    	return n;
    }
    public static int sum(int n) {
    	int sum=0;int r=0;
    	while(n!=0) {
    		r=n%10;
    		sum=sum+r;
    		n=n/10;
    	}
    	return sum;
    }
	public static void main(String[] args) {
		int f=digitSum(9294);
		System.out.println(f);

	}

}
