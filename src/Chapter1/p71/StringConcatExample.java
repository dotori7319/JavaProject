package Chapter1.p71;

public class StringConcatExample {
    public static void main(String[] args){
        String str1="Java";
        String str2="JDK";

        String str3=str1+str2;
        String str4=str1+" "+str2;

        String str5="JDK" + 3 + 3.0;    //왼쪽부터 문자열 연결
        String str6=3+3.0+"JDK";        //숫자 덧셈 먼저

        System.out.println(str3);
        System.out.println(str4);
        System.out.println(str5);
        System.out.println(str6);
        System.out.println("%s %d".formatted(str1, 25));
    }
}
