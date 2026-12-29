package Method;

class Student5{
	int rollNo;
	String name;
	static String college="Kite";
	Student5(int rollNo,String name){
		 this.rollNo=rollNo;
		 this.name=name;
	 }
	 void display() {
		 System.out.println(rollNo);
		 System.out.println(name);
		 System.out.println(college);
	 }
}
public class Static {

	public static void main(String[] args) {
		Student5 s1=new Student5(2,"Priya");
		Student5 s2=new Student5(3,"Abi");
		s1.display();
		s2.display();

	}

}
