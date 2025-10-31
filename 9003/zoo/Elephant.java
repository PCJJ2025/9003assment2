package zoo;

public class Elephant extends Animal {
    public Elephant(String id, String name, double weight) {
        super(id, name, "Elephant", weight, "HERBIVORE", 3);
    }
    @Override
    public double dailyPortionKg() {
        return 0.03 * getWeightKg();
    }
}
