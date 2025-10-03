class Student {
    String name;
    int age;

    public Student() {// Default constructor
        name = "ABC";
        age = 8;
    }
    public Student(String n, int a) {// Parameterized constructor
        name = n;
        age = a;
    }
    Student(Student s) {// Copy constructor
        this.name = s.name;
        this.age = s.age;
    }
    void display() {
        System.out.println("Name : " + name + ", Age : " + age);
    }
}

public class question35 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("AYUSH", 19);
        Student s3 = new Student(s2);
        s1.display();
        s2.display();
        s3.display();
    }
}