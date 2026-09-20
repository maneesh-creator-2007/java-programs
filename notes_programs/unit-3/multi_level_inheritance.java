class A {
    int x = 90;
}

class B extends A {
    void print() {
        System.out.println(x);
    }
}

class multi_level_inheritance extends B {
    void disp() {
        System.out.println(x + 5);
    }

    public static void main(String args[]) {
        multi_level_inheritance m = new multi_level_inheritance();
        m.print();
        m.disp();
    }
}
