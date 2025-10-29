package org.datatype;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        //Primitive Data Types
        // Examples of different primitive data types in Java
        int intValue = 10;
        double doubleValue = 20.5;
        char charValue = 'A';
        boolean booleanValue = true;
        byte byteValue = 100;
        short shortValue = 30000;
        long longValue = 100000L;
        float floatValue = 10.5f;

        System.out.println("Integer Value: " + intValue);
        System.out.println("Double Value: " + doubleValue);
        System.out.println("Character Value: " + charValue);
        System.out.println("Boolean Value: " + booleanValue);
        System.out.println("Byte Value: " + byteValue);
        System.out.println("Short Value: " + shortValue);
        System.out.println("Long Value: " + longValue);
        System.out.println("Float Value: " + floatValue);

        //Non-Primitive Data Types
        // Examples of different non-primitive data types in Java
        String stringValue = "Hello, World!";
        String [] arrayString = new String[]{"Java", "Python", "C++"};
        Person person = new Person();
        Runnable runnable = new Thread();
        Level level = Level.HIGH;
        person.setName("John Doe");
        System.out.println("String Value: " + stringValue);
        System.out.println("Array of Strings: " + Arrays.stream(arrayString).toList());
        System.out.println("Person Object: " + person.getName());
        System.out.println("Runnable Object: " + runnable.getClass().getName());
        System.out.println("Enum Level: " + level);

    }
}