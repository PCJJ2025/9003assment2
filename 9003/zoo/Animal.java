package zoo;

public abstract class Animal {
    private final String animalID;
    private final String name;
    private final String species;
    private final double weightKg;
    private final String dietProfile;       // HERBIVORE/CARNIVORE/OMNIVORE
    private final int requiredMealsPerDay;
    private int mealsFedToday;

    public Animal(String animalID, String name, String species,
                  double weightKg, String dietProfile, int requiredMealsPerDay) {
        this.animalID = animalID;
        this.name = name;
        this.species = species;
        this.weightKg = weightKg;
        this.dietProfile = dietProfile;
        this.requiredMealsPerDay = Math.max(1, requiredMealsPerDay);
        this.mealsFedToday = 0;
    }

    /* Overload 1: Default component */
    public void feed(String food) throws OverfeedException {
        feed(food, dailyPortionKg() / requiredMealsPerDay);
    }

    /* Overload 2: Specified component */
    public void feed(String food, double portionKg) throws OverfeedException {
        // 1. limit of feed times
        if (mealsFedToday >= requiredMealsPerDay) {
            throw new OverfeedException(name + " have feed " + requiredMealsPerDay + " times today。");
        }
        // 2. Component limit: Remaining quota = Total daily weight - Total weight fed
        double alreadyFedKg = (mealsFedToday * dailyPortionKg()) / requiredMealsPerDay;
        double remaining = dailyPortionKg() - alreadyFedKg;
        if (portionKg > remaining + 1e-3) {          // 允许 1g 误差
            throw new OverfeedException(
                    String.format("%s remaining quota %.2f kg，can't feed %.2f kg ",
                            name, remaining, portionKg));
        }

        mealsFedToday++;
        System.out.printf("today have feed %s (%s) %.2f kg %s。%n", name, species, portionKg, food);
    }


    /* total need of every day */
    public abstract double dailyPortionKg();

    public void displayStatus() {
        System.out.printf("[%s] %s (%s, %.1f kg, %s) have feed %d/%d times today, total weight of food need every day %.2fkg%n",
                animalID, name, species, weightKg, dietProfile,
                mealsFedToday, requiredMealsPerDay,dailyPortionKg());
    }

    /* ---- getters ---- */
    public String getAnimalID() { return animalID; }
    public String getName() { return name; }
    public String getSpecies()  { return species; }
    public double getWeightKg() { return weightKg; }
    public int getRequiredMealsPerDay() { return requiredMealsPerDay; }
    public int getMealsFedToday()       { return mealsFedToday; }
    public void setMealsFedToday(int meals) { this.mealsFedToday = meals; }


}
