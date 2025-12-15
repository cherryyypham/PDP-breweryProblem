import java.util.Scanner;
import java.io.*;

/**
 * The type Ingredient.
 */
// ============= INGREDIENT CLASS =============
class Ingredient {
    private String name;
    private double quantity;
    private String unit;

    /**
     * Instantiates a new Ingredient.
     *
     * @param name     the name
     * @param quantity the quantity
     * @param unit     the unit
     */
    public Ingredient(String name, double quantity, String unit) {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets quantity.
     *
     * @return the quantity
     */
    public double getQuantity() {
        return quantity;
    }

    /**
     * Gets unit.
     *
     * @return the unit
     */
    public String getUnit() {
        return unit;
    }

    /**
     * Add quantity.
     *
     * @param amount the amount
     */
    public void addQuantity(double amount) {
        quantity = quantity + amount;
    }

    /**
     * Subtract quantity boolean.
     *
     * @param amount the amount
     * @return the boolean
     */
    public boolean subtractQuantity(double amount) {
        if (quantity >= amount) {
            quantity = quantity - amount;
            return true;
        }
        return false;
    }
}

/**
 * The type Recipe ingredient.
 */
// ============= RECIPE INGREDIENT CLASS =============
class RecipeIngredient {
    private String ingredientName;
    private double requiredQuantity;
    private String unit;

    /**
     * Instantiates a new Recipe ingredient.
     *
     * @param name     the name
     * @param quantity the quantity
     * @param unit     the unit
     */
    public RecipeIngredient(String name, double quantity, String unit) {
        this.ingredientName = name;
        this.requiredQuantity = quantity;
        this.unit = unit;
    }

    /**
     * Gets ingredient name.
     *
     * @return the ingredient name
     */
    public String getIngredientName() {
        return ingredientName;
    }

    /**
     * Gets required quantity.
     *
     * @return the required quantity
     */
    public double getRequiredQuantity() {
        return requiredQuantity;
    }

    /**
     * Gets unit.
     *
     * @return the unit
     */
    public String getUnit() {
        return unit;
    }
}

/**
 * The type Recipe.
 */
// ============= RECIPE CLASS =============
class Recipe {
    private String beverageName;
    private RecipeIngredient[] ingredients;
    private int ingredientCount;
    private int bottlesProduced;

    /**
     * Instantiates a new Recipe.
     *
     * @param name           the name
     * @param maxIngredients the max ingredients
     * @param bottles        the bottles
     */
    public Recipe(String name, int maxIngredients, int bottles) {
        this.beverageName = name;
        this.ingredients = new RecipeIngredient[maxIngredients];
        this.ingredientCount = 0;
        this.bottlesProduced = bottles;
    }

    /**
     * Gets beverage name.
     *
     * @return the beverage name
     */
    public String getBeverageName() {
        return beverageName;
    }

    /**
     * Gets bottles produced.
     *
     * @return the bottles produced
     */
    public int getBottlesProduced() {
        return bottlesProduced;
    }

    /**
     * Add ingredient boolean.
     *
     * @param ingredient the ingredient
     * @return the boolean
     */
    public boolean addIngredient(RecipeIngredient ingredient) {
        if (ingredientCount < ingredients.length) {
            ingredients[ingredientCount] = ingredient;
            ingredientCount = ingredientCount + 1;
            return true;
        }
        return false;
    }

    /**
     * Gets ingredient.
     *
     * @param index the index
     * @return the ingredient
     */
    public RecipeIngredient getIngredientAt(int index) {
        if (index >= 0 && index < ingredientCount) {
            return ingredients[index];
        }
        return null;
    }

    /**
     * Gets ingredient count.
     *
     * @return the ingredient count
     */
    public int getIngredientCount() {
        return ingredientCount;
    }
}

/**
 * The type Recipe library.
 */
// ============= RECIPE LIBRARY CLASS =============
class RecipeLibrary {
    private Recipe[] recipes;
    private int recipeCount;

    /**
     * Instantiates a new Recipe library.
     *
     * @param maxRecipes the max recipes
     */
    public RecipeLibrary(int maxRecipes) {
        this.recipes = new Recipe[maxRecipes];
        this.recipeCount = 0;
    }

    /**
     * Add recipe boolean.
     *
     * @param recipe the recipe
     * @return the boolean
     */
    public boolean addRecipe(Recipe recipe) {
        if (recipeCount < recipes.length) {
            recipes[recipeCount] = recipe;
            recipeCount = recipeCount + 1;
            return true;
        }
        return false;
    }

