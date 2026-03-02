class Student {
    String name;
    int age;
    String grade;

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name = "John";
        s1.age = 20;
        s1.grade = "A";

        s1.displayDetails();
    }
}