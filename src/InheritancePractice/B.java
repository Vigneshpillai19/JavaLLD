package InheritancePractice;

public class B extends A {
    int param_3;

    public int d1 = 50;

    public int d3 = 100;

    public B(int p3){
        super(10, 20);
        this.param_3 = p3;
    }

    public static void check(){
        System.out.println("Static from B");
    }

    public static void myStaticFunction(){
        System.out.println("Static Function from B and not in A");
    }
}
