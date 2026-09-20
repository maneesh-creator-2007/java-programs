class A
{
    int a = 10;

    void show()
    {
        System.out.println( " Parent class");
    }
}

class B extends A
{
    int b = 20;//5b
class A
{
    int a = 10;

    void dispA()
    {
        System.out.println("A class");
    }
}

class B extends A
{
    int b = 20;

    void dispB()
    {
        System.out.println("B class");
    }
}

class C extends B
{
    int c = 30;

    void dispC()
    {
        System.out.println("C class");
    }
}

class MultiLevelInheritance
{
    public static void main(String args[])
    {
        C obj = new C();

        System.out.println("C class variable = " + obj.c);
        obj.dispC();

        System.out.println("B class variable = " + obj.b);
        obj.dispB();

        System.out.println("A class variable = " + obj.a);
        obj.dispA();
    }
}

    void display()
    {
        System.out.println( " Child class");
    }

    void sum()
    {
        System.out.println(a + b);
    }
}

class SingleInheritance
{
    public static void main(String args[])
    {
        B b = new B();

        b.show();
        b.display();
        b.sum();
    }
}