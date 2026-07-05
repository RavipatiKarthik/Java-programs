import java.util.Scanner;

class SumRecursion {
       static int findSum(int[] arr, int n) {
               if (n <= 0) {
            return 0;
        }
         return findSum(arr, n - 1) + arr[n - 1];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = findSum(arr, n);
        System.out.println("Sum of " + n + " numbers = " + result);
    }
}
