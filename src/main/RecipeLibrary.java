package main;

/**
 * The type Recipe library.
 */
class RecipeLibrary {
    private final Recipe[] recipes;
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
     * Scenario 6: Create a Recipe; add a new recipe to the recipe library.
     *
     * @param recipe the recipe
     * @return the boolean
     */
    public boolean addRecipe(Recipe recipe) {
        if (recipeCount < recipes.length) {
            recipes[recipeCount] = recipe;
            recipeCount++;
            return true;
        }
        return false;
    }

    /**
     * Find recipe in library using beverage name.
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
     * Gets recipe count in the library.
     *
     * @return the recipe count
     */
    public int getRecipeCount() {
        return recipeCount;
    }

    /**
     * Gets recipe in library using index.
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