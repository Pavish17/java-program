package inheritance;
class person{
	String name;
	int age;
	person(String name,int age){
		this.name=name;
		this.age=age;
	}
}
class employee extends person{
	int empid;
	double salary;
	
	employee(String name,int age,int empid,double salary){
		super(name,age);
		this.empid=empid;
		this.salary=salary;
	}
}
class manager extends employee{
	 String dept;
	 manager(String name,int age,int empid,double salary,String dept){
		 super(name,age,empid,salary);
		 this.dept=dept;
	 }
	 void display() {
		 System.out.println("Name:"+name);
		 System.out.println("Age:"+age);
		 System.out.println("Employee ID:"+empid);
		 System.out.println("Salary:"+salary);
		 System.out.println("Department:"+dept);
	 }
}


public class realtimeinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		manager m=new manager("pavish",20,1001,50000,"IT");
		m.display();
              
	}

}
