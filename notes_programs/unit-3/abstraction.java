abstract class abc {
    abstract void p();
}

class abstraction extends abc {
    void p() {
        System.out.println("hi");
    }

    public static void main(String args[]) {
        abstraction a = new abstraction();
        a.p();
    }
}