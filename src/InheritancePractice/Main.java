package InheritancePractice;

public class Main {
    public static void main(String[] args) {
        A obj_A = new B(30);
        B obj_B = new B(40);

        /*obj_A.check();
        obj_B.check();*/

        System.out.println("D1: " + obj_A.d1 + ", D2: " + obj_A.d2);
        System.out.println("D1: " + obj_B.d1 + ", D2: " + obj_B.d2 + ", D3: " + obj_B.d3);

        ParentClass cc = new ChildClass();
        System.out.println("Child Class Values: ");
        System.out.println("A: " + cc.a + ", B: " + cc.b /*+ ", C: " + cc.c*/);
        cc.normalMethod();
        cc.finalMethod();
    }
}
