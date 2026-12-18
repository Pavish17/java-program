package array;
import java.util.*;
public class averageofarray {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter size");
	int n= sc.nextInt();
	int arr[]=new int[n];
	for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();
		}
	int sum=0;
	int avg=0;
	   for(int i=0;i<n;i++) {
		  sum =sum+arr[i];
		  avg =sum/n;
	   }
	   System.out.print(""+avg);}
	
	
}
