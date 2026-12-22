package Strings;
import java.util.Arrays;
import java.util.regex.*;
public class anagram {

	public static void main(String[] args) {
		String s1="earth";
		String s2="heart";
		
		char a[]=s1.toCharArray();
		char b[]=s2.toCharArray();
		 Arrays.sort(a);
		 Arrays.sort(b);
         if(Arrays.equals(a,b)) {
        	 System.out.print("yes");
        	 
         }else {
        	 System.out.print("no");
         }
	}

}
