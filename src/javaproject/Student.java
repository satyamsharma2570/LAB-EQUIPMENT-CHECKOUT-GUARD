package javaproject;

public class Student {

    private int studentId;
    private String studentName;
    private String rollNumber;

    public Student(int studentId, String studentName,
            String rollNumber) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.rollNumber = rollNumber;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getRollNumber() {
        return rollNumber;
    }
}
