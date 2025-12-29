package activitycode;

class E1 {
    E1(int x) {
        System.out.println("E1: " + x);
    }
}

class F1 extends E1 {
    F1() {
        super(10);   // calls E1's constructor with value 10
        System.out.println("F1 constructor");
    }
}

public class Code10 {
    public static void main(String[] args) {
        F1 obj = new F1();   // creates F1 object
    }
}