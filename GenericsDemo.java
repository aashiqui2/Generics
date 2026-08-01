/**
 * Comprehensive Demonstration of Java Generics:
 * 1. Generic Classes (Single & Multiple Type Parameters)
 * 2. Generic Methods
 * 3. Bounded Type Parameters (<T extends Number>)
 * 4. Wildcards (Unbounded, Upper Bounded, Lower Bounded)
 */
import java.util.ArrayList;
import java.util.List;

// 1. Generic Class with Single Type Parameter T
class Container<T> {
    private T item;

    public Container(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }

    public void setItem(T item) {
        this.item = item;
    }
}

// 2. Generic Class with Multiple Type Parameters (Key-Value Pair)
class KeyValuePair<K, V> {
    private K key;
    private V value;

    public KeyValuePair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public void displayPair() {
        System.out.println("Key: " + key + " (" + key.getClass().getSimpleName() + ") | Value: " 
                + value + " (" + value.getClass().getSimpleName() + ")");
    }
}

// 3. Class with Bounded Type Parameter (<T extends Number>)
class NumericStats<T extends Number> {
    private T[] numbers;

    public NumericStats(T[] numbers) {
        this.numbers = numbers;
    }

    public double calculateAverage() {
        double sum = 0.0;
        for (T num : numbers) {
            sum += num.doubleValue(); // doubleValue() available via Number bound
        }
        return sum / numbers.length;
    }
}

public class GenericsDemo {

    // 4. Generic Method
    public static <E> void printArrayElements(E[] array) {
        System.out.print("[ ");
        for (E element : array) {
            System.out.print(element + " ");
        }
        System.out.println("]");
    }

    // 5. Upper Bounded Wildcard (<? extends Number>) - Reading numerical data
    public static double sumOfNumberList(List<? extends Number> list) {
        double total = 0.0;
        for (Number number : list) {
            total += number.doubleValue();
        }
        return total;
    }

    // 6. Lower Bounded Wildcard (<? super Integer>) - Writing data safely
    public static void addIntegersToList(List<? super Integer> list) {
        list.add(100);
        list.add(200);
        list.add(300);
    }

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      JAVA GENERICS DEMONSTRATION        ");
        System.out.println("=========================================");

        // --- Demo 1: Generic Container ---
        System.out.println("--- 1. Generic Class (Container<T>) ---");
        Container<String> stringContainer = new Container<>("Generics in Java");
        Container<Integer> intContainer = new Container<>(2026);

        System.out.println("String Content : " + stringContainer.getItem());
        System.out.println("Integer Content: " + intContainer.getItem());

        // --- Demo 2: Multiple Type Parameters ---
        System.out.println("\n--- 2. Key-Value Pair (Pair<K, V>) ---");
        KeyValuePair<String, Double> productPrice = new KeyValuePair<>("Laptop", 1299.99);
        KeyValuePair<Integer, String> userRecord = new KeyValuePair<>(101, "Aashiq");
        productPrice.displayPair();
        userRecord.displayPair();

        // --- Demo 3: Generic Method ---
        System.out.println("\n--- 3. Generic Method ---");
        String[] colors = {"Red", "Green", "Blue"};
        Double[] decimalNums = {1.1, 2.2, 3.3, 4.4};

        System.out.print("Colors Array  : ");
        printArrayElements(colors);

        System.out.print("Decimals Array: ");
        printArrayElements(decimalNums);

        // --- Demo 4: Bounded Type Parameter ---
        System.out.println("\n--- 4. Bounded Type Parameter (<T extends Number>) ---");
        Integer[] intScores = {80, 90, 85, 95};
        NumericStats<Integer> stats = new NumericStats<>(intScores);
        System.out.println("Average Score: " + stats.calculateAverage());

        // --- Demo 5: Wildcards (Upper & Lower Bounded) ---
        System.out.println("\n--- 5. Wildcards (Upper & Lower Bounded) ---");
        List<Double> doubleList = List.of(10.5, 20.5, 30.0);
        System.out.println("Sum of List<? extends Number>: " + sumOfNumberList(doubleList));

        List<Number> numList = new ArrayList<>();
        addIntegersToList(numList); // List<? super Integer> accepts List<Number>
        System.out.println("List<? super Integer> elements: " + numList);

        System.out.println("=========================================");
    }
}
