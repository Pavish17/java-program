package inheritance;
class animel{
	void eat(){
		System.out.println("animal is eatting");
	}
	
}
class dog extends animel {
	void bark() {
		System.out.println("dog is barking");
	}
}

public class singleinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dog d=new dog();
		d.eat();
		d.bark();

	}

}




//class Dad{
	//int money=2000;
//	void showMoney() {
//		System.out.println("Dad has Rs:"+money);
//	}
//}
//class Son extends Dad{
//	void useMoney() {
//		System.out.println("Son is using the money");
//	}
//}
//public class singleinheritance1 {
//	public static void main(String[] args) {
//		Son s=new Son();
//		s.showMoney();
//		s.useMoney();

	//}

//}
