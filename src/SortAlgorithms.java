public class SortAlgorithms {

    // O(n^2): Insertion Sort
    public static void insertionSort(ComparableItem[] arr) {
        for (int i = 1; i < arr.length; i++) {
            ComparableItem key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].compareValue(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // O(n^2): Selection Sort
    public static void selectionSort(ComparableItem[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j].compareValue(arr[minIdx]) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                ComparableItem temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
            }
        }
    }

    // O(n^2): Bubble Sort
    public static void bubbleSort(ComparableItem[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j].compareValue(arr[j + 1]) > 0) {
                    ComparableItem temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    // O(n * log(n)): Quick Sort (Lomuto/Hoare-style partition)
    public static void quickSort(ComparableItem[] arr) {
        if (arr.length <= 1) {
            return;
        }
        quickSortRecursive(arr, 0, arr.length - 1);
    }

    private static void quickSortRecursive(ComparableItem[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSortRecursive(arr, low, pivotIndex - 1);
            quickSortRecursive(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(ComparableItem[] arr, int low, int high) {
        ComparableItem pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].compareValue(pivot) <= 0) {
                i++;
                ComparableItem temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        ComparableItem temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // O(n * log(n)): Merge Sort
    public static void mergeSort(ComparableItem[] arr) {
        if (arr.length <= 1) {
            return;
        }
        ComparableItem[] temp = new ComparableItem[arr.length];
        mergeSortRecursive(arr, temp, 0, arr.length - 1);
    }

    private static void mergeSortRecursive(ComparableItem[] arr, ComparableItem[] temp, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortRecursive(arr, temp, left, mid);
        mergeSortRecursive(arr, temp, mid + 1, right);
        merge(arr, temp, left, mid, right);
    }

    private static void merge(ComparableItem[] arr, ComparableItem[] temp, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (arr[i].compareValue(arr[j]) <= 0) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        for (int idx = left; idx <= right; idx++) {
            arr[idx] = temp[idx];
        }
    }
}
