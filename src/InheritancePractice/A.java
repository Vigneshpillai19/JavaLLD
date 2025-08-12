package InheritancePractice;

public class A {
    int param_1;
    int param_2;

    public int d1 = 10;
    public int d2 = 40;

    public A(int p1, int p2){
        this.param_1 = p1;
        this.param_2 = p2;
    }

    public static void check(){
        System.out.println("Static From A");
    }

}
