




package logic;





public class FizzBuzz {

    public static String fizzBuzz(int n) {

        // check if divisible by both 3 and 5.
        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        }

        // check if divisible by both 3.
        else if (n % 3 == 0) {
            return "Fizz";
        }

        // check if divisible by both 5.
        else if (n % 5 == 0) {
            return "Buzz";
        }

        // If not divisible by anything print the number as
        // it is.
        else {
            return String.valueOf(n);
        }
    }
}
