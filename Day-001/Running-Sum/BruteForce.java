import java.util.Scanner;
import java.util.Arrays;
class BruteForce{
    int[] runningSum(int[] nums){
        int arr[] = new int[nums.length];
        
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=0;j<=i;j++){
                sum= nums[j]+sum;
            }
            arr[i]=sum;

        }
        return arr;

    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the size of an Array");
        int size = scan.nextInt();
        System.out.println("Enter the elements of an Array");
        int[] nums = new int[size];
        for(int i=0;i<nums.length;i++){
            System.out.print("Enter the "+" "+i+" "+"element:");
            nums[i]= scan.nextInt();
        }
        BruteForce cal = new BruteForce();
        int[] result = cal.runningSum(nums);
        System.out.println(Arrays.toString(result));
        


        
    
        


    }
}