package activitycode;
class Tail {
    void display() {
        System.out.println("tail is one side of coin");
    }
}

class Head extends Tail {
    void show() {
        System.out.println("head is another side of coin");
    }
}

public class Code5 {
    public static void main(String[] args) {
        Tail t = new Tail();   // create object of Tail
        Head h = new Head();   // create object of Head

        t.display();           // prints "one side of coin"
        h.show();              // prints "another side of coin"
    }
}
