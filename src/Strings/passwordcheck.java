package Strings;
import java.util.*;
public class passwordcheck {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password=sc.nextLine();
        String regex="^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%&*!]).{8,}$";

        if (password.matches(regex)) {
            System.out.println("Valid Password");
        } else {
            System.out.println("Invalid Password");
        }

        sc.close();


}}
