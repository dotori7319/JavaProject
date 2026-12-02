package Chapter1.p74;

public class CompareOperatorExample {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 10;
        System.out.println("result1 : " + (num1 == num2));
        System.out.println("result2 : " + (num1 != num2));
        System.out.println("result3 : " + (num1 <= num2));

        char char1 = 'A';
        char char2 = 'B';
        System.out.println("result4 : " + (char1 < char2));

        String s1 = new String("Java");
        String s2 = "Java";
        System.out.println("result5 : " + (s1 == s2));
        System.out.println("result6 : " + s1.equals(s2));
    }
}