package CoreJavaAssignment;

class Test_3 {
    int x;
    int y;

    Test_3(int x) {
        this.x = 10;   // Assigns value to instance variable
    }

    void display() {
        System.out.println(x);
    }

    public static void main(String[] args) {
        Test_3 obj = new Test_3(5);
        obj.display();
    }
}
