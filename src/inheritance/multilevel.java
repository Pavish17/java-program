package inheritance;
class Animal1 {
	void eat() {
		System.out.println("Im Dog");
	}
}
class naai extends Animal{
	void bark() {
		System.out.println("My rules");
	}
}
class puppy2 extends naai{
	void pee2() {
		System.out.println("New world");
	}
}
public class multilevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		puppy p=new puppy();
		p.eat();
		p.bark();
	

	}

}
