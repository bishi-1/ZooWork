package Zoo;

public class Duck extends Bird implements Swimmable, Flyable {

    public Duck(String name, int weightKg, int wingspanCm) {
        super(name, weightKg, wingspanCm);
    }

    @Override
    public void swim() {
        System.out.println(getName() + " paddles on the water");
    }

    @Override
    public void fly() {
        System.out.println(getName() + " flies low (" + getWingspanCm() + " cm)");
    }
}
