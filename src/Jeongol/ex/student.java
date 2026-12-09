package Jeongol.ex;

public class student {
    private String studentId;  // 학번
    private String name;       // 성명

    public student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }
}