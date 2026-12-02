package Chapter1.p67;

import java.math.BigDecimal;
public class AccuracyExample {
    public static void main(String[] args){
        int apple = 1;
        int totalPieces = apple*10;
        int number = 7;
        int temp = totalPieces - number;
        System.out.println(temp/10.0);                        //방법1 정수로 계산하기

        BigDecimal piece = new BigDecimal("0.1");
        BigDecimal used = piece.multiply(BigDecimal.valueOf(number));
        System.out.println(BigDecimal.ONE.subtract(used));    //방법2
    }
}
