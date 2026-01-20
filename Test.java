public class Test {
    public static void main(String[] args) {
        int sum = 0; // Declare and initialize an integer variable
        int n = 5;   // The upper limit for the sum

        // Loop from 1 to n (inclusive)
        for (int i = 1; i <= n; i++) {
            sum += i; // Add the current number to the sum
        }

        // Print the final result
        System.out.println("The sum of numbers from 1 to " + n + " is: " + sum);
    }
}
