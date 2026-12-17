package Zoo;

public class Eagle extends Bird implements Flyable {

    public Eagle(String name, int weightKg, int wingspanCm) {
        super(name, weightKg, wingspanCm);
    }

    @Override
    public void fly() {
        System.out.println(getName() + " soars high (" + getWingspanCm() + " cm)");
    }
}
