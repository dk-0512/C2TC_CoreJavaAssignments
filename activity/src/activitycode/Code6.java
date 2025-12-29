package activitycode;
class Student{
	void show() {
		System.out.println("hello");
	}
	
	}
class Person extends Student{
	void display() {
		System.out.println("hi");
	}
}
public class Code6 {

	public static void main(String[] args) {
		Student s1=new Student();
		Person p1=new Person();
        s1.show();
        p1.display();
	}

}
