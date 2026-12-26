import java.util.Scanner;
import java.util.Arrays;

import java.util.Arrays;
import java.util.Scanner;

class ProductOptimized {

    int[] product(int[] nums) {

        int n = nums.length;
        int[] arr = new int[n];

        
        arr[0] = 1;

        for (int i = 1; i < n; i++) {
            arr[i] = arr[i - 1] * nums[i - 1];
        }

        
        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            arr[i] = arr[i] * suffix;
            suffix = suffix * nums[i];
        }

        return arr;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the size:");
        int size = scan.nextInt();

        int[] nums = new int[size];

        System.out.println("Enter array elements:");

        for (int i = 0; i < size; i++) {
            nums[i] = scan.nextInt();
        }

        ProductOptimized obj = new ProductOptimized();

        int[] result = obj.product(nums);

        System.out.println(Arrays.toString(result));

        scan.close();
    }
}
