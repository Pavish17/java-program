package Method;
class Student2{
	String name;
	int id,marks;
	Student2(){
		id=0;
		name="unknown";
		marks=100;
	}
	Student2(int i,String s){
		id=i;
		name=s;
		marks=100;
	}
	Student2(int i,int j,String s){
		id=i;
		name=s;
		marks=j;
	}
	void display() {
		System.out.println("ID: "+id+"\nName: "+name+"\nMarks: "+marks);
	}
}
public class constructoroverloading {

	public static void main(String[] args) {
		Student2 s1=new Student2();
		Student2 s2=new Student2(01,"AAAA");
		Student2 s3=new Student2(02,100,"BBBB");
		s1.display();
		s2.display();
		s3.display();
		

	}

}
