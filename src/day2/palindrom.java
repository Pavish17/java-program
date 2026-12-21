package day2;

public class palindrom {

	public static void main(String[] args) {
		int n=1223;
		int rev =0;
		int og =n;
		while(n!=0) {
			int dig=n%10;
			rev = (rev*10) +dig;
			n=n/10;
		}
System.out.println(""+rev);
	
	if(rev==og) {
		System.out.print("yes");
	}else {
		System.out.print("no");
	}
	}}

