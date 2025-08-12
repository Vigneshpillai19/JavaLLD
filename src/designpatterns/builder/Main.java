package designpatterns.builder;

public class Main {
    public static void main(String[] args) {
        Student studentObj = Student.builder()
                                .id(1)
                                .name("Krishna")
                                .age(25)
                                .psp(65.1f)
                                .gradYear(2021)
                                .phoneNumber("+91-9876543210")
                                .build();
    }
}
