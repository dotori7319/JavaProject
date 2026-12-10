package Jeongol.star;

import java.util.Scanner;
public class startrio_1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (m==1 && n<=100){
            for (int i=1; i<n+1; i++){
                for (int j=1; j<=i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        } else if (m==2 && n<=100){
            for(int i = 0; i < n; i++){
                for (int j = 1; j <= n - i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } else if (m==3 && n<=100){
            for(int i = 0; i < n; i++){
                for (int j = 0; j<=n-i-1; j++) {
                    System.out.print(" ");
                }
                for(int j=1; j<=n*2+1; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        } else if (m==4 && n<=100){
            for(int i = 0; i < n; i++){
                for (int j = 0; j<i; j++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= n*2-i*2-1; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }else {
            System.out.println("INPUT ERROR!");
        }
    }
}
