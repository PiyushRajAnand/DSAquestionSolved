package array;

public class firstAndSecondMax {

	public static void main(String[] args) {
       int a[]= {12,15,3,34,8,51,6};
       int max1=a[0];int max2=a[0];
       for(int i=0;i<a.length;i++) {
    	   if(a[i]>max1) {
    		  max2=max1;
    		  max1=a[i];
    	   }
       }
       System.out.println(max1+ " " +max2-);
	}

}
