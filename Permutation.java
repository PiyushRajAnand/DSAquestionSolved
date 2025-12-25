package Questions;

public class Permutation {
    public static boolean isPermutation(int arr1[],int arr2[]) {
    	int sum1=0;int sum2=0;
    	int multi1=1;int multi2=1;
    	for(int i=0;i<arr1.length;i++) {
    		sum1+=arr1[i];
    		multi1=multi1*arr1[i];
    	}
    	for(int i=0;i<arr2.length;i++) {
    		sum2+=arr2[i];
    		multi2=multi2*arr2[i];
    	}
        if(sum1==sum2 && multi1==multi2) {
        	return true;
        }
        return false;
    }
	public static void main(String[] args) {
		int arr1[]= {1,2,3,4,5};
		int arr2[]= {2,5,3,1,4};
		System.out.println(isPermutation(arr1,arr2));
	}

}
