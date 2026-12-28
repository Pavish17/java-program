package Method;

import java.util.Scanner;

public class recrusion {
	public static int fact(int a) {
		if(a==1) {
			return 1;
		}
		else {
			return a*fact(a-1);
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter fact: ");
				
		int a=sc.nextInt();
		int res=fact(a);
		System.out.print("result: "+res);
		

	}

}
