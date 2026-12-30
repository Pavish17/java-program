package inheritance;
class mirugam{
	void vaal() {
		System.out.println("Na tha ipo ooroda topuh");
	}
}
class naaiii extends mirugam{
	void kaaval() {
		System.out.println("na veliya setha nee!!");
	}
}
class poonai extends mirugam{
	void atitudeking() {
		System.out.println("En kaal la vilu da");
	}
}

public class heirarchal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		naaiii n=new naaiii();
		poonai p=new poonai();
		p.vaal();
		n.kaaval();
		p.atitudeking();

	}

}
