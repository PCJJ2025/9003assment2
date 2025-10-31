package zoo;
import java.util.ArrayList;

public class Keeper {
    private final String keeperID;
    private final String name;
    private final ArrayList<String> expertiseSpecies;
    private final ArrayList<Animal> assignedAnimals;

    public Keeper(String keeperID, String name) {
        this.keeperID = keeperID;
        this.name = name;
        this.expertiseSpecies = new ArrayList<>();
        this.assignedAnimals = new ArrayList<>();
    }

    public void addExpertise(String species) {
        expertiseSpecies.add(species);
    }

    public void assignAnimal(Animal a) throws ExpertiseMismatchException {
        if (!expertiseSpecies.contains(a.getSpecies())) {
            throw new ExpertiseMismatchException(
                    name + " don't have " + a.getSpecies() + " certification。");
        }
        assignedAnimals.add(a);
    }

    public void displayAssignedAnimals() {
        System.out.println("animals are managed by " + name + " keeper：");
        if (assignedAnimals.isEmpty()) System.out.println("  （空）");
        else assignedAnimals.forEach(Animal::displayStatus);
    }

    /* getters */
    public String getKeeperID() { return keeperID; }
    public String getName()      { return name; }
    public ArrayList<String> getExpertiseSpecies() { return expertiseSpecies; }
}
