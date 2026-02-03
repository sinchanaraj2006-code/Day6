class College {
    String collegeName;
    String location;

    // Constructor
    College(String collegeName, String location) {
        this.collegeName = collegeName;
        this.location = location;
    }

    void printDetails() {
        System.out.println("College Name: " + collegeName);
        System.out.println("Location: " + location);
    }

    public static void main(String[] args) {
        College c1 = new College("Harvard", "Cambridge");
        College c2 = new College("MIT", "Cambridge");
        College c3 = new College("Stanford", "Stanford");

        c1.printDetails();
        System.out.println();
        c2.printDetails();
        System.out.println();
        c3.printDetails();
    }
}