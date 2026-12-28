package Method;

import java.util.Scanner;

public class methodoverloading {
	public static int add(int a,int b) {
		int sum=a+b;
		return sum;
	}
	public static int add(int a,int b,int c) {
		int sum=a+b+c;
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		 int res1=add(a,b);
		 int res2=add(a,b,c);
		 System.out.println("a+b:"+res1);
		 System.out.println("a+b+c:"+res2);
		
	
	}

}
