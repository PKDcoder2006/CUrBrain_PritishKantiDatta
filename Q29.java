import java.util.*;
public class Q29
{
    static boolean clickStream(String a, String b)
    {
        int ptr1 = 0, ptr2 = 0, m = a.length(), n = b.length();
        if(m == 0)
         return true;
        if(n == 0)
         return false;
        while(ptr1 < m && ptr2 < n)
        {
            if(a.charAt(ptr1) == b.charAt(ptr2))
             ptr1++;
            ptr2++;
            if(ptr1 == m)
              return true;
        }
        return false;
    }
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the target : ");
        String trgt = scan.nextLine();
        System.out.println("Enter the stream : ");
        System.out.println(clickStream(trgt, scan.nextLine()));
    }
}