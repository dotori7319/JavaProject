package Chapter3.p94;

import Chapter3.p72.E;

public class ThrowsExample {
    public void exceptionMathod() throws Exception{
        throw new Exception();
    }
    public static void main(String[] args){
        ThrowsExample te = new ThrowsExample();
        try {
            te.exceptionMathod();
        } catch (Exception e){
            System.out.println(e);
        }
    }
}
