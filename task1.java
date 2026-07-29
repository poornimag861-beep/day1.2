class Student {
    private int studentId;
    private String studentName;
    private String course;
    private int marks;

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks!");
        }
    }

    public int getMarks() {
        return marks;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + studentName);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
    }
}

public class task1 {
    public static void main(String[] args) {
        Student s = new Student();

        s.setStudentId(101);
        s.setStudentName("Rahul");
        s.setCourse("Java");
        s.setMarks(85);

        s.displayDetails();
    }
}