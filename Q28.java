import java.util.*;
public class Q28
{
    static String str;
    static boolean droneReturn()
    {
        int ptr1 = 0, ptr2 = str.length()-1;
        while(ptr1 < ptr2)
        {
            char ch1 = str.charAt(ptr1), ch2 = str.charAt(ptr2);
            if(!(Character.isLetter(ch1)))
             ptr1++;
            if(!(Character.isLetter(ch2)))
             ptr2--;
            if(Character.isLetter(ch1) && Character.isLetter(ch2))
            {
              ptr1++;
              ptr2--;
              if(ch1 != ch2)
               return false;
             }
        }
        return true;
    }
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the string : ");
        str = scan.nextLine();
        System.out.println(droneReturn());
    }
}