package zoo;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final Zoo zoo = new Zoo();

    public static void main(String[] args) {
        zoo.load();                    // load
        if (zoo.getAnimals().isEmpty() && zoo.getKeepers().isEmpty()) {
            // First run: If the file does not exist or has empty data, only then insert an example.
            zoo.addAnimal(new Lion("L001", "Leo", 190));
            zoo.addAnimal(new Elephant("E001", "Dan", 1200));
            zoo.addAnimal(new Penguin("P001", "Pen", 30));

            Keeper k1 = new Keeper("K01", "MOMO");
            k1.addExpertise("Lion");
            k1.addExpertise("Elephant");
            zoo.addKeeper(k1);
        }

        boolean running = true;
        while (running) {
            printMenu();
            switch (in.nextLine().trim()) {
                case "1" -> zoo.displayAllAnimals();
                case "2" -> zoo.displayAllKeepers();
                case "3" -> addAnimalUI();
                case "4" -> addKeeperUI();
                case "5" -> assignUI();
                case "6" -> feedUI();
                case "7" -> zoo.summary();
                case "0" -> {
                    zoo.save();
                    running = false;
                }
                default  -> System.out.println("invalid input, try again。");
            }
        }
        System.out.println("have exit");
    }

    private static void printMenu() {
        System.out.println("""
                \n=== zoo management menu ===
                1 check all animals    2 check all keepers
                3 add animals          4 add keepers
                5 allocate keepers     6 feed animals
                7 summary today        0 exit
                please select:""");
    }

    private static void addAnimalUI() {
        System.out.print("species(Lion/Elephant/Penguin/Owl):");
        String type = in.nextLine().trim();
        System.out.print("ID:");
        String id = in.nextLine().trim();
        System.out.print("name:");
        String name = in.nextLine().trim();
        System.out.print("weight(kg):");
        double w = Double.parseDouble(in.nextLine());
        Animal a = switch (type) {
            case "Lion"     -> new Lion(id, name, w);
            case "Elephant" -> new Elephant(id, name, w);
            case "Penguin"  -> new Penguin(id, name, w);
            case "Owl"      -> new Owl(id, name, w);
            default -> throw new IllegalArgumentException("unknown species");
        };
        zoo.addAnimal(a);
        System.out.println("have added " + name);
    }

    private static void addKeeperUI() {
        System.out.print("Keeper ID:");
        String id = in.nextLine().trim();
        System.out.print("name:");
        String name = in.nextLine().trim();
        Keeper k = new Keeper(id, name);
        System.out.print("species can be managed(divided by space):");
        for (String s : in.nextLine().split("\\s+")) k.addExpertise(s);
        zoo.addKeeper(k);
        System.out.println("keepers have added " + name);
    }

    private static void assignUI() {
        try {
            System.out.print("Keeper ID:");
            String k = in.nextLine().trim();
            System.out.print("Animal ID:");
            String a = in.nextLine().trim();
            zoo.assignKeeperToAnimal(k, a);
            System.out.println("allocate successfully。");
        } catch (ExpertiseMismatchException ex) {
            System.out.println("fail to allocate：" + ex.getMessage());
        }
    }

    private static void feedUI() {
        try {
            System.out.print("Animal ID:");
            String aid = in.nextLine().trim();
            System.out.print("input weight of food by hand(y/n):");
            if (in.nextLine().trim().equalsIgnoreCase("y")) {
                System.out.print("weight of food(kg):");
                double p = Double.parseDouble(in.nextLine());
                zoo.feedAnimal(aid, p);
            } else {
                zoo.feedAnimal(aid);
            }
        } catch (InvalidPortionException | OverfeedException ex) {
            System.out.println("fail to feed：" + ex.getMessage());
        }
    }
}
