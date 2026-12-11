import java.util.*;
public class Q30
{
    static int arr1[], arr2[];
    static void squareSort(int n)
    {
        int ptr1 = 0, ptr2 = n-1, k = n-1;
        while(ptr1 <= ptr2)
        {
            int num1 = arr1[ptr1]*arr1[ptr1];
            int num2 = arr1[ptr2]*arr1[ptr2];
            if(num1 >= num2)
            {
            	ptr1++;
            	arr2[k--] = num1;
            }
            else
            {
            	ptr2--;
            	arr2[k--] = num2;
            }
        }
    }
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int n = scan.nextInt();
        arr1 = new int[n];
        arr2 = new int[n];
        System.out.println("Enter the elements : ");
        for(int i = 0 ; i < n ; i++)
         arr1[i] = scan.nextInt();
        squareSort(n);
        System.out.println("Updated array : ");
        for(int i = 0 ; i < n ; i++)
         System.out.print(arr2[i] + " ");
    }
}