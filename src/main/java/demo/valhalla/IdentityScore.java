package demo.valhalla;

/** An ESG-style score from 0 to 100, as an ordinary (identity) record. */
public record IdentityScore(int value) {
    public IdentityScore {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException("Score out of range: " + value);
        }
    }
}