    /**
     * Find recipe recipe.
     *
     * @param beverageName the beverage name
     * @return the recipe
     */
    public Recipe findRecipe(String beverageName) {
        for (int i = 0; i < recipeCount; i = i + 1) {
            if (recipes[i].getBeverageName().equals(beverageName)) {
                return recipes[i];
            }
        }
        return null;
    }

    /**
     * Gets recipe count.
     *
     * @return the recipe count
     */
    public int getRecipeCount() {
        return recipeCount;
    }

    /**
     * Gets recipe at.
     *
     * @param index the index
     * @return the recipe at
     */
    public Recipe getRecipeAt(int index) {
        if (index >= 0 && index < recipeCount) {
            return recipes[index];
        }
        return null;
    }
}

/**
 * The type Container.
 */
// ============= CONTAINER CLASS =============
class Container {
    private int containerId;
    private boolean isClean;
    private boolean isInUse;
    private String currentBeverage;
    private int batchSize;

    /**
     * Instantiates a new Container.
     *
     * @param id the id
     */
    public Container(int id) {
        this.containerId = id;
        this.isClean = true;
        this.isInUse = false;
        this.currentBeverage = "";
        this.batchSize = 0;
    }

    /**
     * Gets container id.
     *
     * @return the container id
     */
    public int getContainerId() {
        return containerId;
    }

    /**
     * Is clean boolean.
     *
     * @return the boolean
     */
    public boolean isClean() {
        return isClean;
    }

    /**
     * Is in use boolean.
     *
     * @return the boolean
     */
    public boolean isInUse() {
        return isInUse;
    }

    /**
     * Mark clean.
     */
    public void markClean() {
        isClean = true;
    }

    /**
     * Mark dirty.
     */
    public void markDirty() {
        isClean = false;
    }

    /**
     * Start batch boolean.
     *
     * @param beverage the beverage
     * @param size     the size
     * @return the boolean
     */
    public boolean startBatch(String beverage, int size) {
        if (isClean && !isInUse) {
            isInUse = true;
            currentBeverage = beverage;
            batchSize = size;
            return true;
        }
        return false;
    }

    /**
     * Finish batch boolean.
     *
     * @return the boolean
     */
    public boolean finishBatch() {
        if (isInUse) {
            isInUse = false;
            markDirty();
            currentBeverage = "";
            batchSize = 0;
            return true;
        }
        return false;
    }

    /**
     * Gets current beverage.
     *
     * @return the current beverage
     */
    public String getCurrentBeverage() {
        return currentBeverage;
    }

    /**
     * Gets batch size.
     *
     * @return the batch size
     */
    public int getBatchSize() {
        return batchSize;
    }
}

/**
 * The type Inventory system.
 */
// ============= INVENTORY SYSTEM CLASS =============
class InventorySystem {
    private Ingredient[] ingredients;
    private int ingredientCount;
    private double reorderThreshold;

    /**
     * Instantiates a new Inventory system.
     *
     * @param maxIngredients the max ingredients
     * @param threshold      the threshold
     */
    public InventorySystem(int maxIngredients, double threshold) {
        this.ingredients = new Ingredient[maxIngredients];
        this.ingredientCount = 0;
        this.reorderThreshold = threshold;
    }

    /**
     * Add ingredient boolean.
     *
     * @param ingredient the ingredient
     * @return the boolean
     */
    public boolean addIngredient(Ingredient ingredient) {
        Ingredient existing = findIngredient(ingredient.getName());
        if (existing != null) {
            existing.addQuantity(ingredient.getQuantity());
            return true;
        }

        if (ingredientCount < ingredients.length) {
            ingredients[ingredientCount] = ingredient;
            ingredientCount = ingredientCount + 1;
            return true;
        }
        return false;
    }

    /**
     * Find ingredient ingredient.
     *
     * @param name the name
     * @return the ingredient
     */
    public Ingredient findIngredient(String name) {
        for (int i = 0; i < ingredientCount; i = i + 1) {
            if (ingredients[i].getName().equals(name)) {
                return ingredients[i];
            }
        }
        return null;
    }

