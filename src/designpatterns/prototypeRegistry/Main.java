package designpatterns.prototypeRegistry;

public class Main {
    public static void main(String[] args) {
        Student originalObj = null;

        Student copy = originalObj.clone();
        copy.setName("Some Unique Value");

        StudentRegistry registry = new StudentRegistry();

        Student aprBatch = new Student();
        aprBatch.setBatchName("April 2024 Batch");

        registry.add("APR_2024", aprBatch);

    }
}
