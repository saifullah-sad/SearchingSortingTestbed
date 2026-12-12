public class CountedNumber implements Comparable<CountedNumber> {

    // One counter shared by ALL CountedNumber objects
    private static long comparisonCount = 0;

    private final long value;

    public CountedNumber(long value) {
        this.value = value;
    }

    public long getValue() {
        return value;
    }

    public static void resetCount() {
        comparisonCount = 0;
    }

    public static long getCount() {
        return comparisonCount;
    }

    // Every time two items are compared, the shared counter goes up by one
    @Override
    public int compareTo(CountedNumber other) {
        comparisonCount++;
        return Long.compare(this.value, other.value);
    }
}