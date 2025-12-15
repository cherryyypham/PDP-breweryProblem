package main;

/**
 * Handles all user interface operations.
 */
class BreweryView {
    String divider = "===============================================";
    String genError = "ERROR";

    /**
     * Display the main menu for user inputs.
     */
    public void displayMenu() {
        System.out.println("============= BREWERY SYSTEM MENU =============");
        System.out.println("1. Add Ingredient to Inventory");
        System.out.println("2. Make Batch");
        System.out.println("3. Bottle Batch");
        System.out.println("4. Clean Container");
        System.out.println("5. Create Recipe");
        System.out.println("6. View Inventory");
        System.out.println("7. View Recipes");
        System.out.println("8. View Containers");
        System.out.println("9. Exit");
        System.out.println(divider);
        System.out.print("Enter your choice: ");
    }

    /**
     * Display success message for adding ingredient.
     *
     * @param quantity the quantity added
     * @param unit     the unit of measurement
     * @param name     the ingredient name
     */
    public void showAddIngredientSuccess(double quantity, String unit, String name) {
        System.out.println("SUCCESS: Added " + quantity + " " + unit + " of " + name);
    }

    /**
     * Display error when inventory is full.
     */
    public void showInventoryFullError() {
        System.out.println("ERROR: Inventory is full. Cannot add more ingredients.");
    }

    /**
     * Display success message for creating batch.
     *
     * @param beverageName the beverage name
     * @param batchSize    the batch size
     * @param vatId        the vat ID
     */
    public void showCreateBatchSuccess(String beverageName, int batchSize, int vatId) {
        System.out.println("SUCCESS: Batch of " + beverageName + " (" + batchSize +
                " servings) started in Vat " + vatId);
    }

    /**
     * Display error based on status code from createBatch.
     *
     * @param statusCode the status code (1=recipe not found, 2=insufficient ingredients, 3=no vats)
     * @param beverageName the beverage name
     */
    public void showCreateBatchError(int statusCode, String beverageName) {
        switch (statusCode) {
            case 1 -> System.out.println("ERROR: Recipe not found for '" + beverageName + "'");
            case 2 -> System.out.println("ERROR: Insufficient ingredients for '" + beverageName + "'");
            case 3 -> System.out.println("ERROR: No clean vats available");
            default -> System.out.println(genError);
        }
    }

    /**
     * Display success message for bottling batch.
     *
     * @param beverageName the beverage name
     * @param batchSize    the batch size
     * @param vatId        the vat ID
     */
    public void showBottleBatchSuccess(String beverageName, int batchSize, int vatId) {
        System.out.println("SUCCESS: Bottled " + batchSize + " servings of " + beverageName +
                " from Vat " + vatId);
        System.out.println("  Note: Vat " + vatId + " is now dirty and needs cleaning");
    }

    /**
     * Display error for bottling batch.
     *
     * @param statusCode the status code (1=vat not found, 2=vat not in use)
     */
    public void showBottleBatchError(int statusCode) {
        switch (statusCode) {
            case 1 -> System.out.println("ERROR: Vat not found");
            case 2 -> System.out.println("ERROR: Vat is not currently in use");
            default -> System.out.println(genError);
        }
    }

    /**
     * Display success message for cleaning vat.
     *
     * @param vatId the vat ID
     */
    public void showCleanVatSuccess(int vatId) {
        System.out.println("SUCCESS: Vat " + vatId + " has been cleaned");
    }

    /**
     * Display error for cleaning vat.
     *
     * @param statusCode the status code (1=vat not found, 2=vat in use)
     */
    public void showCleanVatError(int statusCode) {
        switch (statusCode) {
            case 1 -> System.out.println("ERROR: Vat not found");
            case 2 -> System.out.println("ERROR: Cannot clean vat while it is in use");
            default -> System.out.println(genError);
        }
    }

    /**
     * Display success message for adding recipe.
     *
     * @param recipeName the recipe name
     */
    public void showAddRecipeSuccess(String recipeName) {
        System.out.println("SUCCESS: Recipe for '" + recipeName + "' added to library");
    }

