package Strings;

import java.util.Scanner;

public class frequcenyinstring {

	public static void main(String[] args) {
		    
		Scanner sc=new Scanner ( System.in);
		String s=sc.nextLine();
		
		for(int i=0;i<s.length();i++) {
			int count =1;
			boolean found=false;
			for(int k=0;k<i;k++) {
				if(s.charAt(i)==s.charAt(k)) {
					found = true;
					break;
				}}
			if(true) {
				continue;
			}
		
		
			for(int j=i+1;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					 count++;
				}
			}
			System.out.println(s.charAt(i)+"-"+count);
		}
			
	

}

	

}
