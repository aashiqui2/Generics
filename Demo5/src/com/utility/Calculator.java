package com.utility;

/*
    T is the GENERIC TYPE of the Calculator class.	
	"T extends Number" means:
	T can be Number or any subclass of Number.
	
	Examples:
	Calculator<Integer>
	Calculator<Double>
	Calculator<Float>
	Calculator<Long>
	
	But NOT:
	Calculator<String>
	Calculator<Character>
	
	because String and Character do not extend Number.
*/
public class Calculator<T extends Number> {

	/*
	 * Here we use the CLASS-LEVEL T.
	 * 
	 * Because T extends Number, Java knows that T is a Number. Therefore, we can
	 * use Number methods such as doubleValue().
	 */
    public double square(T num) {
        return num.doubleValue() * num.doubleValue();
    }
    
	/*
	 * IMPORTANT:
	 * This method declares ANOTHER T:
	 * 
	 * <T extends Comparable<T>>
	 * 
	 * This T is NOT the same T as the class-level T above.
	 * 
	 * This is a METHOD-LEVEL generic type parameter.
	 * 
	 * It means: "Whatever type is passed to this method must implement Comparable
	 * for that same type."
	 * 
	 * Why do we need Comparable?
	 * 
	 * Because inside this method we do:
	 * 
	 * a.compareTo(b)
	 * 
	 * Java needs to know that 'a' has a compareTo() method.
	 * 
	 * Comparable provides compareTo().
	 * 
	 * Integer implements Comparable<Integer> 
	 * Double implements Comparable<Double>
	 * Character implements Comparable<Character> 
	 * String implements Comparable<String>
	 * Employee implements Comparable<Employee>
	 * 
	 * Therefore all of these can be used with max().
	 */
    public static <T extends Comparable<T>> T max(T a, T b) {
        return (a.compareTo(b) > 0) ? a : b;
    }

}

