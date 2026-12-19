package array;
import  java.util.*;
public class sumof2darray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
          System.out.print("enter row:");
          int r=sc.nextInt();
          System.out.print("enter column:");
          int c=sc.nextInt();
          int A[][]=new int[r][c];
          int B[][]= new int[r][c];
          for(int i=0;i<r;i++) {
        	  for(int j=0;j<c;j++) {
        		  A[i][j]=sc.nextInt();
        	  }
        	 
          }
          
          for(int i=0;i<r;i++) {
        	  for(int j=0;j<c;j++) {
        		  System.out.print(A[i][j]+" ");
        	  }System.out.println();
          }
          
          for(int i=0;i<r;i++) {
        	  for(int j=0;j<c;j++) {
        		  B[i][j]=sc.nextInt();
        	  }
        	 
          }
          for(int i=0;i<r;i++) {
        	  for(int j=0;j<c;j++) {
        		  System.out.print(B[i][j]+" ");
        	  }System.out.println();
          }
          System.out.println("Addition:");
          for(int i=0;i<r;i++) {
        	  for( int j=0;j<c;j++) {
        		  A[i][j]=A[i][j]+B[i][j];
        		  System.out.print(A[i][j]+" ");
        	  } System.out.println();
          }
        	  
          
          
          
	}

}
