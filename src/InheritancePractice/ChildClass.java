package InheritancePractice;

public class ChildClass extends ParentClass{
    int c;


    public ChildClass(){
        super();
        this.c = 30;
        this.a = 50;
    }


    @Override
    public void normalMethod(){
        System.out.println("Normal Method from Child Class.");
    }
}
