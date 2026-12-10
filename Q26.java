import java.util.*;
public class Q26
{
    static int arr[];
    static void EvenFirst(int n)
    {
        int ptr1 = 0, ptr2 = 1;
        while(ptr2 < n)
        {
            if(arr[ptr2]%2 == 0 && arr[ptr1]%2 != 0)
            {
                int tmp = arr[ptr2];
                arr[ptr2] = arr[ptr1];
                arr[ptr1] = tmp;
            }
            if(!(arr[ptr2]%2 != 0 && arr[ptr1]%2 != 0))
             ptr1++;
            if(!(arr[ptr2]%2 == 0 && arr[ptr1]%2 == 0))
             ptr2++;
        }
    }
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int n = scan.nextInt();
        arr = new int[n];
        System.out.println("Enter the elements : ");
        for(int i = 0 ; i < n ; i++)
         arr[i] = scan.nextInt();
        System.out.println("Updated Array : ");
        EvenFirst(n);
        for(int i = 0 ; i < n ; i++)
         System.out.print(arr[i] + " ");
    }
}