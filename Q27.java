import java.util.*;
public class Q27
{
    static int arr[];
    static boolean twoSum(int n, int budget)
    {
        int ptr1 = 0, ptr2 = n-1;
        while(ptr1 < ptr2)
        {
            int sum = arr[ptr1] + arr[ptr2];
            if(sum > budget)
             ptr2--;
            else if(sum < budget)
             ptr1++;
            else
             return true;
        }
        return false;
    }
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number of books : ");
        int n = scan.nextInt();
        arr = new int[n];
        System.out.println("Enter the prices : ");
        for(int i = 0 ; i < n ; i++)
         arr[i] = scan.nextInt();
        System.out.println("Enter your budget : ");
        System.out.println(twoSum(n, scan.nextInt()));
    }
}