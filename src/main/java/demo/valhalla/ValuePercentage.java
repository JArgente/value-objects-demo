package demo.valhalla;

/**
 * The same percentage as a value record (JEP 401, preview).
 *
 * <p>Fields: one float (32 bits) plus a null flag, which is more than 32 bits.
 * With the current atomicity limit it is NOT expected to be flattened:
 * this is the "catch" of the demo.
 */
public value record ValuePercentage(float value) {
    public ValuePercentage {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException("Percentage out of range: " + value);
        }
    }
}
