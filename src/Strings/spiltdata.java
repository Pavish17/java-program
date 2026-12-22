package Strings;
import java.util.regex.*;
import java.util.Scanner;

public class spiltdata {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str1 = sc.nextLine();
        Pattern p=Pattern.compile("[0-9]+");
        Matcher m=p.matcher(str1);
        if(m.find()) {
        	System.out.println("Number Found : "+m.group());
        }
	}

}
