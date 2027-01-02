package Strings;
import java.util.*;
public class removespechar {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        String result = str.replaceAll("[^a-zA-Z0-9]", "");

	        System.out.println("String after removing special characters: " + result);

	        sc.close();

	}
}
