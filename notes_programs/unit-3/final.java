final class A {
    int a1 = 8;
}

class final_key extends A {
    public static void main(String args[]) {
        final int a = 89;
        a = 78; 
        System.out.println(a);
    }
}