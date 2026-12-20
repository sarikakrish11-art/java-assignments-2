
class Student {
    int rollNo;
    String name;
    int age;

    void display() {
        System.out.println("Student Details");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Student s = new Student();

        s.rollNo = 101;
        s.name = "Sarika";
        s.age = 20;

        s.display();
    }
}
