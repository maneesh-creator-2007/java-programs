class A {
    int x = 90;
}

class super_keyword extends A {
    int x = 89;

    void print() {
        System.out.println(super.x);
        System.out.println(x);
    }

    public static void main(String args[]) {
        super_keyword s = new super_keyword();
        s.print();
    }
}