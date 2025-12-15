package main;

import java.util.Scanner;

/**
 * Brewery System Controller:
 * Handle user inputs.
 * Coordinates between the brewery view and brewery model components.
 */
class BrewerySystem {
    private final InventorySystem inventory;
    private final ProductionSystem production;
    private final RecipeLibrary recipeLibrary;
    private final BreweryView view;
    private static final double REORDER_THRESHOLD = 80.0;

    public BrewerySystem() {
        this.inventory = new InventorySystem(50);
        this.recipeLibrary = new RecipeLibrary(20);
        this.production = new ProductionSystem(10, inventory, recipeLibrary);
        this.view = new BreweryView();

        initializeContainers();
        initializeDefaultRecipes();
        initializeDefaultInventory();
    }

    private void initializeContainers() {
        for (int i = 1; i <= 5; i++) {
            production.addVat(new Vat(i));
        }
    }

    private void initializeDefaultRecipes() {
        String malt = "some kind of malt";
        String hops = "hop pellets probably";
        String yeast = "yeast that claims it's alive";
        String water = "tap water";

        Recipe paleAle = new Recipe("Generic Pale Ale", 5, 20);
        paleAle.addRecipeIngredient(new Ingredient(malt, 4.0, "kg"));
        paleAle.addRecipeIngredient(new Ingredient("slightly fancier malt", 0.25, "kg"));
        paleAle.addRecipeIngredient(new Ingredient(hops, 40, "g"));
        paleAle.addRecipeIngredient(new Ingredient(yeast, 50, "g"));
        paleAle.addRecipeIngredient(new Ingredient(water, 25, "L"));
        recipeLibrary.addRecipe(paleAle);

        Recipe lager = new Recipe("Totally Normal Lager", 5, 20);
        lager.addRecipeIngredient(new Ingredient("lager-ish malt", 3.5, "kg"));
        lager.addRecipeIngredient(new Ingredient("mysterious adjunct flakes", 0.5, "kg"));
        lager.addRecipeIngredient(new Ingredient(hops, 30, "g"));
        lager.addRecipeIngredient(new Ingredient(yeast, 50, "g"));
        lager.addRecipeIngredient(new Ingredient(water, 25, "L"));
        recipeLibrary.addRecipe(lager);

        Recipe ipa = new Recipe("Extremely Generic IPA", 5, 20);
        ipa.addRecipeIngredient(new Ingredient(malt, 5.0, "kg"));
        ipa.addRecipeIngredient(new Ingredient("lightly confused crystal malt", 0.3, "kg"));
        ipa.addRecipeIngredient(new Ingredient(hops, 100, "g"));
        ipa.addRecipeIngredient(new Ingredient(yeast, 50, "g"));
        ipa.addRecipeIngredient(new Ingredient(water, 25, "L"));
        recipeLibrary.addRecipe(ipa);

        Recipe mead = new Recipe("Suspicious Medieval Mead", 3, 10);
        mead.addRecipeIngredient(new Ingredient("honey", 3.0, "kg"));
        mead.addRecipeIngredient(new Ingredient(water, 10, "L"));
        mead.addRecipeIngredient(new Ingredient(yeast, 20, "g"));
        recipeLibrary.addRecipe(mead);

        Recipe stout = new Recipe("Generic But Dramatic Stout", 5, 20);
        stout.addRecipeIngredient(new Ingredient("dark roasted mystery grains", 4.5, "kg"));
        stout.addRecipeIngredient(new Ingredient("chocolate malt", 0.5, "kg"));
        stout.addRecipeIngredient(new Ingredient(hops, 20, "g"));
        stout.addRecipeIngredient(new Ingredient(yeast, 50, "g"));
        stout.addRecipeIngredient(new Ingredient(water, 25, "L"));
        recipeLibrary.addRecipe(stout);
    }

