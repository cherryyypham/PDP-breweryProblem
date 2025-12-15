package main;

/**
 * The type Vat.
 */
class Vat {
    private final int vatId;
    private boolean isClean;
    private boolean isInUse;
    private String currBev;
    private int batchSize;

    /**
     * Instantiates a new Vat.
     *
     * @param vatId the vat id
     */
    public Vat(int vatId) {
        this.vatId = vatId;
        this.isClean = true;
        this.isInUse = false;
        this.currBev = "";
        this.batchSize = 0;
    }

    /**
     * Gets vat id.
     *
     * @return the vat id
     */
    public int getVatId() {
        return vatId;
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
     * Start batch.
     *
     * @param beverage the beverage
     * @param bevSize  the batch size
     */
    public void startBatch(String beverage, int bevSize) {
        isInUse = true;
        currBev = beverage;
        this.batchSize = bevSize;
    }

    /**
     * Finish batch. Reset everything and mark vat dirty.
     *
     */
    public void finishBatch() {
        isInUse = false;
        markDirty();
        currBev = "";
        batchSize = 0;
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
     * Gets current beverage.
     *
     * @return the current beverage name
     */
    public String getCurrBev() {
        return currBev;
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