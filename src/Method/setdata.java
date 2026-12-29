package Method;
class Student3{
	private int rollno;
	private String name;
	public void setData(int i,String n) {
		rollno=i;
		name=n;
	}
	public void display() {
		System.out.println("rollno:"+rollno);
		System.out.println("name:"+name);
	}
}
public class setdata {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student3 s=new Student3();
		s.setData(1,"eeee");
		s.display();

	}

}
