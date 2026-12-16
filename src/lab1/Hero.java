package lab1;

public class Hero {
    private final String name;
    private MoveStrategy strategy;

    public Hero(String name, MoveStrategy strategy) {
        this.name = name;
        this.strategy = strategy;
    }

    public void setStrategy(MoveStrategy strategy) {
        this.strategy = strategy;
    }

    public void move(String from, String to) {
        System.out.print(name + ": ");
        strategy.move(from, to);
    }
}