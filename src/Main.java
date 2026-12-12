import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    runLinearSearch(scanner);
                    break;
                case "2":
                    runBinarySearch(scanner);
                    break;
                case "3":
                    runInsertionSort();
                    break;
                case "4":
                    runQuickSort();
                    break;
                case "5":
                    System.out.println("Choice 5 not implemented.");
                    break;
                case "q":
                case "Q":
                    running = false;
                    break;
                default:
                    System.out.println("Unknown choice.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void runLinearSearch(Scanner scanner) {
        int[] data = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.print("In the list are values 0, ..., 9; "
                + "which value would you like to search with linear search? ");
        String text = scanner.nextLine().trim();

        try {
            int target = Integer.parseInt(text);
            int index = Searching.linearSearch(data, target);

            System.out.println();
            if (index >= 0) {
                System.out.println("Found");
            } else {
                System.out.println("Not found");
            }
        } catch (NumberFormatException e) {
            System.out.println();
            System.out.println("That is not a number.");
        }
    }

    private static void runBinarySearch(Scanner scanner) {
        int[] data = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.print("In the list are values 0, ..., 9; "
                + "which value would you like to search with binary search? ");
        String text = scanner.nextLine().trim();

        try {
            int target = Integer.parseInt(text);
            int index = Searching.binarySearch(data, target);

            System.out.println();
            if (index >= 0) {
                System.out.println("Found");
            } else {
                System.out.println("Not found");
            }
        } catch (NumberFormatException e) {
            System.out.println();
            System.out.println("That is not a number.");
        }
    }

    private static void runInsertionSort() {
        Random random = new Random();
        int[] data = new int[10];
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(200) - 100;   // random number from -100 to 99
        }

        System.out.println();
        System.out.println("Data set before insertion sorting:");
        printArray(data);
        System.out.println();

        Sorting.insertionSort(data);

        System.out.println("Data set after insertion sorting:");
        printArray(data);
    }

    private static void printArray(int[] data) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                line.append(" ");
            }
            line.append(data[i]);
        }
        System.out.println(line);
    }

    private static void runQuickSort() {
        Random random = new Random();
        int[] data = new int[10];
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(200) - 100;   // random number from -100 to 99
        }

        System.out.println();
        System.out.println("Data set before quicksort:");
        printArray(data);
        System.out.println();

        Sorting.quickSort(data);

        System.out.println("Data set after quicksort:");
        printArray(data);
    }

    private static void printMenu() {
        System.out.println("Menu of Searching and Sorting Testbed.");
        System.out.println();
        System.out.println("1)   Linear searching");
        System.out.println("2)   Binary searching");
        System.out.println("3)   n^2 type of sorting");
        System.out.println("4)   n * log(n) type of sorting");
        System.out.println("5)   Sorting performance");
        System.out.println();
        System.out.println("q/Q) Quit");
        System.out.println();
        System.out.print("Your choice: ");
    }
}