package dsaBASics;

public class differentOrderOfWord {

	public static void main(String[] args) {
	   String k="apple";
	   int count=0;
	   for(int a=0;a<k.length();a++) {
		   for(int b=0;b<k.length();b++) {
			   for(int c=0;c<k.length();c++) {
				   for(int d=0;d<k.length();d++) {
					   for(int e=0;e<k.length();e++) {
						   if(a!=b&&a!=c&&a!=d&&a!=e&&b!=c&&b!=d&&b!=e&&c!=d&&c!=e&&d!=e) {
							   System.out.println(k.charAt(a)+""+k.charAt(b)+""+k.charAt(c)+""+k.charAt(d)+""+k.charAt(e));
							   count++;
						   }
					   }
				   }
			   }
		   }
	   }
      System.out.println(count);
	}

}
