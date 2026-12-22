package Strings;

public class string_builder {

	 public static void main(String[] args) {
	        StringBuilder sb = new StringBuilder("Hello");

	  
	        sb.append(" World")
	          .insert(5, ",")
	          .replace(7, 12, "Java");

	        System.out.println(sb.toString());

	}

}
