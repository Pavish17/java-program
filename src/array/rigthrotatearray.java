package array;

public class rigthrotatearray {

	
		public static void main(String[] args) {
			int arr[]= {1,2,3,4,5};
			int k=1;
			for(int r=0;r<k;r++) {
				int frt=arr[0];
				for(int i=0;i<arr.length-1;i++) {
					arr[i]=arr[i+	1];
				}
				arr[arr.length-1]=frt;
			}
			for(int i=0;i<arr.length;i++) {
				System.out.print(arr[i]+" ");
			}

			}

	}


