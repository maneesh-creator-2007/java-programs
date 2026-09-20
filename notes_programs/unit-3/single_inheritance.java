class A {
    int x = 20;
}

class single_inheritance extends A {
    void print() {
        System.out.println(x);
    }
    
    public static void main(String args[]) {
        single_inheritance s = new single_inheritance();
        s.print();
    }
}