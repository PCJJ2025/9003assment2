package zoo;
import java.util.List;
import java.util.ArrayList;
import java.io.*;
import java.nio.file.*;

public class Zoo {
    private final ArrayList<Animal> animals;
    private final ArrayList<Keeper> keepers;
    public List<Animal> getAnimals() { return new ArrayList<>(animals); }
    public List<Keeper> getKeepers() { return new ArrayList<>(keepers); }

    public Zoo() {
        animals = new ArrayList<>();
        keepers = new ArrayList<>();
    }

    public void addAnimal(Animal a) { animals.add(a); }
    public void addKeeper(Keeper k) { keepers.add(k); }

    public Animal findAnimal(String id) {
        return animals.stream()
                .filter(a -> a.getAnimalID().equals(id))
                .findFirst().orElse(null);
    }
    public Keeper findKeeper(String id) {
        return keepers.stream()
                .filter(k -> k.getKeeperID().equals(id))
                .findFirst().orElse(null);
    }

    public void assignKeeperToAnimal(String keeperID, String animalID)
            throws ExpertiseMismatchException {
        Keeper k = findKeeper(keeperID);
        Animal a = findAnimal(animalID);
        if (k == null || a == null)
            throw new IllegalArgumentException("ID is invalid。");
        k.assignAnimal(a);
    }

    public void feedAnimal(String animalID, double portionKg)
            throws InvalidPortionException, OverfeedException {
        Animal a = findAnimal(animalID);
        if (a == null) throw new IllegalArgumentException("animal ID is invalid。");
        if (portionKg <= 0) throw new InvalidPortionException("weight of food should be positive。");
        a.feed("food", portionKg);
    }

    public void feedAnimal(String animalID) throws OverfeedException {
        Animal a = findAnimal(animalID);
        if (a == null) throw new IllegalArgumentException("animal ID is invalid。");
        a.feed("food");
    }

    public void displayAllAnimals() {
        System.out.println("=== all animals in Zoo ===");
        animals.forEach(Animal::displayStatus);
    }
    public void displayAllKeepers() {
        System.out.println("=== all keepers in Zoo ===");
        keepers.forEach(k -> System.out.println(k.getKeeperID() + " " + k.getName()));
    }
    public void summary() {
        int totalMeals = animals.stream().mapToInt(Animal::getMealsFedToday).sum();
        System.out.printf("summary：there are %d animals，%d keepers，have feed %d times%n",
                animals.size(), keepers.size(), totalMeals);
    }

    /* Before exiting: Write the in-memory data to zoo_data.txt*/
    public void save() {
        try (BufferedWriter w = Files.newBufferedWriter(Paths.get("zoo_data.txt"))) {
            // 1. write animals
            w.write("#Animals");
            w.newLine();
            for (Animal a : animals) {
                // Format: type, ID, name, weight, number of meals
                w.write(a.getClass().getSimpleName() + "," +
                        a.getAnimalID() + "," +
                        a.getName() + "," +
                        a.getWeightKg() + "," +
                        a.getMealsFedToday());
                w.newLine();
            }
            // 2. write Keeper
            w.write("#Keepers");
            w.newLine();
            for (Keeper k : keepers) {
                // Format: ID, name, list of specialties separated by spaces
                w.write(k.getKeeperID() + "," + k.getName() + "," +
                        String.join(" ", k.getExpertiseSpecies()));
                w.newLine();

            }

            w.write("#Date " + java.time.LocalDate.now());
            w.newLine();
            System.out.println("✅ save() 完成，共写出 " + animals.size() + " 只动物");

        } catch (IOException e) {
            throw new RuntimeException("save() 失败", e);   // 红色堆栈立即弹出
        }
    }

    /* When starting: Clear the current list and then load */
    public void load() {
        Path path = Paths.get("zoo_data.txt");
        if (!Files.exists(path)) return;

        try (BufferedReader r = Files.newBufferedReader(path)) {
            String line;
            String section = "";
            String fileDate = null;

            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                if (line.startsWith("#")) {
                    section = line;
                    if (line.startsWith("#Date ")) {   // 抓到日期行
                        fileDate = line.substring(6);
                    }
                    continue;
                }

                if (section.equals("#Animals")) {
                    String[] p = line.split(",", -1);   // -1 防止空段被吞
                    if (p.length < 4) continue;
                    Animal a = switch (p[0]) {
                        case "Lion"     -> new Lion(p[1], p[2], Double.parseDouble(p[3]));
                        case "Elephant" -> new Elephant(p[1], p[2], Double.parseDouble(p[3]));
                        case "Penguin"  -> new Penguin(p[1], p[2], Double.parseDouble(p[3]));
                        case "Owl"      -> new Owl(p[1], p[2], Double.parseDouble(p[3]));
                        default -> throw new IllegalArgumentException("unknown species" + p[0]);
                    };
                    int meals = (p.length >= 5) ? Integer.parseInt(p[4]) : 0;
                    a.setMealsFedToday(meals);
                    animals.add(a);

                } else if (section.equals("#Keepers")) {
                    String[] p = line.split(",", -1);
                    if (p.length < 3) continue;
                    Keeper k = new Keeper(p[0], p[1]);
                    for (String sp : p[2].split("\\s+"))
                        if (!sp.isEmpty()) k.addExpertise(sp);
                    keepers.add(k);
                }
            }

            // Date comparison & Daily reset
            if (fileDate == null || !fileDate.equals(java.time.LocalDate.now().toString())) {
                for (Animal a : animals) a.setMealsFedToday(0);
            }

        } catch (IOException e) {
            System.out.println("【warning】fail to load: " + e.getMessage());
        }
    }



}





