import java.util.List;

public class GenericsDemo {
    static class Box<T> {
        private T value;

        void set(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }
    }

    static <T extends Comparable<T>> T findMax(List<T> items) {
        T max = items.get(0);
        for (T item : items) {
            if (item.compareTo(max) > 0) max = item;
        }
        return max;
    }

    static double sumNumbers(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) total += n.doubleValue();
        return total;
    }

    public static void main(String[] args) {
        Box<String> box = new Box<>();
        box.set("Generic Box");
        System.out.println("Box contains: " + box.get());
        System.out.println("Max integer: " + findMax(List.of(12, 45, 7, 89, 23)));
        System.out.println("Max string: " + findMax(List.of("Java", "Scala", "Kotlin")));
        System.out.println("Sum of numbers: " + sumNumbers(List.of(1, 2.5, 3L, 4.5)));
    }
}
