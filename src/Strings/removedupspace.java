package Strings;

public class removedupspace {

	public static void main(String[] args) {
		String s= "hello             world                   huh!!";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch==' '&&i>0&&s.charAt(i-1)==' ') {
				continue;
			}
		System.out.print(ch);}

	}

}
