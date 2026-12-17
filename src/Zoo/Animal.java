package Zoo;

public abstract class Animal {
    private String name;
    private int weightKg;

    public Animal(String name, int weightKg) {
        this.name = name;
        this.weightKg = weightKg;
    }

    public String getName() {
        return name;
    }

    public int getWeightKg() {
        return weightKg;
    }

    public abstract int dailyFoodGrams();

    public void feed() {
        System.out.println(name + " eats " + dailyFoodGrams() + " g");
    }
}
