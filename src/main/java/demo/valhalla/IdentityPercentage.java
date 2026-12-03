package demo.valhalla;

/** A percentage from 0 to 100, as an ordinary (identity) record. */
public record IdentityPercentage(float value) {
    public IdentityPercentage {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException("Percentage out of range: " + value);
        }
    }
}
