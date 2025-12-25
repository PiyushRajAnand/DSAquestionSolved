package dsaBASics;

public class typeTWOagainAndAgain {
    public static int sumOfDigits(int n) {
    	int sum=0;int r=0;
    	while(n!=0) {
    		r=n%10;
    		sum=sum+r;
    		n=n/10;
    	}
    	return sum;
    }
	public static void main(String[] args) {
		int n=23456;
		while(n>=10) {
			n=sumOfDigits(n);
		}
        System.out.println(n);
	}

}
