package Zoo;

public class Lion extends Animal {

    public Lion(String name, int weightKg) {
        super(name, weightKg);
    }

    @Override
    public int dailyFoodGrams() {
        return getWeightKg() * 50;
    }
}
