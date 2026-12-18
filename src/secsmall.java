package array;
import java.util.*;
public class secsmall {
	public static int max(int arr[],int n) {
		int max = arr[0];
		int sec=Integer.MAX_VALUE;
		for(int i=0;i<n;i++) {
			if(arr[i]<max) {
				sec=max;
				max=arr[i];
			}else if(arr[i]<sec&&arr[i]!=max) {
				sec =arr[i];
			}
		}
		
			
				
			
			
              
		
return sec;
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
