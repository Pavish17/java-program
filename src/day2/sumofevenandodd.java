package day2;

public class sumofevenandodd {

	public static void main(String[] args) {
		int  n=10;
		int even=0;
		int odd=0;
		for(int i=1;i<=n;i++)
		if(i%2==0) {
			even+=i;
		}else {
			odd+=i;
		}
		System.out.println(even);
        System.out.println(odd);
	}

}
