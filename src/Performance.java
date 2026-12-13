import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class Performance {

    private static final int BASE_SIZE = 1000;
    private static final int STEPS = 10;

    public static void run() {
        String[] names = {"bubbleSort", "selectionSort", "quickSort", "mergeSort"};

        List<Consumer<CountedNumber[]>> sorters = List.of(
                GenericSorting::bubbleSort,
                GenericSorting::selectionSort,
                GenericSorting::quickSort,
                GenericSorting::mergeSort
        );

        long[][] comparisons = new long[names.length][STEPS];
        long[][] millis = new long[names.length][STEPS];
        Random random = new Random();

        for (int step = 0; step < STEPS; step++) {
            int size = BASE_SIZE * (step + 1);

            // one random data set, used by all four algorithms
            CountedNumber[] original = new CountedNumber[size];
            for (int i = 0; i < size; i++) {
                original[i] = new CountedNumber(random.nextInt(1_000_000));
            }

            for (int a = 0; a < names.length; a++) {
                CountedNumber[] data = Arrays.copyOf(original, size);

                CountedNumber.resetCount();
                long start = System.nanoTime();
                sorters.get(a).accept(data);
                long end = System.nanoTime();

                comparisons[a][step] = CountedNumber.getCount();
                millis[a][step] = (end - start) / 1_000_000;

                if (!isSorted(data)) {
                    System.out.println("ERROR: " + names[a] + " did not sort correctly!");
                }
            }
        }

        // header line: the data sizes
        StringBuilder header = new StringBuilder();
        for (int step = 0; step < STEPS; step++) {
            header.append("\t").append(BASE_SIZE * (step + 1));
        }
        System.out.println(header);

        // two lines for every algorithm: comparisons and ms
        for (int a = 0; a < names.length; a++) {
            printRow(names[a] + ",random,comparisons", comparisons[a]);
            printRow(names[a] + ",random,ms", millis[a]);
        }
    }

    private static void printRow(String label, long[] values) {
        StringBuilder line = new StringBuilder(label);
        for (long value : values) {
            line.append("\t").append(value);
        }
        System.out.println(line);
    }

    // Checks the order using getValue(), so these checks are NOT counted as comparisons
    private static boolean isSorted(CountedNumber[] data) {
        for (int i = 1; i < data.length; i++) {
            if (data[i - 1].getValue() > data[i].getValue()) {
                return false;
            }
        }
        return true;
    }
}