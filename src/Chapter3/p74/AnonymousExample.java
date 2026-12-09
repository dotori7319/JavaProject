package Chapter3.p74;

public class AnonymousExample {
    public static void main(String[] args){
        Anonymous anonymous = new Anonymous();
        anonymous.feild.wake();
        anonymous.method1();
        anonymous.method2(new Person(){
            void study(){
                System.out.println("공부합니다.");
            }
            void wake(){
                System.out.println("8시에 일어납니다.");
                study();
            }
        });
    }
}
