package Method;

import java.util.*;

public class methodwithparameter {
	  public static int add(int a,int b) {
		  int sum=a+b;
		  return sum;
	  }
	  

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.print("Enter a:");
		int a=sc.nextInt();
		System.out.print("Enter b:");
		int b=sc.nextInt();
		int Sum=add(a,b);
		System.out.print("a+b:"+Sum);

	}

}
