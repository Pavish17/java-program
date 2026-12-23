package Strings;

import java.util.Scanner;

public class togglechar {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter string:");
		String s=sc.nextLine();
         String res="";
         for(int i=0;i<s.length();i++) {
        	 char ch=s.charAt(i);
        	 if(Character.isUpperCase(ch)) {
        		 res=res+Character.toLowerCase(ch);
        	 }else if(Character.isLowerCase(ch)) {
        		 res=res+Character.toUpperCase(ch);
        		 
        	 }else {
        		 res=res+ch;
        	 }
         }System.out.print(""+res);
	}

}
