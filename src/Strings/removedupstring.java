package Strings;

public class removedupstring {

	public static void main(String[] args) {
		String s="programm";
		String og="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(og.indexOf(ch)==-1){
				og = og+ch;
				
			}
		}System.out.print(""+og);
		

	}

}
