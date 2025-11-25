import java.util.ArrayList;

public class SortedList {

    private ArrayList<String> data = new ArrayList<>();

    public void add(String value) {
        if (data.isEmpty()) {
            data.add(value);
            return;
        }

        int index = binarySearchInsert(value);
        data.add(index, value);
    }

    // Binary search to find insertion point
    private int binarySearchInsert(String value) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = value.compareToIgnoreCase(data.get(mid));

            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;  // insertion point
    }

    // Binary search for finding item
    public int search(String value) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = value.compareToIgnoreCase(data.get(mid));

            if (cmp == 0)
                return mid;
            else if (cmp < 0)
                high = mid - 1;
            else
                low = mid + 1;
        }

        return -(low + 1);  // NOT found, return insertion index
    }

    public String toString() {
        return data.toString();
    }

    public ArrayList<String> getData() {
        return data;
    }
}
