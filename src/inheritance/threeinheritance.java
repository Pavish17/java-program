package inheritance;


class Person{
	String name;
	int age;
	Person(String name,int age){
		this.name=name;
		this.age=age;
		System.out.println("Person constrctor called");
	}
}
class Employee extends Person{
	int employeeId;
	double salary;
	Employee(String name,int age,int empolyeeId,double salary){
		super(name,age);
		this.employeeId=employeeId;
		this.salary=salary;
		System.out.println("Employee constrctor called");
	}
}
class Manager extends Employee {
	String department;
	Manager(String name,int age,int employeeId,double salary,String department){
		super(name,age,employeeId,salary);
		this.department=department;
		System.out.println("Manager constrctor called");
	}
	void display() {
		System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
	}
}

public class threeinheritance {
	public static void main(String[] args) {
		Manager m=new Manager("Pavithra",24,967,40000,"IT");
		m.display();

	}

}}
