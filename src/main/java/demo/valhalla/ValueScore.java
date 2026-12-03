package demo.valhalla;

/**
 * The same score as a value record (JEP 401, preview).
 *
 * <p>Fields: one int (32 bits) plus a null flag, so it fits in 64 bits
 * and is a candidate for flattening.
 */
public value record ValueScore(int value) {
    public ValueScore {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException("Score out of range: " + value);
        }
    }
}
