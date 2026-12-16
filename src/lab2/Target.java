package lab2;

public class Target {

    @Repeat(2)
    public void publicMethod1(int x) {
        System.out.println("publicMethod1(int) called, x = " + x);
    }

    public void publicMethod2(String s) {
        System.out.println("publicMethod2(String) called, s = " + s);
    }

    public void publicMethod3(double d, boolean b) {
        System.out.println("publicMethod3(double, boolean) called, d = " + d + ", b = " + b);
    }

    @Repeat(3)
    protected void protectedMethod1(int x, String s) {
        System.out.println("protectedMethod1(int, String) called, x = " + x + ", s = " + s);
    }

    protected void protectedMethod2(long l) {
        System.out.println("protectedMethod2(long) called, l = " + l);
    }

    protected void protectedMethod3() {
        System.out.println("protectedMethod3() called");
    }

    @Repeat(4)
    private void privateMethod1(boolean b) {
        System.out.println("privateMethod1(boolean) called, b = " + b);
    }

    private void privateMethod2(int x, int y) {
        System.out.println("privateMethod2(int, int) called, x = " + x + ", y = " + y);
    }

    private void privateMethod3(String s, double d) {
        System.out.println("privateMethod3(String, double) called, s = " + s + ", d = " + d);
    }
}