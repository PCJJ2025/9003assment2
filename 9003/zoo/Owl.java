package zoo;

/**
 - Carnivorous birds - Owls (nocturnal)
 - Total daily food intake = Body weight * 0.08
 - Default: 2 meals a day
 */
public class Owl extends Animal {

    public Owl(String animalID, String name, double weightKg) {
        super(animalID, name, "Owl", weightKg, "CARNIVORE", 2);
    }

    @Override
    public double dailyPortionKg() {
        return 0.08 * getWeightKg();
    }
}
