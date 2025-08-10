class Student {
    String name;
    int rollNumber;
    double marks;
    int age;
    int phone_number;
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Marks       : " + marks);
        System.out.println("Age:"+age);
        System.out.println("Phone Number:"+phone_number);
    }
}
public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Abhishek";
        s1.rollNumber = 711724104;
        s1.marks = 95.5;
        s1.age=19;
        s1.phone_number = 900001334;
        s1.displayDetails();
    }
}
