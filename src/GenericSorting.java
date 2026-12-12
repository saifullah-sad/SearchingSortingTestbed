public class GenericSorting {

    // ---------- n^2 sorts ----------

    // Selection sort: find the smallest item in the unsorted part and put it first.
    public static <T extends Comparable<T>> void selectionSort(T[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < data.length; j++) {
                if (data[j].compareTo(data[min]) < 0) {
                    min = j;
                }
            }
            swap(data, i, min);
        }
    }

    // Bubble sort: compare neighbours and swap them if they are in the wrong order.
    public static <T extends Comparable<T>> void bubbleSort(T[] data) {
        for (int end = data.length - 1; end > 0; end--) {
            for (int j = 0; j < end; j++) {
                if (data[j].compareTo(data[j + 1]) > 0) {
                    swap(data, j, j + 1);
                }
            }
        }
    }

    // ---------- n * log(n) sorts ----------

    // Quicksort: pick a pivot, smaller items go left, bigger go right, repeat on both parts.
    public static <T extends Comparable<T>> void quickSort(T[] data) {
        quickSort(data, 0, data.length - 1);
    }

    private static <T extends Comparable<T>> void quickSort(T[] data, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(data, low, high);
            quickSort(data, low, pivotIndex - 1);
            quickSort(data, pivotIndex + 1, high);
        }
    }

    private static <T extends Comparable<T>> int partition(T[] data, int low, int high) {
        T pivot = data[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (data[j].compareTo(pivot) <= 0) {
                i++;
                swap(data, i, j);
            }
        }
        swap(data, i + 1, high);
        return i + 1;
    }

    // Merge sort: split in two halves, sort each half, then merge them together.
    public static <T extends Comparable<T>> void mergeSort(T[] data) {
        T[] temp = data.clone();
        mergeSort(data, temp, 0, data.length - 1);
    }

    private static <T extends Comparable<T>> void mergeSort(T[] data, T[] temp, int low, int high) {
        if (low >= high) {
            return;
        }
        int middle = (low + high) / 2;
        mergeSort(data, temp, low, middle);
        mergeSort(data, temp, middle + 1, high);
        merge(data, temp, low, middle, high);
    }

    private static <T extends Comparable<T>> void merge(T[] data, T[] temp, int low, int middle, int high) {
        for (int k = low; k <= high; k++) {
            temp[k] = data[k];
        }
        int i = low;
        int j = middle + 1;
        int k = low;

        while (i <= middle && j <= high) {
            if (temp[i].compareTo(temp[j]) <= 0) {
                data[k++] = temp[i++];
            } else {
                data[k++] = temp[j++];
            }
        }
        while (i <= middle) {
            data[k++] = temp[i++];
        }
    }

    // ---------- helper ----------

    private static <T> void swap(T[] data, int a, int b) {
        T temp = data[a];
        data[a] = data[b];
        data[b] = temp;
    }
}