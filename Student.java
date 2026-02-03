class Student {
    String name;
    int age;
    int marks;

    // Constructor
    Student(String name, int age, int marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Alice", 20, 85);
        Student s2 = new Student("Bob", 22, 90);

        System.out.println("Student 1:");
        s1.displayDetails();
        System.out.println();
        System.out.println("Student 2:");
        s2.displayDetails();
    }
}