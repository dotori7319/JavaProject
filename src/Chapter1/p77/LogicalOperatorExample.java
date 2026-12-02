package Chapter1.p77;

public class LogicalOperatorExample {
    public static void main(String[] args){
        int score = 85;
        boolean pass = score >= 60 && score <= 100;
        boolean grade = score >= 90 || score == 85;

        System.out.println("&& : "+ pass);
        System.out.println("|| : "+ grade);
        System.out.println("^ : "+ (true^true));
        System.out.println("! : "+ !pass);

        int n = 0;
        boolean r = (n != 0) && (10 / n > 1); //뒤쪽은 계산 안함
        System.out.println("&& : "+ pass);
    }
}
