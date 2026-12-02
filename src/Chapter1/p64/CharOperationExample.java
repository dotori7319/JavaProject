package Chapter1.p64;

public class CharOperationExample {
    public static void main(String[] args) {
        char c1 = 'a' + 1;            // 리터럴끼리 계산
        char c2 = 'A';
        char c3 = (char) (c2 + 1);    // c2 + 1은 int

        System.out.println("c1 : " + c1);
        System.out.println("c2 : " + c2);
        System.out.println("c3 : " + c3);
    }
}
