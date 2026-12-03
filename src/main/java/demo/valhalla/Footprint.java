package demo.valhalla;

import java.lang.management.ManagementFactory;
import java.lang.ref.Reference;

/**
 * Measures the heap used by a portfolio of N holdings for one variant.
 *
 * <p>Run each variant in its own JVM (scripts/run-footprint.sh does this) so they don't
 * interfere with each other. The figure is an approximation: heap used after building
 * the array minus heap used before, after asking for a GC each time.
 */
public final class Footprint {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println(
                    "Usage: Footprint <identity-score|value-score|identity-percentage|value-percentage> [holdings]");
            System.exit(1);
        }
        String variant = args[0];
        int holdings = args.length > 1 ? Integer.parseInt(args[1]) : 10_000_000;

        long before = usedHeap();
        Object portfolio = build(variant, holdings);
        long after = usedHeap();

        long bytes = after - before;
        System.out.printf("%-20s %6.1f bytes per holding  (%,d MB for %,d holdings)%n",
                variant, (double) bytes / holdings, bytes / (1024 * 1024), holdings);
        Reference.reachabilityFence(portfolio);
    }

    private static Object build(String variant, int holdings) {
        switch (variant) {
            case "identity-score": {
                var array = new IdentityScore[holdings];
                for (int i = 0; i < holdings; i++) array[i] = new IdentityScore(i % 101);
                return array;
            }
            case "value-score": {
                var array = new ValueScore[holdings];
                for (int i = 0; i < holdings; i++) array[i] = new ValueScore(i % 101);
                return array;
            }
            case "identity-percentage": {
                var array = new IdentityPercentage[holdings];
                for (int i = 0; i < holdings; i++) array[i] = new IdentityPercentage(i % 101);
                return array;
            }
            case "value-percentage": {
                var array = new ValuePercentage[holdings];
                for (int i = 0; i < holdings; i++) array[i] = new ValuePercentage(i % 101);
                return array;
            }
            default:
                throw new IllegalArgumentException("Unknown variant: " + variant);
        }
    }

    private static long usedHeap() {
        for (int i = 0; i < 3; i++) {
            System.gc();
        }
        return ManagementFactory.getMemoryMXBean().getHeapMemoryUsage().getUsed();
    }
}
