# Java Generics - Comprehensive Notes

**Generics** were introduced in Java 5 to enable types (classes and interfaces) to be parameters when defining classes, interfaces, and methods. Generics add **compile-time type safety** and eliminate the need for manual type casting.

---

## 1. Why Use Generics?

1. **Stronger Type Checks at Compile Time**: The Java compiler applies strict type checking to generic code and emits errors if the code violates type safety.
2. **Elimination of Casts**: Without generics, retrieving elements from collections requires explicit type casting. Generics automate type casting safely.
3. **Enabling Generic Algorithms**: Programmers can implement algorithms that work on collections of different types, are customizable, and are type safe.

---

## 2. Standard Type Parameter Naming Conventions

By convention, type parameter names are single, uppercase letters:

- `E` - Element (used extensively by the Java Collections Framework)
- `K` - Key
- `V` - Value
- `N` - Number
- `T` - Type
- `S`, `U`, `V` - 2nd, 3rd, 4th types

---

## 3. Generic Classes

A generic class is defined with a type parameter section delimited by angle brackets (`< >`) following the class name.

### Syntax & Example:
```java
public class Box<T> {
    private T content;

    public void set(T content) {
        this.content = content;
    }

    public T get() {
        return content;
    }
}

// Instantiation:
Box<String> stringBox = new Box<>();
stringBox.set("Hello Generics");
String msg = stringBox.get(); // No type casting needed!
```

---

## 4. Multiple Type Parameters

A generic class or interface can have multiple type parameters.

```java
public class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() { return key; }
    public V getValue() { return value; }
}
```

---

## 5. Generic Methods

Generic methods introduce their own type parameters, placed before the method's return type. Generic methods can exist inside both generic and non-generic classes.

```java
public class Utility {

    // Generic method to print array elements of any type T
    public static <T> void printArray(T[] elements) {
        for (T element : elements) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
```

---

## 6. Bounded Type Parameters (`extends`)

Sometimes you want to restrict the types that can be passed to a type parameter (e.g., allowing only subclasses of `Number`).

```java
// T must be a subclass of Number (Integer, Double, Long, etc.)
public class NumericCalculator<T extends Number> {
    private T number;

    public NumericCalculator(T number) {
        this.number = number;
    }

    public double square() {
        return number.doubleValue() * number.doubleValue();
    }
}
```

---

## 7. Wildcards in Generics (`?`)

In generic code, the question mark (`?`), called the **wildcard**, represents an unknown type.

### Types of Wildcards:

1. **Unbounded Wildcard (`<?>`)**: Accepts any type.
   ```java
   public static void printList(List<?> list) {
       for (Object elem : list) {
           System.out.print(elem + " ");
       }
   }
   ```

2. **Upper Bounded Wildcard (`<? extends T>`)**: Accepts `T` or any subclass of `T` (**PE** - Producer Extends: Used when reading data).
   ```java
   // Accepts List<Integer>, List<Double>, List<Float>, etc.
   public static double sumOfList(List<? extends Number> list) {
       double sum = 0.0;
       for (Number n : list) {
           sum += n.doubleValue();
       }
       return sum;
   }
   ```

3. **Lower Bounded Wildcard (`<? super T>`)**: Accepts `T` or any superclass of `T` (**CS** - Consumer Super: Used when writing/inserting data).
   ```java
   // Accepts List<Integer>, List<Number>, List<Object>
   public static void addNumbers(List<? super Integer> list) {
       list.add(10);
       list.add(20);
   }
   ```

---

## 8. Type Erasure

To enforce generics, the Java compiler applies **type erasure** to:
1. Replace all type parameters in generic types with their bounds or `Object` if the type parameters are unbounded. The produced bytecode, therefore, contains only ordinary classes, interfaces, and methods.
2. Insert type casts if necessary to preserve type safety.
3. Generate bridge methods to preserve polymorphism in extended generic types.

> [!NOTE]
> Because of Type Erasure, primitive types cannot be used as generic parameters (e.g., `List<int>` is invalid; use `List<Integer>`).
