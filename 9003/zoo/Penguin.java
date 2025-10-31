package zoo;

/**
 - Omnivorous birds - Penguins
 - Total daily food intake = Body weight × 0.06
 - Default: 2 meals a day
 */
public class Penguin extends Animal {

    public Penguin(String animalID, String name, double weightKg) {
        super(animalID, name, "Penguin", weightKg, "OMNIVORE", 2);
    }

    @Override
    public double dailyPortionKg() {
        return 0.06 * getWeightKg();
    }
}
