package lab1;

public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero("Arthur", new WalkStrategy());

        hero.move("village", "forest");

        hero.setStrategy(new HorseStrategy());
        hero.move("forest", "castle");

        hero.setStrategy(new FlyStrategy());
        hero.move("castle", "mountain");

        hero.setStrategy(new WalkStrategy());
        hero.move("mountain", "village");
    }
}