package ua.opnu;

public class MyOptional<T> {
    private final T value;
    private final boolean present;

    public MyOptional() {
        this.value = null;
        this.present = false;
    }

    public MyOptional(T value) {
        if (value == null) {
            throw new IllegalArgumentException("MyOptional не приймає null");
        }
        this.value = value;
        this.present = true;
    }

    public boolean isPresent() {
        return present;
    }

    public boolean isEmpty() {
        return !isPresent();
    }

    public T get() {
        if (!present) {
            throw new IllegalStateException("MyOptional не містить значення");
        }
        return value;
    }

    public T orElse(T defaultValue) {
        if (!present) {
            return defaultValue;
        }
        return value;
    }

    @Override
    public String toString() {
        if (!present) {
            return "MyOptional[empty]";
        }
        return "MyOptional[value=" + value + "]";
    }
}
