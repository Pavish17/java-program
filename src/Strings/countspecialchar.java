package Strings;
import java.util.*;
public class countspecialchar {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
           System.out.print("enter string:");
           String s=sc.nextLine();
           int count =0;
           for(int i=0;i<s.length();i++) {
        	   char ch=s.charAt(i);
        	   if(!(ch>='a'&&ch<='z')&&!(ch>='A'&&ch<='Z')&&!(ch>='0'&&ch<='9')) {
        		   count++;
        	   }
           }
           System.out.print(""+count);
	}

}
