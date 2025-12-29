package activitycode;

class Code3 {
    int x;   // instance variable
    int y;   // instance variable

    // Constructor initializes the instance variable 'x'
    Code3(int x) {
        this.x = 10;   // 'this.x' refers to the instance variable
    }

    void display() {
        System.out.println(x);
    }

    public static void main(String[] args) {
        Code3 t = new Code3(10);
        t.display();  
    }
}