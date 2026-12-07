package Chapter2.p90;

public class Calculatot {
    int plus(int x, int y) {
        int result = x+y;
        return result;
    }
    double plus(double x, double y) {
        double result = x+y;
        return result;
    }
    public static void main(String[] args){
        Calculatot myCalc = new Calculatot();
        int res1 = myCalc.plus(5, 9);
        double res2 = myCalc.plus(10.5, 20.3);

        System.out.println(res1);
        System.out.println(res2);
    }
}
