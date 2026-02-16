import java.util.*;

public class ArrayOperations {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int choice;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Find Missing Number");
            System.out.println("2. Find Largest and Smallest");
            System.out.println("3. Reverse Array");
            System.out.println("4. Find Duplicate Element");
            System.out.println("5. Check Palindrome");
            System.out.println("6. Move Zeros to End");
            System.out.println("7. Find Kth Largest Element");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1 -> missingNumber(a, n);
                case 2 -> minMax(a, n);
                case 3 -> reverse(a);
                case 4 -> duplicate(a);
                case 5 -> palindrome(a);
                case 6 -> moveZero(a);
                case 7 -> kthLargest(a);
            }

        } while (choice != 8);
    }

    // 1️⃣ Missing Number
    static void missingNumber(int[] a, int n) {
        int sum = (n + 1) * (n + 2) / 2;
        int actual = 0;

        for (int x : a)
            actual += x;

        System.out.println("Missing number = " + (sum - actual));
    }

    // 2️⃣ Min & Max
    static void minMax(int[] a, int n) {
        int min = a[0], max = a[0];

        for (int i = 1; i < n; i++) {
            if (a[i] < min) min = a[i];
            if (a[i] > max) max = a[i];
        }

        System.out.println("Smallest = " + min);
        System.out.println("Largest = " + max);
    }

    // 3️⃣ Reverse
    static void reverse(int[] a) {
        int n = a.length;

        for (int i = 0; i < n / 2; i++) {
            int temp = a[i];
            a[i] = a[n - i - 1];
            a[n - i - 1] = temp;
        }

        System.out.println("Reversed Array: " + Arrays.toString(a));
    }

    // 4️⃣ Duplicate
    static void duplicate(int[] a) {
        boolean found = false;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    System.out.println("Duplicate element = " + a[i]);
                    found = true;
                    return;
                }
            }
        }

        if (!found)
            System.out.println("No duplicate element");
    }

    // 5️⃣ Palindrome
    static void palindrome(int[] a) {
        int n = a.length;
        boolean isPal = true;

        for (int i = 0; i < n / 2; i++) {
            if (a[i] != a[n - i - 1]) {
                isPal = false;
                break;
            }
        }

        if (isPal)
            System.out.println("Palindrome Array");
        else
            System.out.println("Not a Palindrome");
    }

    // 6️⃣ Move Zeros
    static void moveZero(int[] a) {
        int[] temp = new int[a.length];
        int k = 0;

        for (int x : a)
            if (x != 0)
                temp[k++] = x;

        while (k < a.length)
            temp[k++] = 0;

        System.arraycopy(temp, 0, a, 0, a.length);

        System.out.println("Array after moving zeros: " + Arrays.toString(a));
    }

    // 7️⃣ Kth Largest
    static void kthLargest(int[] a) {
        System.out.print("Enter k: ");
        int k = sc.nextInt();

        int[] temp = a.clone();
        Arrays.sort(temp);

        System.out.println(k + "th largest element = " + temp[temp.length - k]);
    }
}
