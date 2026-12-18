package array;
import java.util.*;
public class productofarray {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter size");
	int n= sc.nextInt();
	int arr[]=new int[n];
	for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();
		}
	int pro=1;
	
	   for(int i=0;i<n;i++) {
		 pro=pro*arr[i];
	   }
	   System.out.print(""+pro);}
	
	
}
