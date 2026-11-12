package ua.opnu;

import java.util.Objects;
import java.util.function.Predicate;

public class Filter {
    private Filter() {
    }

    public static <T> T[] filter(T[] input, Predicate<? super T> predicate) {
        Objects.requireNonNull(input, "Масив не може бути null");
        Objects.requireNonNull(predicate, "Предикат не може бути null");

        T[] result = input.clone();

        int counter = 0;
        for (T element : input) {
            if (predicate.test(element)) {
                result[counter++] = element;
            }
        }

        return java.util.Arrays.copyOf(result, counter);
    }
}
