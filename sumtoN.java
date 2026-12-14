// # program to do the sum to n of an integer

import java.util.Scanner;

class sumtoN
{
    public static void main(String[] a)
    {
        System.out.println(sum(inputInt()));
        System.out.println(sum(inputInt()));
        return;
    }

    // add the integers up to n
    // 
    public static int sum(int n)
    {
        if (n == 0)
        {
            return 0;
        }
        else
        {
            return (sum(n-1) + n);
        }
    }

    // input an integer greater than 1
    // 
    public static int inputInt()
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number to add up to: ");
        String input = s.nextLine();

        while (!isDigit(input))
        {
            System.out.println("Enter a number");
            input = s.nextLine();
        }

        return Integer.parseInt(input);
    }

    // check that input is a digit
    // 
    public static boolean isDigit(String input)
    {
        int len = input.length();

        for (int i = 0; i < len; i++)
        {
            if (input.charAt(i) < '0' || input.charAt(i) > '9')
            {
                return false;
            }
        }

        return true;
    }
}