package array;

import java.util.Scanner;

public class countevenodd {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Element:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		int count1=0;
		int count2=0;
		for(int i=0;i<n;i++) {
			if(arr[i]%2==0) {
				count1++;
			}else {
				count2++;
			}
		}System.out.print("even:"+count1); System.out.print("odd:"+count2);
		
	}

}
