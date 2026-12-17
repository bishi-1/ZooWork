package Zoo;

public class Zoo {

    public static void main(String[] args) {
        Animal[] animals = {
                new Lion("Leo", 120),
                new Duck("Sunny", 2, 80),
                new Penguin("Pip", 12, 70),
                new Eagle("Sky", 5, 190),
                new Dolphin("Coral", 150),
                new Duck("Rio", 3, 95)
        };

        System.out.println("=== Feeding ===");
        int totalFood = feedAll(animals);
        System.out.println("Total food: " + totalFood + " g");

        int swimmerCount = 0;
        int flyerCount = 0;
        for (Animal animal : animals) {
            if (animal instanceof Swimmable) {
                swimmerCount++;
            }
            if (animal instanceof Flyable) {
                flyerCount++;
            }
        }

        Swimmable[] swimmers = new Swimmable[swimmerCount];
        Flyable[] flyers = new Flyable[flyerCount];

        int swimmerIndex = 0;
        int flyerIndex = 0;
        for (Animal animal : animals) {
            if (animal instanceof Swimmable) {
                swimmers[swimmerIndex] = (Swimmable) animal;
                swimmerIndex++;
            }
            if (animal instanceof Flyable) {
                flyers[flyerIndex] = (Flyable) animal;
                flyerIndex++;
            }
        }

        System.out.println();
        System.out.println("=== Swimming ===");
        startSwimming(swimmers);

        System.out.println();
        System.out.println("=== Flying ===");
        startFlying(flyers);
    }

    public static int feedAll(Animal[] animals) {
        int total = 0;
        for (Animal animal : animals) {
            animal.feed();
            total += animal.dailyFoodGrams();
        }
        return total;
    }

    public static void startSwimming(Swimmable[] swimmers) {
        for (Swimmable swimmer : swimmers) {
            swimmer.swim();
        }
    }

    public static void startFlying(Flyable[] flyers) {
        for (Flyable flyer : flyers) {
            flyer.fly();
        }
    }
}