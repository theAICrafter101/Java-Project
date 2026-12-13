import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Consumer;

public class PerformanceBenchmark {

    public static class BenchmarkResult {
        public final String algorithmName;
        public final long[] comparisons;
        public final long[] millis;

        public BenchmarkResult(String algorithmName, int steps) {
            this.algorithmName = algorithmName;
            this.comparisons = new long[steps];
            this.millis = new long[steps];
        }
    }

    public static void runAndPrintPerformance(int baseN, long seed) {
        int steps = 10;
        int[] sizes = new int[steps];
        for (int i = 0; i < steps; i++) {
            sizes[i] = baseN * (i + 1);
        }

        Map<String, Consumer<ComparableItem[]>> algorithms = new LinkedHashMap<>();
        algorithms.put("insertionSort,random", SortAlgorithms::insertionSort);
        algorithms.put("selectionSort,random", SortAlgorithms::selectionSort);
        algorithms.put("mergeSort,random", SortAlgorithms::mergeSort);
        algorithms.put("quickSort,random", SortAlgorithms::quickSort);

        List<BenchmarkResult> results = new ArrayList<>();
        Random rng = new Random(seed);

        for (Map.Entry<String, Consumer<ComparableItem[]>> entry : algorithms.entrySet()) {
            String name = entry.getKey();
            Consumer<ComparableItem[]> sorter = entry.getValue();
            BenchmarkResult res = new BenchmarkResult(name, steps);

            for (int s = 0; s < steps; s++) {
                int size = sizes[s];
                ComparableItem[] baseData = generateRandomArray(size, rng);
                ComparableItem[] copy = new ComparableItem[size];
                for (int k = 0; k < size; k++) {
                    copy[k] = new ComparableItem(baseData[k].getValue());
                }

                ComparableItem.resetComparisonCount();
                long startNs = System.nanoTime();
                sorter.accept(copy);
                long elapsedMs = (System.nanoTime() - startNs) / 1_000_000L;
                long comps = ComparableItem.getComparisonCount();

                res.comparisons[s] = comps;
                res.millis[s] = elapsedMs;
            }
            results.add(res);
        }

        // Print header row of sizes
        System.out.printf("%-34s", "");
        for (int size : sizes) {
            System.out.printf("%-14d", size);
        }
        System.out.println();

        // Print comparisons and ms rows
        for (BenchmarkResult res : results) {
            System.out.printf("%-34s", res.algorithmName + ",comparisons");
            for (long c : res.comparisons) {
                System.out.printf("%-14d", c);
            }
            System.out.println();

            System.out.printf("%-34s", res.algorithmName + ",ms");
            for (long m : res.millis) {
                System.out.printf("%-14d", m);
            }
            System.out.println();
        }
    }

    public static ComparableItem[] generateRandomArray(int size, Random rng) {
        ComparableItem[] arr = new ComparableItem[size];
        for (int i = 0; i < size; i++) {
            long val = rng.nextInt(2_000_001) - 1_000_000L;
            arr[i] = new ComparableItem(val);
        }
        return arr;
    }
}
