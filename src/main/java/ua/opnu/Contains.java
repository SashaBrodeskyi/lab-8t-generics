package ua.opnu;

public class Contains {
    private Contains() {
    }

    public static <T extends Comparable<? super T>, V extends T> boolean contains(
            T[] array, V element) {
        for (T item : array) {
            if (item == null ? element == null : item.compareTo(element) == 0) {
                return true;
            }
        }
        return false;
    }
}
