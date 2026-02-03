class StudentEncap {
    private String name;
    private int marks;

    // Constructor
    StudentEncap(String name, int marks) {
        this.name = name;
        setMarks(marks);
    }

    void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks. Must be between 0 and 100");
        }
    }

    int getMarks() {
        return marks;
    }

    void display() {
        System.out.println("Name: " + name + ", Marks: " + marks);
    }

    public static void main(String[] args) {
        StudentEncap student = new StudentEncap("Alice", 85);
        student.display();
        student.setMarks(110); // invalid
        student.setMarks(95);
        student.display();
    }
}