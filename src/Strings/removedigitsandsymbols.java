package Strings;

import java.util.regex.*;

public class removedigitsandsymbols {

	public static void main(String[] args) {
	 String s="12345wertyu!@#$";
	 Pattern p=Pattern.compile("[a-zA-Z]+");
	 Matcher m=p.matcher(s);
	 if(m.find()) {
		 System.out.print(""+m.group());
	 }
	 

	}

}
