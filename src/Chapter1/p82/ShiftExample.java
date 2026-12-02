package Chapter1.p82;

public class ShiftExample {
    public static void main(String[] args) {
        System.out.println("1 << 3    = " + (1 << 3));
        System.out.println("-16 >> 2  = " + (-16 >> 2));
        System.out.println("-16 >>> 28 = " + (-16 >>> 28));
        System.out.println(Integer.toBinaryString(1 << 3));
    }
}
