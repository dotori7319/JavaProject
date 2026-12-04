package Jeongol;

import java.util.Scanner;

public class jangnan {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        int cm = sc.nextInt();
        double yd=91.44;
        double in=2.54;

        System.out.printf("%.1fyd\n", cm/yd);
        System.out.printf("%.1fin\n", cm/in);
    }
}