    /**
     * Has enough ingredients boolean.
     *
     * @param recipe          the recipe
     * @param batchMultiplier the batch multiplier
     * @return the boolean
     */
    public boolean hasEnoughIngredients(Recipe recipe, int batchMultiplier) {
        for (int i = 0; i < recipe.getIngredientCount(); i = i + 1) {
            RecipeIngredient recipeIng = recipe.getIngredientAt(i);
            Ingredient stockIng = findIngredient(recipeIng.getIngredientName());

            if (stockIng == null) {
                return false;
            }

            double needed = recipeIng.getRequiredQuantity() * batchMultiplier;
            if (stockIng.getQuantity() < needed) {
                return false;
            }
        }
        return true;
    }

    /**
     * Consume ingredients boolean.
     *
     * @param recipe          the recipe
     * @param batchMultiplier the batch multiplier
     * @return the boolean
     */
    public boolean consumeIngredients(Recipe recipe, int batchMultiplier) {
        if (!hasEnoughIngredients(recipe, batchMultiplier)) {
            return false;
        }

        for (int i = 0; i < recipe.getIngredientCount(); i = i + 1) {
            RecipeIngredient recipeIng = recipe.getIngredientAt(i);
            Ingredient stockIng = findIngredient(recipeIng.getIngredientName());
            double needed = recipeIng.getRequiredQuantity() * batchMultiplier;
            stockIng.subtractQuantity(needed);
        }
        return true;
    }

    /**
     * Check reorder needs.
     */
    public void checkReorderNeeds() {
        for (int i = 0; i < ingredientCount; i = i + 1) {
            if (ingredients[i].getQuantity() < reorderThreshold) {
                System.out.println("REORDER ALERT: " + ingredients[i].getName() +
                        " is low (" + ingredients[i].getQuantity() + " " +
                        ingredients[i].getUnit() + ")");
            }
        }
    }

    /**
     * Gets ingredient count.
     *
     * @return the ingredient count
     */
    public int getIngredientCount() {
        return ingredientCount;
    }

    /**
     * Gets ingredient at.
     *
     * @param index the index
     * @return the ingredient at
     */
    public Ingredient getIngredientAt(int index) {
        if (index >= 0 && index < ingredientCount) {
            return ingredients[index];
        }
        return null;
    }
}

/**
 * The type Production system.
 */
// ============= PRODUCTION SYSTEM CLASS =============
class ProductionSystem {
    private Container[] containers;
    private int containerCount;
    private InventorySystem inventory;
    private RecipeLibrary recipeLibrary;

    /**
     * Instantiates a new Production system.
     *
     * @param maxContainers the max containers
     * @param inv           the inv
     * @param lib           the lib
     */
    public ProductionSystem(int maxContainers, InventorySystem inv, RecipeLibrary lib) {
        this.containers = new Container[maxContainers];
        this.containerCount = 0;
        this.inventory = inv;
        this.recipeLibrary = lib;
    }

    /**
     * Add container boolean.
     *
     * @param container the container
     * @return the boolean
     */
    public boolean addContainer(Container container) {
        if (containerCount < containers.length) {
            containers[containerCount] = container;
            containerCount = containerCount + 1;
            return true;
        }
        return false;
    }

    /**
     * Find available container container.
     *
     * @return the container
     */
    public Container findAvailableContainer() {
        for (int i = 0; i < containerCount; i = i + 1) {
            if (containers[i].isClean() && !containers[i].isInUse()) {
                return containers[i];
            }
        }
        return null;
    }

    /**
     * Find container by id container.
     *
     * @param id the id
     * @return the container
     */
    public Container findContainerById(int id) {
        for (int i = 0; i < containerCount; i = i + 1) {
            if (containers[i].getContainerId() == id) {
                return containers[i];
            }
        }
        return null;
    }

    /**
     * Make batch boolean.
     *
     * @param beverageName the beverage name
     * @param servings     the servings
     * @return the boolean
     */
    public boolean makeBatch(String beverageName, int servings) {
        Recipe recipe = recipeLibrary.findRecipe(beverageName);
        if (recipe == null) {
            System.out.println("ERROR: Recipe not found for " + beverageName);
            return false;
        }

        int batchMultiplier = (servings + recipe.getBottlesProduced() - 1) / recipe.getBottlesProduced();

        if (!inventory.hasEnoughIngredients(recipe, batchMultiplier)) {
            System.out.println("ERROR: Insufficient ingredients for " + beverageName);
            return false;
        }

        Container container = findAvailableContainer();
        if (container == null) {
            System.out.println("ERROR: No clean containers available");
            return false;
        }

        if (inventory.consumeIngredients(recipe, batchMultiplier)) {
            container.startBatch(beverageName, servings);
            System.out.println("SUCCESS: Batch of " + beverageName + " (" + servings +
                    " servings) started in Container " + container.getContainerId());
            inventory.checkReorderNeeds();
            return true;
        }

        return false;
    }

