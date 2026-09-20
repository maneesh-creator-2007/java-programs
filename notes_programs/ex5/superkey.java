class A
{
    int x = 90;
}

class superkey extends A
{
    int x = 89;

    void print()
    {
        System.out.println(super.x);
        System.out.println(x);
    }

    public static void main(String args[])
    {
        superkey c = new superkey();
        c.print();
    }
}