    /**
     * Display error when recipe library is full.
     */
    public void showRecipeLibraryFullError() {
        System.out.println("ERROR: Recipe library is full. Cannot add more recipes.");
    }

    /**
     * Display inventory contents.
     *
     * @param inventory the inventory system
     */
    public void displayInventory(InventorySystem inventory) {
        System.out.println("\n================= INVENTORY ==================");
        if (inventory.getIngredientCount() == 0) {
            System.out.println("  (empty)");
        } else {
            for (int i = 0; i < inventory.getIngredientCount(); i++) {
                Ingredient ing = inventory.getIngredientAt(i);
                System.out.printf("  %-30s : %8.2f %s%n",
                        ing.getName(), ing.getQuantity(), ing.getUnit());
            }
        }
        System.out.println(divider);
    }

    /**
     * Display all recipes in library.
     *
     * @param recipeLibrary the recipe library
     */
    public void displayRecipes(RecipeLibrary recipeLibrary) {
        System.out.println("\n================== RECIPES ====================");
        if (recipeLibrary.getRecipeCount() == 0) {
            System.out.println("  (no recipes)");
        } else {
            for (int i = 0; i < recipeLibrary.getRecipeCount(); i++) {
                Recipe recipe = recipeLibrary.getRecipeAt(i);
                System.out.println("\n" + (i + 1) + ". " + recipe.getBeverageName() +
                        " (produces " + recipe.getPortion() + " bottles)");
                System.out.println("   Ingredients:");
                for (int j = 0; j < recipe.getIngredientCount(); j++) {
                    Ingredient ing = recipe.getIngredientAt(j);
                    System.out.printf("     - %-25s : %6.2f %s%n",
                            ing.getName(), ing.getQuantity(), ing.getUnit());
                }
            }
        }
        System.out.println(divider);
    }

    /**
     * Display all vats and their status.
     *
     * @param production the production system
     */
    public void displayContainers(ProductionSystem production) {
        System.out.println("\n================= CONTAINERS =================");
        if (production.getVatCount() == 0) {
            System.out.println("  (no containers)");
        } else {
            for (int i = 0; i < production.getVatCount(); i++) {
                Vat vat = production.getVatAt(i);
                String status;
                if (vat.isInUse()) {
                    status = "IN USE";
                } else if (vat.isClean()) {
                    status = "CLEAN";
                } else {
                    status = "DIRTY";
                }
                System.out.print("  Vat " + vat.getVatId() + ": " + status);
                if (vat.isInUse()) {
                    System.out.print(" - Brewing " + vat.getCurrBev() +
                            " (" + vat.getBatchSize() + " servings)");
                }
                System.out.println();
            }
        }
        System.out.println(divider);
    }

    /**
     * Display reorder alerts.
     *
     * @param lowIngredients array of ingredient names that need reordering
     * @param inventory the inventory system to get quantities
     */
    public void displayReorderAlerts(String[] lowIngredients, InventorySystem inventory) {
        if (lowIngredients.length > 0) {
            System.out.println("\nTHE FOLLOWING ITEMS ARE REORDERED:");
            for (String name : lowIngredients) {
                Ingredient ing = inventory.findInventoryIngredient(name);
                if (ing != null) {
                    System.out.printf("  - %s (%.2f %s remaining)%n",
                            ing.getName(), ing.getQuantity(), ing.getUnit());
                }
            }
        }
    }

    /**
     * Display invalid option error.
     */
    public void showInvalidOptionError() {
        System.out.println("ERROR: Invalid option. Please try again.");
    }

    /**
     * Display shutdown message.
     */
    public void showShutdownMessage() {
        System.out.println("\nShutting down brewery system. Goodbye!");
    }

    /**
     * Display prompt for user input.
     *
     * @param prompt the prompt message
     */
    public void prompt(String prompt) {
        System.out.print(prompt);
    }
}