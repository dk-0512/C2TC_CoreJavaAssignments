package activitycode;
class A{
	void display(){
		System.out.println("a is alpha");
	}
}
class B extends A{
	void display(){
		System.out.println("b is beta ");
	}
}
public class Code2 {

	public static void main(String[] args) {
		A obj=new B();
		obj.display();

	}

}
