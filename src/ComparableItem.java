public class ComparableItem implements Comparable<ComparableItem> {
    private static long comparisonCount = 0L;
    private final long value;

    public ComparableItem(long value) {
        this.value = value;
    }

    public long getValue() {
        return value;
    }

    public static long getComparisonCount() {
        return comparisonCount;
    }

    public static void resetComparisonCount() {
        comparisonCount = 0L;
    }

    public int compareValue(ComparableItem other) {
        comparisonCount++;
        return Long.compare(this.value, other.value);
    }

    @Override
    public int compareTo(ComparableItem other) {
        return compareValue(other);
    }

    @Override
    public String toString() {
        return Long.toString(value);
    }
}
