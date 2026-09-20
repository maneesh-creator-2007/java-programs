
class Pre
{
    Pre(String name)
    {
        System.out.println("Name = " + name);
    }

    Pre()
    {
        System.out.println("Hello");
    }
}

class solve
{
    public static void main(String[] args)
    {
        Pre c = new Pre("maneesh");
        Pre b = new Pre();
    }
}