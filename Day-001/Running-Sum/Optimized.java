import java.util.Scanner;
import java.util.Arrays;
class Optimized{
int[] runningSum(int[] nums){
        for(int i=1;i<nums.length;i++){
            nums[i]=nums[i]+nums[i-1];
        }
        return nums;


    }
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int size = scan.nextInt();
        int[] nums = new int[size];
        for(int i=0;i<nums.length;i++){
            nums[i]=scan.nextInt();
        }
        Optimized cal = new Optimized();
        int[] result =cal.runningSum(nums);

        System.out.println(Arrays.toString(result));
    }
}