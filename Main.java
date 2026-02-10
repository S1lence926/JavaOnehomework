public class Main {

    // 1
    public static void sayHello() {
        System.out.println("Hello, Java!");
    }

    // 2
    public static void printNumber(int num) {
        System.out.println(num);
    }

    // 3
    public static int sum(int a, int b) {
        return a + b;
    }

    // 4
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    // 5
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // 6
    public static int getLength(String text) {
        return text.length();
    }

    // 7
    public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // 8
    public static String reverse(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return reversed;
    }

    // 9
    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

//10
    public static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    public static int square(int number) {
        return number * number;
    }

    public static void main(String[] args) {

        sayHello();

        printNumber(5);

        System.out.println("Sum: " + sum(2, 3));

        System.out.println("Is 4 even? " + isEven(4));

        System.out.println("Max: " + max(10, 20));

        System.out.println("Length: " + getLength("Java"));

        System.out.println("Factorial: " + factorial(5));

        System.out.println("Reverse: " + reverse("java"));

        int[] numbers = {1, 2, 3, 4};
        System.out.println("Array Sum: " + sumArray(numbers));

        greet("Vova");

        System.out.println("Square: " + square(6));
    }
}
