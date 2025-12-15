package main;

/**
 * Methods for supervising the creation, movement, and condition of beer from beginning to bottling.
 */
class ProductionSystem {
    private final Vat[] vats;
    private int vatCount;
    private final InventorySystem inventory;
    private final RecipeLibrary library;

    /**
     * Instantiates a new Production system.
     *
     * @param maxVats the max vats
     * @param inv     the inv
     * @param lib     the lib
     */
    public ProductionSystem(int maxVats, InventorySystem inv, RecipeLibrary lib) {
        this.vats = new Vat[maxVats];
        this.vatCount = 0;
        this.inventory = inv;
        this.library = lib;
    }

    /**
     * Add a vat to the production system.
     *
     * @param vat the vat to add
     * @return true if successful, false if array is full
     */
    public boolean addVat(Vat vat) {
        if (vatCount < vats.length) {
            vats[vatCount] = vat;
            vatCount++;
            return true;
        }
        return false;
    }

    /**
     * Find an available (clean and not in use) vat.
     *
     * @return the first available vat, or null if none available
     */
    public Vat findAvailableVat() {
        for (int i = 0; i < vatCount; i++) {
            if (vats[i].isClean() && !vats[i].isInUse()) {
                return vats[i];
            }
        }
        return null;
    }

    /**
     * Find vat by ID.
     *
     * @param id the vat ID
     * @return the vat with matching ID, or null if not found
     */
    public Vat findVatById(int id) {
        for (int i = 0; i < vatCount; i++) {
            if (vats[i].getVatId() == id) {
                return vats[i];
            }
        }
        return null;
    }

    /**
     * Scenario 4: Create a batch of beverage.
     *
     * @param beverageName the beverage name
     * @param batchSize    the number of servings
     * @return status code: 0=success, 1=recipe not found, 2=insufficient ingredients, 3=no clean vats
     */
    public int createBatch(String beverageName, int batchSize) {
        Recipe recipe = library.findRecipe(beverageName);
        if (recipe == null) {
            return 1;
        }

        int batchMultiplier = (batchSize + recipe.getPortion() - 1) / recipe.getPortion();

        if (inventory.hasInsufficientIngredients(recipe, batchMultiplier)) {
            return 2;
        }

        Vat vat = findAvailableVat();
        if (vat == null) {
            return 3;
        }

        if (inventory.consumeIngredients(recipe, batchMultiplier)) {
            vat.startBatch(beverageName, batchSize);
            return 0;
        }

        return 2;
    }

    /**
     * Bottle a batch from a vat.
     *
     * @param vatId the vat ID
     * @return status code: 0=success, 1=vat not found, 2=vat not in use
     */
    public int bottleBatch(int vatId) {
        Vat vat = findVatById(vatId);
        if (vat == null) {
            return 1;
        }

        if (!vat.isInUse()) {
            return 2;
        }

        vat.finishBatch();
        return 0;
    }

    /**
     * Clean a vat.
     *
     * @param vatId the vat ID
     * @return status code: 0=success, 1=vat not found, 2=vat in use
     */
    public int cleanVat(int vatId) {
        Vat vat = findVatById(vatId);
        if (vat == null) {
            return 1;
        }

        if (vat.isInUse()) {
            return 2;
        }

        vat.markClean();
        return 0;
    }

    /**
     * Get batch information from a vat.
     *
     * @param vatId the vat ID
     * @return array with [beverageName, batchSize] or null if vat not found/in use
     */
    public String[] getVatBatchInfo(int vatId) {
        Vat vat = findVatById(vatId);
        if (vat == null || !vat.isInUse()) {
            return new String[0];
        }
        return new String[]{vat.getCurrBev(), String.valueOf(vat.getBatchSize())};
    }

    /**
     * Check which ingredients need reordering based on threshold.
     *
     * @param threshold the quantity threshold
     * @return array of ingredient names that are below threshold
     */
    public String[] checkReorderNeeds(double threshold) {
        int lowCount = 0;
        String[] tempNames = new String[inventory.getIngredientCount()];

        for (int i = 0; i < inventory.getIngredientCount(); i++) {
            Ingredient ing = inventory.getIngredientAt(i);
            if (ing.getQuantity() < threshold) {
                tempNames[lowCount] = ing.getName();
                lowCount++;
                reorderIngredients(ing);
            }
        }
        String[] result = new String[lowCount];
        System.arraycopy(tempNames, 0, result, 0, lowCount);
        return result;
    }

    /**
     * Reorder ingredients.
     *
     * @param ingredient the ingredient to be reordered
     */
    public void reorderIngredients(Ingredient ingredient) {
        ingredient.addQuantity(100);
    }

    /**
     * Gets vat count.
     *
     * @return the vat count
     */
    public int getVatCount() {
        return vatCount;
    }

    /**
     * Gets vat at.
     *
     * @param index the index
     * @return the vat at
     */
    public Vat getVatAt(int index) {
        if (index >= 0 && index < vatCount) {
            return vats[index];
        }
        return null;
    }
}