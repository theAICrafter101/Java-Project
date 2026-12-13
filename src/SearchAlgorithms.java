import java.util.ArrayList;
import java.util.List;

public class SearchAlgorithms {

    public static List<Integer> createDefaultList() {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i <= 9; i++) {
            list.add(i);
        }
        return list;
    }

    // 1p: Linear search
    public static boolean linearSearch(List<Integer> list, int target) {
        for (int item : list) {
            if (item == target) {
                return true;
            }
        }
        return false;
    }

    // 2p: Binary search (assumes sorted list)
    public static boolean binarySearch(List<Integer> sortedList, int target) {
        int left = 0;
        int right = sortedList.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midVal = sortedList.get(mid);

            if (midVal == target) {
                return true;
            } else if (midVal < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}
