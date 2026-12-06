public class FizzBuzz {

    public static String convert(int number) {
        boolean isDivisibleBy3 = (number % 3 == 0);
        boolean isDivisibleBy5 = (number % 5 == 0);

        if (isDivisibleBy3 && isDivisibleBy5) {
            return "FizzBuzz";
        }
        if (isDivisibleBy3) {
            return "Fizz";
        }
        if (isDivisibleBy5) {
            return "Buzz";
        }
        return String.valueOf(number);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }

}