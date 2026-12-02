package Chapter1.p61;

public class ArithmeticExample {
    public static void main(String[] args){
        byte a = 10;
        int b = 5;
        int c = 7;
        double d = 4.8;

        int result1 = a+b;      //byte + int = int
        double result2 = c+d;   //int + double = double

        byte result3 = (byte) (a+b);
        int result4 = (int) (c+d);

        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(result4);
    }
}
