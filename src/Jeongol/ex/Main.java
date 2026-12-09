package Jeongol.ex;

public class Main {
    public static void main(String[] args) {

        student[] students = {
                new student("1111111", "강윤서1"),
                new student("2222222", "강윤서2"),
                new student("3333333", "강윤서3")
        };

        for (int i = 0; i < students.length; i++) {
            System.out.println("학번: " + students[i].getStudentId());
            System.out.println("성명: " + students[i].getName());
            System.out.println("--------------------");
        }
    }
}
