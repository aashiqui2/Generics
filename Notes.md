# What is GENERIC class?
  A generic class is a class that is defined with one or more type parameters . These type parameters can be used to specify the type of data that the class will work with , allowing the class to be reused with different data types.

```java 
public class Record<E>{
    private E[] items;

    private void addItem(E item){

    }
    public E getItem(int index)
    {

    }
}
``` 
E can be replaced by any data Types.

# What is Wrapper class ?
   A wrapper class is a class that is used to represent a primitive data types as an Object.

# What is Generic method ?
   A generic method is a method that is defined with one or more type parameters, similar to a generic class. But important thing is that it can exist in a non-generic class also.

```java 
public class GenericClass<E>{
    public void simpleMethod(int item)
    {

    }
    public void nonGenericMethod(E item)
    {

    }
    public <T> void geneicMethod(T item)
    {

    }
}
```

```java
public class NonGenericClass{
    public void simpleMethod(int item)
    {

    }
    public <T> void genericMethod(T item)
    {

    }
}
```
# Wild cards In Genrics

