package operater;

public class Operater2 {
    public static void main(String[] args) {

        //문자열과 문자열 더하기
        String results = "hello " + "world";
        System.out.println(results);

        //문자열과 문자열 더하기2
        String s1 = "string1";
        String s2 = "string2";
        String results2 = s1 + s2;
        System.out.println(results2);

        //문자열과 숫자 더하기1
        String results3 = "a + b = " + 10;
        System.out.println(results3);

        //문자열과 숫자 더하기2
        int num = 20;
        String str = "a + b = ";
        String results4 = str + num;
        System.out.println(results4);
    }
}
