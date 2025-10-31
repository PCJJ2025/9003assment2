package zoo;

public class Lion extends Animal {
    public Lion(String id, String name, double weight) {
        super(id, name, "Lion", weight, "CARNIVORE", 2);
    }
    @Override
    public double dailyPortionKg() {
        return 0.05 * getWeightKg();
    }
}
