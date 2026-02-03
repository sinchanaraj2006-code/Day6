class StudentConstructor {
    String name;
    int age;

    // Default constructor
    StudentConstructor() {
        this.name = "Unknown";
        this.age = 0;
    }

    // Constructor with name
    StudentConstructor(String name) {
        this.name = name;
        this.age = 0;
    }

    // Constructor with name and age
    StudentConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        StudentConstructor s1 = new StudentConstructor();
        StudentConstructor s2 = new StudentConstructor("Alice");
        StudentConstructor s3 = new StudentConstructor("Bob", 20);

        s1.display();
        s2.display();
        s3.display();
    }
}