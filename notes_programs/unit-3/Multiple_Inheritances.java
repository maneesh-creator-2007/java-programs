interface A {
    int x = 20;
}

interface B {
    void B();
}

class Multiple_Inheritances implements A, B {
    public void B() {
        System.out.println("x = " + x);
    }
    
    public static void main(String args[]) {
        Multiple_Inheritances m = new Multiple_Inheritances();
        m.B();
    }
}