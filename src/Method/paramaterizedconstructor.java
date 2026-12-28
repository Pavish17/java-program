package Method;
class Student1{
	int id;
	String name;
	Student1(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("ID: "+id+"\nName: "+name);
	}
	
}

public class paramaterizedconstructor {

	public static void main(String[] args) {
		Student1 s1=new Student1(101,"eee");
		Student1 s2=new Student1(102,"kgkg");
		Student1 s3=new Student1(103,"rrrr");
        s1.display();
        s2.display();
        s3.display();
	}

}
