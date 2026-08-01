package com.utility;

/*
   Common names:
   T → Type
   E → Element
   K → Key
   V → Value
   N → Number
*/
public class Box<T> {
	private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}
/*
 * Compile-time safety
 * No casting
 * Same class works for many types
 */

