package array;
import java.util.*;
public class maxiarray {
	public static int max(int arr[],int n) {
		int max = arr[0];
		for(int i=0;i<n;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			
              
		}
return max;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.print("Enter size:");
		 int n = sc.nextInt();
		 int arr[] = new int[n];
		 System.out.print("Enter element:");
		
		 for(int i=0;i<n;i++) {
			 arr[i]=sc.nextInt();
		 }
		 
		 int x = max(arr,n);
		 
		 System.out.print("maxii:"+x);

	}

}
