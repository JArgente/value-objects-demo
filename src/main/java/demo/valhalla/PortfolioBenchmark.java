package demo.valhalla;

import java.util.SplittableRandom;
import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

/**
 * Averages the scores and percentages of a large portfolio, once per variant.
 *
 * <p>The arrays are shuffled after creation. Without that, identity objects allocated one
 * after another sit next to each other in memory, which hides the cost of following
 * pointers. Shuffled, they behave more like the objects of a long-lived service.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@State(Scope.Benchmark)
@Fork(value = 2, jvmArgsAppend = {"--enable-preview", "-Xms4g", "-Xmx4g"})
@Warmup(iterations = 3, time = 2)
@Measurement(iterations = 5, time = 2)
public class PortfolioBenchmark {

    @Param("10000000")
    int holdings;

    IdentityScore[] identityScores;
    ValueScore[] valueScores;
    IdentityPercentage[] identityPercentages;
    ValuePercentage[] valuePercentages;

    @Setup
    public void setUp() {
        var random = new SplittableRandom(42);
        identityScores = new IdentityScore[holdings];
        valueScores = new ValueScore[holdings];
        identityPercentages = new IdentityPercentage[holdings];
        valuePercentages = new ValuePercentage[holdings];

        for (int i = 0; i < holdings; i++) {
            int score = random.nextInt(101);
            float percentage = (float) random.nextDouble(100.0);
            identityScores[i] = new IdentityScore(score);
            valueScores[i] = new ValueScore(score);
            identityPercentages[i] = new IdentityPercentage(percentage);
            valuePercentages[i] = new ValuePercentage(percentage);
        }

        // Same permutation for every array, so all variants add up the same values in the same order.
        for (int i = holdings - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            swap(identityScores, i, j);
            swap(valueScores, i, j);
            swap(identityPercentages, i, j);
            swap(valuePercentages, i, j);
        }
    }

    private static <T> void swap(T[] array, int i, int j) {
        T tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }

    @Benchmark
    public double averageIdentityScore() {
        long sum = 0;
        for (IdentityScore score : identityScores) {
            sum += score.value();
        }
        return (double) sum / holdings;
    }

    @Benchmark
    public double averageValueScore() {
        long sum = 0;
        for (ValueScore score : valueScores) {
            sum += score.value();
        }
        return (double) sum / holdings;
    }

    @Benchmark
    public double averageIdentityPercentage() {
        double sum = 0;
        for (IdentityPercentage percentage : identityPercentages) {
            sum += percentage.value();
        }
        return sum / holdings;
    }

    @Benchmark
    public double averageValuePercentage() {
        double sum = 0;
        for (ValuePercentage percentage : valuePercentages) {
            sum += percentage.value();
        }
        return sum / holdings;
    }
}
