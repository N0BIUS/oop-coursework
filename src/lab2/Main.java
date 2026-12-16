package lab2;

public class Main {
    public static void main(String[] args) {
        try {
            Invoker.invoke(new Target());
        } catch (Exception e) {
            System.out.println("Error invoking methods: " + e.getMessage());
        }
    }
}