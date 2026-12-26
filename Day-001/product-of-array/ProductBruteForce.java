import java.util.Scanner;
import java.util.Arrays;
class ProductBruteForce{
    int[] product(int[] nums){
        int arr[] = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int P_product =1;
            if(i!=0){
                for(int j=0;j<i;j++){
                    P_product=P_product*nums[j];

                }

            }
            int S_product=1;
            if(i!=arr.length-1){
                for(int k=i+1;k<arr.length;k++){
                    S_product = S_product*nums[k];

                }
            }
            arr[i]=P_product*S_product;

        }
        return arr;



    }
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter the size of an array");
        int size = scan.nextInt();
        int[] nums = new int[size];
        for(int i=0;i<nums.length;i++){
            System.out.println("Enter"+" "+i+" "+"element of an array:");
            nums[i]=scan.nextInt();
        }
        ProductBruteForce obj = new ProductBruteForce();
        int[] result = obj.product(nums);
        System.out.println(Arrays.toString(result));
    }
}