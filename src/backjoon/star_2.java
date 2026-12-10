package backjoon;
import java.util.Scanner;
public class star_2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();

            printSquare(n);
        }
        static void printSquare(int n){
            for(int i = 0; i < n; i++){
                for (int j = 1; j <= n -1 - i; j++) {
                    System.out.print(" ");
                }
                for(int j=0; j<=i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
