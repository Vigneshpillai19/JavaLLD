package InheritancePractice;

public class C extends B {
    int param_4;

    public C(){
        super(30);
        this.param_4 = 40;
    }

    @Override
    public String toString(){
        return this.param_1 + ", " + this.param_2 + ", " + this.param_3 + ", " + this.param_4;
    }
}