    private void initializeDefaultInventory() {
        inventory.addInventoryIngredient(new Ingredient("some kind of malt", 100, "kg"));
        inventory.addInventoryIngredient(new Ingredient("hop pellets probably", 500, "g"));
        inventory.addInventoryIngredient(new Ingredient("yeast that claims it's alive", 500, "g"));
        inventory.addInventoryIngredient(new Ingredient("tap water", 1000, "L"));
        inventory.addInventoryIngredient(new Ingredient("slightly fancier malt", 100, "kg"));
        inventory.addInventoryIngredient(new Ingredient("lager-ish malt", 100, "kg"));
        inventory.addInventoryIngredient(new Ingredient("chocolate malt", 20, "kg"));
        inventory.addInventoryIngredient(new Ingredient("dark roasted mystery grains", 50, "kg"));
        inventory.addInventoryIngredient(new Ingredient("honey", 50, "kg"));
        inventory.addInventoryIngredient(new Ingredient("mysterious adjunct flakes", 30, "kg"));
        inventory.addInventoryIngredient(new Ingredient("lightly confused crystal malt", 20, "kg"));
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            view.displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> handleAddIngredient(scanner);
                case 2 -> handleMakeBatch(scanner);
                case 3 -> handleBottleBatch(scanner);
                case 4 -> handleCleanContainer(scanner);
                case 5 -> handleCreateRecipe(scanner);
                case 6 -> view.displayInventory(inventory);
                case 7 -> view.displayRecipes(recipeLibrary);
                case 8 -> view.displayContainers(production);
                case 9 -> {
                    running = false;
                    view.showShutdownMessage();
                }
                default -> view.showInvalidOptionError();
            }
        }

        scanner.close();
    }

    private void handleAddIngredient(Scanner scanner) {
        view.prompt("Ingredient name: ");
        String name = scanner.nextLine();

        Ingredient existingIngredient = inventory.findInventoryIngredient(name);

        if (existingIngredient != null) {
            // If ingredient already exists, prompt to add more quantity instead of asking for units
            view.prompt("Quantity to add: ");
            double quantity = scanner.nextDouble();
            scanner.nextLine();

            boolean success = inventory.addInventoryIngredient(
                    new Ingredient(name, quantity, existingIngredient.getUnit())
            );

            if (success) {
                view.showAddIngredientSuccess(quantity, existingIngredient.getUnit(), name);
            } else {
                view.showInventoryFullError();
            }
        } else {
            view.prompt("Quantity: ");
            double quantity = scanner.nextDouble();
            scanner.nextLine();
            view.prompt("Unit: ");
            String unit = scanner.nextLine();

            boolean success = inventory.addInventoryIngredient(new Ingredient(name, quantity, unit));

            if (success) {
                view.showAddIngredientSuccess(quantity, unit, name);
            } else {
                view.showInventoryFullError();
            }
        }
    }

    private void handleMakeBatch(Scanner scanner) {
        view.prompt("Beverage name: ");
        String beverage = scanner.nextLine();
        view.prompt("Number of servings: ");
        int servings = scanner.nextInt();
        scanner.nextLine();

        int statusCode = production.createBatch(beverage, servings);
        if (statusCode == 0) {
            // Find the vat that was just used
            Vat usedVat = null;
            for (int i = 0; i < production.getVatCount(); i++) {
                Vat vat = production.getVatAt(i);
                if (vat.isInUse() && vat.getCurrBev().equals(beverage)) {
                    usedVat = vat;
                    break;
                }
            }
            if (usedVat != null) {
                view.showCreateBatchSuccess(beverage, servings, usedVat.getVatId());
            }

            // Check for reorder needs
            String[] lowIngredients = production.checkReorderNeeds(REORDER_THRESHOLD);
            view.displayReorderAlerts(lowIngredients, inventory);
        } else {
            view.showCreateBatchError(statusCode, beverage);
        }
    }

    private void handleBottleBatch(Scanner scanner) {
        view.prompt("Container ID: ");
        int containerId = scanner.nextInt();
        scanner.nextLine();

        // Get batch info before bottling
        String[] batchInfo = production.getVatBatchInfo(containerId);

        int statusCode = production.bottleBatch(containerId);
        if (statusCode == 0 && batchInfo != null) {
            view.showBottleBatchSuccess(batchInfo[0],
                    Integer.parseInt(batchInfo[1]), containerId);
        } else {
            view.showBottleBatchError(statusCode);
        }
    }

    private void handleCleanContainer(Scanner scanner) {
        view.prompt("Container ID: ");
        int containerId = scanner.nextInt();
        scanner.nextLine();

        int statusCode = production.cleanVat(containerId);
        if (statusCode == 0) {
            view.showCleanVatSuccess(containerId);
        } else {
            view.showCleanVatError(statusCode);
        }
    }

    private void handleCreateRecipe(Scanner scanner) {
        view.prompt("Beverage name: ");
        String name = scanner.nextLine();
        view.prompt("Number of bottles produced: ");
        int bottles = scanner.nextInt();
        scanner.nextLine();
        view.prompt("Number of ingredients: ");
        int numIngredients = scanner.nextInt();
        scanner.nextLine();

        Recipe recipe = new Recipe(name, numIngredients, bottles);

        for (int i = 0; i < numIngredients; i++) {
            view.prompt("Ingredient " + (i + 1) + " name: ");
            String ingName = scanner.nextLine();
            view.prompt("Quantity: ");
            double quantity = scanner.nextDouble();
            scanner.nextLine();
            view.prompt("Unit: ");
            String unit = scanner.nextLine();

            recipe.addRecipeIngredient(new Ingredient(ingName, quantity, unit));
        }

        boolean success = recipeLibrary.addRecipe(recipe);
        if (success) {
            view.showAddRecipeSuccess(name);
        } else {
            view.showRecipeLibraryFullError();
        }
    }
}