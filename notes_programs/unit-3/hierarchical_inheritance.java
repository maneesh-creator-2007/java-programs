class A {
    int x = 90;
}

class B extends A {
    void print() {
        System.out.println(x);
    }
}

class hierarchical_inheritance extends A {
    void disp() {
        System.out.println(x + 5);
    }

    public static void main(String args[]) {
        B b = new B();
        b.print();
        hierarchical_inheritance h = new hierarchical_inheritance();
        h.disp();
    }
}