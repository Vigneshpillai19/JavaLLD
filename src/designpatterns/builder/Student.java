package designpatterns.builder;

public class Student {
    private int id;
    private String name;
    private int age;
    private float psp;
    private int gradYear;
    private String phoneNumber;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public float getPsp() {
        return psp;
    }

    public int getGradYear() {
        return gradYear;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    private Student(Builder builder){
        this.id = builder.id;
        this.name = builder.name;
        this.age = builder.age;
        this.psp = builder.psp;
        this.gradYear = builder.gradYear;
        this.phoneNumber = builder.phoneNumber;
    }

    public static Builder builder(){
        return new Builder();
    }

    static class Builder {
        private int id;
        private String name;
        private int age;
        private float psp;
        private int gradYear;
        private String phoneNumber;

        public Builder(){}

        public Builder id(int id){
            this.id = id;
            return this;
        }

        public Builder name(String name){
            this.name = name;
            return this;
        }

        public Builder age(int age){
            this.age = age;
            return this;
        }

        public Builder psp(float psp){
            this.psp = psp;
            return this;
        }

        public Builder gradYear(int gradYear){
            this.gradYear = gradYear;
            return this;
        }

        public Builder phoneNumber(String phoneNumber){
            this.phoneNumber = phoneNumber;
            return this;
        }

        private void validate(){
            if(this.age<18){
                throw new InvalidAgeException("Not a Valid Age");
            }
        }

        Student build(){
            this.validate();
            return new Student(this);
        }
    }
}
