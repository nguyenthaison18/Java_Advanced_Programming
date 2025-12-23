public class Static_Method {

    public static void main(String[] args) {

        // goi static method
        Student.change();

        // tao doi tuong
        Student s1 = new Student(111, "Hoang");
        Student s2 = new Student(222, "Khanh");
        Student s3 = new Student(333, "Nam");

        // hien thi
        s1.display();
        s2.display();
        s3.display();
    }
}

class Student {
    private int rollno;
    private String name;
    private static String college = "BBDIT";

    // constructor
    Student(int r, String n) {
        rollno = r;
        name = n;
    }

    // static method
    static void change() {
        college = "CODEGYM";
    }

    // instance method
    void display() {
        System.out.println(rollno + " " + name + " " + college);
    }
}