    /**
     * Scenario 2: Bottle batch.
     *
     * @param containerId the container id of the vat to be bottled.
     */
    public void bottleBatch(int containerId) {
        Container container = findContainerById(containerId);
        if (container == null) {
            System.out.println("ERROR: Container not found");
        }

        if (!container.isInUse()) {
            System.out.println("ERROR: Container is not in use");
        }

        String beverage = container.getCurrentBeverage();
        int size = container.getBatchSize();
        container.finishBatch();

        System.out.println("SUCCESS: Bottled " + size + " servings of " + beverage +
                " from Container " + containerId);
        System.out.println("Container " + containerId + " is now dirty and needs cleaning");
    }

    /**
     * Scenario 3: Clean a Container; A user notifies the system that a vat or pipe has been cleaned.
     *
     * @param containerId the container id
     * @return the boolean
     */
    public boolean cleanContainer(int containerId) {
        Container container = findContainerById(containerId);
        if (container == null) {
            System.out.println("ERROR: Container not found");
            return false;
        }

        if (container.isInUse()) {
            System.out.println("ERROR: Cannot clean container while in use");
            return false;
        }

        container.markClean();
        System.out.println("SUCCESS: Container " + containerId + " has been cleaned");
        return true;
    }

    /**
     * Gets container count.
     *
     * @return the container count
     */
    public int getContainerCount() {
        return containerCount;
    }

    /**
     * Gets container at.
     *
     * @param index the index
     * @return the container at
     */
    public Container getContainerAt(int index) {
        if (index >= 0 && index < containerCount) {
            return containers[index];
        }
        return null;
    }
}

/**
 * The type Brewery control system.
 */
// ============= BREWERY CONTROL SYSTEM CLASS =============
class BreweryControlSystem {
    private InventorySystem inventory;
    private ProductionSystem production;
    private RecipeLibrary recipeLibrary;

    /**
     * Instantiates a new Brewery control system.
     */
    public BreweryControlSystem() {
        this.inventory = new InventorySystem(50, 10.0);
        this.recipeLibrary = new RecipeLibrary(20);
        this.production = new ProductionSystem(10, inventory, recipeLibrary);

        initializeContainers();
        initializeDefaultRecipes();
        initializeDefaultInventory();
    }

    private void initializeContainers() {
        for (int i = 1; i <= 5; i = i + 1) {
            production.addContainer(new Container(i));
        }
    }

    private void initializeDefaultRecipes() {
        Recipe ipa = new Recipe("IPA", 10, 24);
        ipa.addIngredient(new RecipeIngredient("Malt", 10.0, "kg"));
        ipa.addIngredient(new RecipeIngredient("Hops", 2.0, "kg"));
        ipa.addIngredient(new RecipeIngredient("Yeast", 0.5, "kg"));
        ipa.addIngredient(new RecipeIngredient("Water", 100.0, "L"));
        recipeLibrary.addRecipe(ipa);

        Recipe lager = new Recipe("Lager", 10, 24);
        lager.addIngredient(new RecipeIngredient("Malt", 8.0, "kg"));
        lager.addIngredient(new RecipeIngredient("Hops", 1.0, "kg"));
        lager.addIngredient(new RecipeIngredient("Yeast", 0.5, "kg"));
        lager.addIngredient(new RecipeIngredient("Water", 100.0, "L"));
        recipeLibrary.addRecipe(lager);
    }

    private void initializeDefaultInventory() {
        inventory.addIngredient(new Ingredient("Malt", 100.0, "kg"));
        inventory.addIngredient(new Ingredient("Hops", 50.0, "kg"));
        inventory.addIngredient(new Ingredient("Yeast", 20.0, "kg"));
        inventory.addIngredient(new Ingredient("Water", 1000.0, "L"));
    }

    /**
     * Display menu.
     */
    public void displayMenu() {
        System.out.println("\n===== BREWERY CONTROL SYSTEM =====");
        System.out.println("1. Add ingredient to inventory");
        System.out.println("2. Make batch");
        System.out.println("3. Bottle batch");
        System.out.println("4. Clean container");
        System.out.println("5. Create recipe");
        System.out.println("6. View inventory");
        System.out.println("7. View recipes");
        System.out.println("8. View containers");
        System.out.println("9. Exit");
        System.out.print("Choose option: ");
    }

