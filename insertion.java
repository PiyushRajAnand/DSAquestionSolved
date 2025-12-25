package array;

public class insertion {

	public static void main(String[] args) {
		int a[]=new int[5];
		a[0]=1;
		a[1]=2;
		a[2]=4;
		a[3]=5;
		int insert=3;
		int index=2;
		for(int i=a.length-1;i>=index;i--) {
			a[i]=a[i-1];
		}
		a[index]=insert;
		for(int c:a) {
			System.out.println(c);
		}
	}

}
