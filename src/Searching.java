public class Searching {

    // Linear search: look at every item from the start until we find the target.
    // Returns the index where it was found, or -1 if it is not in the array.
    public static int linearSearch(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Binary search: the array MUST be sorted.
    // Look at the middle item and throw away the half that cannot contain the target.
    // Returns the index where it was found, or -1 if it is not in the array.
    public static int binarySearch(int[] data, int target) {
        int low = 0;
        int high = data.length - 1;

        while (low <= high) {
            int middle = (low + high) / 2;

            if (data[middle] == target) {
                return middle;
            } else if (data[middle] < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }
}