    /**
     * Run.
     */
    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                handleAddIngredient(scanner);
            } else if (choice == 2) {
                handleMakeBatch(scanner);
            } else if (choice == 3) {
                handleBottleBatch(scanner);
            } else if (choice == 4) {
                handleCleanContainer(scanner);
            } else if (choice == 5) {
                handleCreateRecipe(scanner);
            } else if (choice == 6) {
                displayInventory();
            } else if (choice == 7) {
                displayRecipes();
            } else if (choice == 8) {
                displayContainers();
            } else if (choice == 9) {
                running = false;
                System.out.println("Shutting down brewery system...");
            } else {
                System.out.println("Invalid option");
            }
        }

        scanner.close();
    }

    private void handleAddIngredient(Scanner scanner) {
        System.out.print("Ingredient name: ");
        String name = scanner.nextLine();
        System.out.print("Quantity: ");
        double quantity = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Unit: ");
        String unit = scanner.nextLine();

        inventory.addIngredient(new Ingredient(name, quantity, unit));
        System.out.println("SUCCESS: Added " + quantity + " " + unit + " of " + name);
    }

    private void handleMakeBatch(Scanner scanner) {
        System.out.print("Beverage name: ");
        String beverage = scanner.nextLine();
        System.out.print("Number of servings: ");
        int servings = scanner.nextInt();
        scanner.nextLine();

        production.makeBatch(beverage, servings);
    }

    private void handleBottleBatch(Scanner scanner) {
        System.out.print("Container ID: ");
        int containerId = scanner.nextInt();
        scanner.nextLine();

        production.bottleBatch(containerId);
    }

    private void handleCleanContainer(Scanner scanner) {
        System.out.print("Container ID: ");
        int containerId = scanner.nextInt();
        scanner.nextLine();

        production.cleanContainer(containerId);
    }

    private void handleCreateRecipe(Scanner scanner) {
        System.out.print("Beverage name: ");
        String name = scanner.nextLine();
        System.out.print("Number of bottles produced: ");
        int bottles = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Number of ingredients: ");
        int numIngredients = scanner.nextInt();
        scanner.nextLine();

        Recipe recipe = new Recipe(name, numIngredients, bottles);

        for (int i = 0; i < numIngredients; i = i + 1) {
            System.out.print("Ingredient " + (i + 1) + " name: ");
            String ingName = scanner.nextLine();
            System.out.print("Quantity: ");
            double quantity = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Unit: ");
            String unit = scanner.nextLine();

            recipe.addIngredient(new RecipeIngredient(ingName, quantity, unit));
        }

        recipeLibrary.addRecipe(recipe);
        System.out.println("SUCCESS: Recipe for " + name + " added to library");
    }

    private void displayInventory() {
        System.out.println("\n===== INVENTORY =====");
        for (int i = 0; i < inventory.getIngredientCount(); i = i + 1) {
            Ingredient ing = inventory.getIngredientAt(i);
            System.out.println(ing.getName() + ": " + ing.getQuantity() + " " + ing.getUnit());
        }
    }

    private void displayRecipes() {
        System.out.println("\n===== RECIPES =====");
        for (int i = 0; i < recipeLibrary.getRecipeCount(); i = i + 1) {
            Recipe recipe = recipeLibrary.getRecipeAt(i);
            System.out.println(recipe.getBeverageName() + " (produces " +
                    recipe.getBottlesProduced() + " bottles)");
            for (int j = 0; j < recipe.getIngredientCount(); j = j + 1) {
                RecipeIngredient ing = recipe.getIngredientAt(j);
                System.out.println("  - " + ing.getIngredientName() + ": " +
                        ing.getRequiredQuantity() + " " + ing.getUnit());
            }
        }
    }

    private void displayContainers() {
        System.out.println("\n===== CONTAINERS =====");
        for (int i = 0; i < production.getContainerCount(); i = i + 1) {
            Container c = production.getContainerAt(i);
            String status = c.isInUse() ? "IN USE" : (c.isClean() ? "CLEAN" : "DIRTY");
            System.out.print("Container " + c.getContainerId() + ": " + status);
            if (c.isInUse()) {
                System.out.print(" - Brewing " + c.getCurrentBeverage() +
                        " (" + c.getBatchSize() + " servings)");
            }
            System.out.println();
        }
    }
}

/**
 * The type Brewery simulation.
 */
class BrewerySimulation {
    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        BreweryControlSystem brewery = new BreweryControlSystem();
        brewery.run();
    }
}