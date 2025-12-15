package main;

/**
 * The type Ingredient.
 */
class Ingredient {
    private final String name;
    private double quantity;
    private final String unit;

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
     * Add an extra amount to existing ingredient.
     *
     * @param amount the extra amount to be added to the original stock quantity
     */
    public void addQuantity(double amount) {
        this.quantity += amount;
    }

    /**
     * Subtract an amount from existing ingredient.
     *
     * @param amount the amount to be subtracted from the original stock quantity
     */
    public void subtractQuantity(double amount) {
        this.quantity -= amount;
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
}