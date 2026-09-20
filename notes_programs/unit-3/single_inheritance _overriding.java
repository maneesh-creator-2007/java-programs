// single_inheritance _overriding.
class A {
    void print() {
        System.out.println("This is parent class");
    }
}

class single_inheritance_overriding extends A {
    void print() {
        super.print();
        System.out.println("This is child class");
    }

    public static void main(String args[]) {
        single_inheritance_overriding so= new single_inheritance_overriding();
        so.print();
    }
}