package method.ex;

public class MethodEx2Ref {

    public static void main(String[] args) {
        String message = "Hello, world!";

        printMesssage("Hello, world", 3);
        printMesssage("java", 5);
        printMesssage("hi", 7);


    }

    public static void printMesssage(String message, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(message);
        }
    }
}
