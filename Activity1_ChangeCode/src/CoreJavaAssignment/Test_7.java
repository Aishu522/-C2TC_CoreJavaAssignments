package CoreJavaAssignment;

import java.util.Scanner;

class C1 {}
class D1 extends C1 {}

public class Test_7 {
    public static void main(String[] args) {

        C1 obj = new D1();   
        C1 b = obj;        
        System.out.println("Casting successful");

        Scanner sc = new Scanner(System.in);
        String n = sc.nextLine();
        System.out.println("Input: " + n);
    }
}
