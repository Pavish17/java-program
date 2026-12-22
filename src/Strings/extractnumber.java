package Strings;

import java.util.regex.*;

public class extractnumber {

	public static void main(String[] args) {
		String s =" my mobile number is 9361056094 ";
		Pattern p =  Pattern.compile("[0-9]+");
		Matcher m=p.matcher(s);
		if(m.find()) {
			System.out.print("numbers:"+m.group());
		}
		

	}

}
