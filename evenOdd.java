package dsaBASics;

public class evenOdd {
    public static boolean isOdd(int n) {
    	boolean a=(n&1)!=0;
    	return a;
    }
    public static boolean isEven(int n) {
    	boolean a=(n&1)==0;
    	return a;
    }
	public static void main(String[] args) {
		System.out.println(isOdd(41));
        System.out.println(isEven(32));
	}

}
