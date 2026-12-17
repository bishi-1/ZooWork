package Zoo;

public abstract class Bird extends Animal {
    private int wingspanCm;

    public Bird(String name, int weightKg, int wingspanCm) {
        super(name, weightKg);
        this.wingspanCm = wingspanCm;
    }

    public int getWingspanCm() {
        return wingspanCm;
    }

    @Override
    public int dailyFoodGrams() {
        return getWeightKg() * 100;
    }
}
