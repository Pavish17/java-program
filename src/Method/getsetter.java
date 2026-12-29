package Method;
class Student4 {
    private int age;
    public void setAge(int age) {

        this.age = age;
    }
    public int getAge() {
       return age;
    }
}
public class getsetter {

    public static void main(String[] args) {
        Student4 s = new Student4();
         s.setAge(24);
        System.out.println(s.getAge());
    }


}
