import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final int DEFAULT_BASE_N = 1000;
    private static final long DEFAULT_SEED = 42L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        List<Integer> searchList = SearchAlgorithms.createDefaultList();

        while (true) {
            printMenu();
            System.out.print("Your choice: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                break;
            }

            switch (input) {
                case "1": {
                    System.out.print("In the list are values 0, ..., 9; which value would you like to search with linear search? ");
                    int target = readInt(scanner);
                    boolean found = SearchAlgorithms.linearSearch(searchList, target);
                    System.out.println();
                    System.out.println(found ? "Found" : "Not found");
                    System.out.println();
                    break;
                }
                case "2": {
                    System.out.print("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
                    int target = readInt(scanner);
                    boolean found = SearchAlgorithms.binarySearch(searchList, target);
                    System.out.println();
                    System.out.println(found ? "Found" : "Not found");
                    System.out.println();
                    break;
                }
                case "3": {
                    ComparableItem[] data = generateTenRandomItems(random);
                    System.out.println();
                    System.out.println("Data set before insertion sorting:");
                    printArray(data);
                    System.out.println();
                    SortAlgorithms.insertionSort(data);
                    System.out.println("Data set after insertion sorting:");
                    printArray(data);
                    System.out.println();
                    break;
                }
                case "4": {
                    ComparableItem[] data = generateTenRandomItems(random);
                    System.out.println();
                    System.out.println("Data set before quicksort:");
                    printArray(data);
                    System.out.println();
                    SortAlgorithms.quickSort(data);
                    System.out.println("Data set after quicksort:");
                    printArray(data);
                    System.out.println();
                    break;
                }
                case "5": {
                    System.out.println();
                    PerformanceBenchmark.runAndPrintPerformance(DEFAULT_BASE_N, DEFAULT_SEED);
                    System.out.println();
                    break;
                }
                default: {
                    System.out.println("Invalid choice.");
                    System.out.println();
                    break;
                }
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("Menu of Searching and Sorting Testbed.");
        System.out.println();
        System.out.println("1)    Linear searching");
        System.out.println("2)    Binary searching");
        System.out.println("3)    n^2 type of sorting");
        System.out.println("4)    n * log(n) type of sorting");
        System.out.println("5)    Sorting performance");
        System.out.println();
        System.out.println("q/Q) Quit");
        System.out.println();
    }

    private static int readInt(Scanner scanner) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
        return 0;
    }

    private static ComparableItem[] generateTenRandomItems(Random random) {
        ComparableItem[] arr = new ComparableItem[10];
        for (int i = 0; i < 10; i++) {
            long val = random.nextInt(201) - 100L; // [-100, 100]
            arr[i] = new ComparableItem(val);
        }
        return arr;
    }

    private static void printArray(ComparableItem[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(arr[i].getValue());
        }
        System.out.println();
    }
}
