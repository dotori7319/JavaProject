package Chapter2.p48;

public class ArrayExample {
    public static void main(String[] args) {
        int[] scores = {83, 90, 87, 40};

        for (int i = 0; i < scores.length; i++) {
            System.out.println("scores[0] : " + scores[i]);
            }

            int sum = 0;
            for (int i = 0; i < scores.length; i++) {
                sum += scores[i];
            }

            System.out.println("sum : " + sum);
        }
    }