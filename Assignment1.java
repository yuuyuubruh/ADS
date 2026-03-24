public class Assignment1 {

    public static void main(String[] args) {
        System.out.println("--- Assignment 1 Tests ---");

        System.out.print("Task 1 (1 to 5): ");
        print1ToN(5);
        System.out.println();

        int[] sampleArray = {3, 5, 2, 7};
        System.out.println("Task 11 (Sum of {3,5,2,7}): " + sumArray(sampleArray, sampleArray.length));

        System.out.println("Task 10 (level): " + (isPalindrome("level") ? "Palindrome" : "Not palindrome"));
        System.out.println("--------------------------");
    }

    // Task 1: Print from 1 to n
    public static void print1ToN(int n) {
        if (n <= 0) return;
        print1ToN(n - 1);
        System.out.print(n + " ");
    }

    // Task 2: Print from n to 1
    public static void printNTo1(int n) {
        if (n <= 0) return;
        System.out.print(n + " ");
        printNTo1(n - 1);
    }

    // Task 3: Sum of first n natural numbers
    public static int sumNatural(int n) {
        if (n <= 0) return 0;
        return n + sumNatural(n - 1);
    }

    // Task 4: Factorial n!
    public static long getFactorial(int n) {
        if (n <= 1) return 1;
        return n * getFactorial(n - 1);
    }

    // Task 5: Power a^b
    public static int getPower(int a, int b) {
        if (b == 0) return 1;
        return a * getPower(a, b - 1);
    }

    // Task 6: Sum of digits
    public static int sumDigits(int n) {
        if (n == 0) return 0;
        return (n % 10) + sumDigits(n / 10);
    }

    // Task 7: Count digits
    public static int countDigits(int n) {
        if (n < 10) return 1;
        return 1 + countDigits(n / 10);
    }

    // Task 8: Reverse a number
    public static void reversePrint(int n) {
        System.out.print(n % 10);
        if (n >= 10) reversePrint(n / 10);
    }

    // Task 9: Fibonacci number
    public static int fibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Task 10: Palindrome check
    public static boolean isPalindrome(String s) {
        if (s.length() <= 1) return true;
        if (s.charAt(0) != s.charAt(s.length() - 1)) return false;
        return isPalindrome(s.substring(1, s.length() - 1));
    }

    // Task 11: Sum of elements in array
    public static int sumArray(int[] arr, int n) {
        if (n <= 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // Task 12: Max element in array
    public static int findMax(int[] arr, int n) {
        if (n == 1) return arr[0];
        int m = findMax(arr, n - 1);
        return (arr[n - 1] > m) ? arr[n - 1] : m;
    }

    // Task 13: Count occurrences
    public static int countValue(int[] arr, int n, int target) {
        if (n <= 0) return 0;
        int found = (arr[n - 1] == target) ? 1 : 0;
        return found + countValue(arr, n - 1, target);
    }

    // Task 14: Linear search
    public static boolean linearSearch(int[] arr, int n, int target) {
        if (n <= 0) return false;
        if (arr[n - 1] == target) return true;
        return linearSearch(arr, n - 1, target);
    }

    // Task 15: Check if sorted
    public static boolean isSorted(int[] arr, int n) {
        if (n <= 1) return true;
        if (arr[n - 2] > arr[n - 1]) return false;
        return isSorted(arr, n - 1);
    }

    // Task 16: Binary search
    public static int binarySearch(int[] arr, int target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] > target) return binarySearch(arr, target, low, mid - 1);
        return binarySearch(arr, target, mid + 1, high);
    }
}