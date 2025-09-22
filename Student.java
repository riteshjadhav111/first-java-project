public class Student {
    private String name;
    private int rollNo;
    private String course;

    public Student(String name, int rollNo, String course) {
        this.name = name;
        this.rollNo = rollNo;
        this.course = course;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String toString() {
        return rollNo + "," + name + "," + course;
    }

    public static Student fromString(String line) {
        String[] parts = line.split(",");
        return new Student(parts[1], Integer.parseInt(parts[0]), parts[2]);
    }
}
