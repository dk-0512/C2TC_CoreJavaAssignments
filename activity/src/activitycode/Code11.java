package activitycode;

class E2 {
    private int x = 5;   // parent variable

    // Getter method to access private variable
    public int getX() {
        return x;
    }
}

class F2 extends E2 {
    int x = 15;   // child variable

    void print() {
        // print child variable
        System.out.println("Child x: " + x);

        // print parent variable using getter
        System.out.println("Parent x: " + getX());
    }
}

public class Code11 {
    public static void main(String[] args) {
        F2 obj = new F2();
        obj.print();
    }
}