class Arthemetic
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        char a=sc.nextInt();
        char b=sc.nextInt();
        char op=sc.next().charAt(0);
        if(op=='+')
        {
            System.out.println(a+b);
        }
        else if(op=='-')
        {
            System.out.println(a-b);
        }
        else if(op=='*')
        {
            System.out.println(a*b);
        }

    }
}