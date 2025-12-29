package activitycode;
class C2 {
    void show(int a) {
        System.out.println("C2 show: " + a);
    }
}

class D2 extends C2 {
    @Override
    void show(int a) {
        System.out.println("D2 show: " + a);
    }
}

public class Code8 {
    public static void main(String[] args) {
        C2 obj = new D2();   // upcasting: parent reference, child object
        int a = 10;          // define 'a'
        obj.show(a);         // calls overridden method in D2
    }
}