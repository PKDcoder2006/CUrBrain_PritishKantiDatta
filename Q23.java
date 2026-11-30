import java.util.Scanner;
public class Q23 
{
    public static int minimumSubarraySum(int[] arr, int n)
   {
        int minSum = arr[0];
        for (int i = 0; i < n; i++) 
       {
            int runningSum = 0;
            for (int j = i; j < n; j++)
           {
                runningSum += arr[j];
                if (runningSum < minSum)
                    minSum = runningSum;
            }
        }
        return minSum;
    }
    public static void main(String[] args) 
   {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        int result = minimumSubarraySum(arr, n);
        System.out.println("Minimum Subarray Sum: " + result);
    }
}
