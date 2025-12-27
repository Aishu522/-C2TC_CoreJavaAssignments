package CoreJavaAssignment;

class C3 {
    final void show() {
        System.out.println("C3");
    }
}

class D3 extends C3 {
    void display() {
        System.out.println("D3");
    }
}

public class Test_9 {
    public static void main(String[] args) {
        C3 obj = new D3();   // Upcasting
        obj.show();         // Calls final method from C3
    }
}
