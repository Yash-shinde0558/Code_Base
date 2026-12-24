import java.util.Scanner;

public class newStart {

    public static void main(String []args) {


        Scanner sc = new Scanner(System.in);

        String nums[] = new String[6];
        
        System.out.print("Enter the elements : ");
        for(int i=0; i<nums.length; i++){
            nums[i] = sc.next();
        }

        System.out.print("Normal String Elements : ");
        for(int i=0; i<nums.length; i++){
            System.out.print(nums[i] + " ");
        }

        int left = 0;
        int right = nums.length-1;

        while(left <= right){
            
            String temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }

        System.out.println();

        System.out.print("Reverse Elements are : ");
        for(int i=0; i<nums.length; i++){
            System.out.print(nums[i] + " ");
        }

    }
    
}
