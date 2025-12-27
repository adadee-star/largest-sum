import java.util.Scanner;

public class LargestSum {

    //main method
    public static void main(String[] args) {

        // create a Scanner object to read input from the user
        Scanner scn = new Scanner(System.in);

        // ask the user for the size of the array
        System.out.print("Enter the number of elements in the array: ");
        int n = scn.nextInt();

        // Create an interger array to store the elements
        int[] a = new int[n];

        //prompt the user to enter the array elements
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            a[i] = scn.nextInt();
        }

        //calculate and print the maximum contiguous sum
        System.out.println("Maximum contiguous sum is: " + maxSubArraySum(a));
        scn.close();
    }

    // method to calculate the maximum sum of a contiguous subarray using Kadane's Algorithm
    static int maxSubArraySum(int a[]){
        int size = a.length;
        int max_so_far = Integer.MIN_VALUE, max_ending_here = 0;

        //loop through the array to calculate the maximum contiguous sum
        for (int i = 0; i < size; i++) {
            max_ending_here = max_ending_here + a[i];

            //update the maxinum sum if necessary 
            if (max_so_far < max_ending_here)
                max_so_far = max_ending_here;

            //reset the sum if it becomes negative
            if (max_ending_here < 0)
                max_ending_here = 0;
        }
        return max_so_far;
    } 
}