package CoreJavaAssignment;

class C2 {
    void show(int a) {
        System.out.println("A value: " + a);
    }
}

class D2 extends C2 {
    @Override
    void show(int a) {
        System.out.println("B value: " + a);
    }
}

public class Test_8 {
    public static void main(String[] args) {
        C2 obj = new D2();   // Upcasting
        obj.show(10);       // Passing value
    }
}
