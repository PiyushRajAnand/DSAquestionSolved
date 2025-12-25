package Questions;

public class MaxProduct {
    public static String maxProduct(int a[]) {
    	String p="";
    	int maxP=1;
    	for(int i=0;i<a.length;i++) {
    		for(int j=i+1;j<a.length;j++) {
    			if(a[i]*a[j]>maxP) {
    				maxP=a[i]*a[j];
    				p="{"+Integer.toString(a[i])+","+Integer.toString(a[j])+"}";
    			}
    		}
    	}
    	return p;
    }
	public static void main(String[] args) {
		int a[]= {10,20,30,40,50};
		System.out.println(maxProduct(a));
	}
}
