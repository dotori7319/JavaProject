package Chapter4.p33;

public class Main {
    public static void main(String[] args){
        String ssn = "자바 프로그래밍";

        int location = ssn.indexOf("프로그래밍");
        System.out.println("location : "+location);

        if(ssn.indexOf("자바")!=-1){
            System.out.println("자바와 관련이 있습니다.");
        } else {
            System.out.println("자바와 관련이 없습니다.");
        }
    }
}