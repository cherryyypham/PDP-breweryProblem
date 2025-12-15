package main;

/**
 * The type Recipe.
 */
class Recipe {
    private final String beverageName;
    private final Ingredient[] recipeIngredients;
    private int ingredientCount;
    private final int portion;

    /**
     * Instantiates a new Recipe without specifying ingredient list.
     *
     * @param name           the recipe name
     * @param maxIngredients the total ingredients in the recipe
     * @param bottles        the bottles the recipe produce
     */
    public Recipe(String name, int maxIngredients, int bottles) {
        this.beverageName = name;
        this.recipeIngredients = new Ingredient[maxIngredients];
        this.ingredientCount = 0;
        this.portion = bottles;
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
     * Gets portion - number of bottles produced.
     *
     * @return the portion
     */
    public int getPortion() {
        return portion;
    }

    /**
     * Add ingredient to a recipe.
     *
     * @param recipeIngredient the ingredient to be added
     */
    public void addRecipeIngredient(Ingredient recipeIngredient) {
        recipeIngredients[ingredientCount] = recipeIngredient;
        ingredientCount++;
    }

    /**
     * Gets ingredient by index.
     *
     * @param idx the idx
     * @return the ingredient
     */
    public Ingredient getIngredientAt(int idx) {
        return recipeIngredients[idx];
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