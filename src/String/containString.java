package String;

public class containString {

	public static void main(String[] args) {
		 String s="hello";
		 
		// System.out.print(s.contains("e"));
		 char ch='w';
		 boolean found =false;
		 for(int i=0;i<s.length();i++) {
			 if(s.charAt(i)==ch) {
				 found =true;
				 break;}
			 
		 }
		 if(found) {
				 System.out.print("true");}
			 else {
				 System.out.print("no");
			 }
		 }

	}


