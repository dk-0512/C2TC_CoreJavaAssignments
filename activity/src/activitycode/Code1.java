package activitycode;

class a{
	void show() {
		System.out.println("a");
	}
}
class b extends a{
	void show() {
		System.out.println("b");
	}
}

public class Code1 {
 public static void main(String[]args) {
	 a obj=new b();//upcasting type
	 obj.show();
 }
}
