public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
        System.out.println(); // extra blank line

        int[] numbers = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println("Sum = " + sum);

        System.out.println("Reversed = " + reverse("sample"));
    }

    private static String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }
}