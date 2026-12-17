package Zoo;

public class Penguin extends Bird implements Swimmable {

    public Penguin(String name, int weightKg, int wingspanCm) {
        super(name, weightKg, wingspanCm);
    }

    @Override
    public int dailyFoodGrams() {
        return super.dailyFoodGrams() + 200;
    }

    @Override
    public void swim() {
        System.out.println(getName() + " swims under the ice");
    }
}
