package activitycode;

class C3 {
    final void show() {   // final means cannot be overridden
        C3 obj = new D3();   
        System.out.println("C3");
    }
}

class D3 extends C3 {
    D3() {   // constructor
        C3 obj = new C3(); 
        System.out.println("D3");
    }
}

public class Code9 {
    public static void main(String[] args) {
        C3 obj1 = new C3();
        obj1.show();   // prints "C3"

        D3 obj2 = new D3();   // prints "D3"
        obj2.show();          // prints "C3" (inherited final method)
    }
}