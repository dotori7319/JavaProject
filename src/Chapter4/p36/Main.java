package Chapter4.p36;

public class Main {
    public static void main(String[] args){
        String ssn = "021224-1234567";

        String firstNum = ssn.substring(0,6);
        String secondeNum = ssn.substring(7);

        System.out.println("firstNum : "+firstNum);
        System.out.println("secondeNum : "+secondeNum);
    }
}
