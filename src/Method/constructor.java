package Method;
class Student{
	int id;
	String name;
	Student(){
		id=999;
		name="EEEEEEEE";
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}

public class constructor {

	public static void main(String[] args) {
		Student s1=new Student();
		s1.display();

	}

}
