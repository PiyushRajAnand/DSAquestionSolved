package Questions;

public class SumOfDiagonal {
    public static int sumOfDiagonal(int a[][]) {
    	int sum=0;
    	for(int i=0;i<a.length;i++) {
    		for(int j=0;j<a.length;j++) {
    			if(i==j) {
    				sum+=a[i][j];
    			}
    		}
    	}
    	return sum;
    }
	public static void main(String[] args) {
		int g[][]= {{1,2,3},{4,5,6},{7,8,9}};
		System.out.println("Sum of diagonal of a matrix: "+sumOfDiagonal(g));
	}
}
