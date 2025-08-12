package designpatterns.prototypeRegistry;

public class Student implements Prototype<Student> {
    private int id;
    private String name;
    private double psp;
    private String batchName;

    public Student(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPsp() {
        return psp;
    }

    public void setPsp(double psp) {
        this.psp = psp;
    }

    public String getBatchName() {
        return batchName;
    }

    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }

    @Override
    public Student clone() {
        Student cl = new Student();
        cl.id = this.id;
        cl.name = this.name;
        cl.psp = this.psp;
        cl.batchName = this.batchName;
        return cl;
    }
}
