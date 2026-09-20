final class A {
    int a = 8;
}

class final extends A {
    public static void main(String args[]) {
        final int a = 89;
        a = 78; 
        System.out.println(a);
    }
}