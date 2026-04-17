package app;

public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        logger1.log("'main' method is running");

        test();

        Logger logger2 = Logger.getInstance();
        System.out.printf("logger1 == logger2: %b%n", logger1 == logger2);
    }

    private static void test() {
        Logger.getInstance().log("'test' method is running");
    }
}
