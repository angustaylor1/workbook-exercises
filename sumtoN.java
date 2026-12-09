// # program to do the sum to n of an integer

class sumtoN
{
    public static void main(String[] a)
    {
        System.out.println(sum(3));
        System.out.println(sum(6));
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
}