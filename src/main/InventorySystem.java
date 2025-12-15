package main;

/**
 * The type Inventory system.
 */
class InventorySystem {
    private final Ingredient[] ingredients;
    private int ingredientCount;

    public InventorySystem(int maxIngredients) {
        this.ingredients = new Ingredient[maxIngredients];
        this.ingredientCount = 0;
    }

    /**
     * Scenario 1: Add a new ingredient or additional amount to existing ingredient.
     * @param newInventoryIngredient ingredient to add
     * @return true if successful, false if inventory is full
     */
    public boolean addInventoryIngredient(Ingredient newInventoryIngredient) {
        Ingredient existingIng = findInventoryIngredient(newInventoryIngredient.getName());
        if (existingIng != null) {
            existingIng.addQuantity(newInventoryIngredient.getQuantity());
            return true;
        }
        if (ingredientCount < ingredients.length) {
            ingredients[ingredientCount] = newInventoryIngredient;
            ingredientCount++;
            return true;
        }
        return false;
    }

    /**
     * Find ingredient by name.
     * @param name the ingredient name
     * @return the ingredient, or null if not found
     */
    public Ingredient findInventoryIngredient(String name) {
        for (int i = 0; i < ingredientCount; i++) {
            if (ingredients[i].getName().equals(name)) {
                return ingredients[i];
            }
        }
        return null;
    }

    /**
     * Check if inventory has enough ingredients for a recipe.
     * @param recipe the recipe
     * @param batchMultiplier number of recipe batches needed
     * @return true if sufficient ingredients available
     */
    public boolean hasEnoughIngredients(Recipe recipe, int batchMultiplier) {
        for (int i = 0; i < recipe.getIngredientCount(); i++) {
            Ingredient recipeIng = recipe.getIngredientAt(i);
            Ingredient stockIng = findInventoryIngredient(recipeIng.getName());

            double neededAmount = recipeIng.getQuantity() * batchMultiplier;
            if (stockIng == null || stockIng.getQuantity() < neededAmount) {
                return false;
            }
        }
        return true;
    }

    /**
     * Check if inventory lacks sufficient ingredients for a recipe.
     * @param recipe the recipe
     * @param batchMultiplier number of recipe batches needed
     * @return true if ingredients are insufficient
     */
    public boolean hasInsufficientIngredients(Recipe recipe, int batchMultiplier) {
        return !hasEnoughIngredients(recipe, batchMultiplier);
    }

    /**
     * Consume ingredients for a recipe batch.
     * @param recipe the recipe
     * @param batchMultiplier number of recipe batches
     * @return true if ingredients were consumed, false if insufficient
     */
    public boolean consumeIngredients(Recipe recipe, int batchMultiplier) {
        if (!hasEnoughIngredients(recipe, batchMultiplier)) {
            return false;
        }

        for (int i = 0; i < recipe.getIngredientCount(); i++) {
            Ingredient recipeIng = recipe.getIngredientAt(i);
            Ingredient stockIng = findInventoryIngredient(recipeIng.getName());
            double neededAmount = recipeIng.getQuantity() * batchMultiplier;
            stockIng.subtractQuantity(neededAmount);
        }
        return true;
    }

    public int getIngredientCount() {
        return ingredientCount;
    }

    public Ingredient getIngredientAt(int index) {
        if (index >= 0 && index < ingredientCount) {
            return ingredients[index];
        }
        return null;
    }
}