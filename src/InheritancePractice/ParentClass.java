package InheritancePractice;

public class ParentClass {
    int a;
    final int b;

    public ParentClass(){
        this.a = 10;
        this.b = 20;
    }

    public void normalMethod(){
        System.out.println("Normal Method from Parent Class.");
    }

    public final void finalMethod(){
        System.out.println("Final Method from Parent Class.");
    }
}
