# Wrapper Classes - Java Program

This project demonstrates the use of Wrapper Classes in Java, including auto-boxing, auto-unboxing, boxing, unboxing, and parsing operations.

## Project Overview

Wrapper classes in Java are used to convert primitive data types into objects. They are part of the `java.lang` package and provide methods to convert primitive types to objects and vice versa.

## Files

### 1. **AutoBoxingProgram.java**
Demonstrates automatic conversion of primitive values to their corresponding wrapper class objects. Java automatically wraps the primitive value in a wrapper object.

### 2. **AutoUnBoxingProgram.java**
Demonstrates automatic conversion of wrapper class objects back to their primitive values. Java automatically unboxes the wrapper object to get the primitive value.

### 3. **BoxingProgram.java**
Demonstrates manual boxing - explicitly converting primitive values to wrapper class objects using constructor methods.

### 4. **UnBoxingProgram.java**
Demonstrates manual unboxing - explicitly converting wrapper class objects back to primitive values using methods like `intValue()`, `doubleValue()`, etc.

### 5. **ParseMethodForStringToPrimitiveValues.java**
Demonstrates parsing string values to primitive data types using parse methods like `Integer.parseInt()`, `Double.parseDouble()`, etc.

## Wrapper Classes Covered

- `Integer` - wrapper for `int`
- `Double` - wrapper for `double`
- `Boolean` - wrapper for `boolean`
- `Character` - wrapper for `char`
- `Long` - wrapper for `long`
- `Float` - wrapper for `float`
- `Byte` - wrapper for `byte`
- `Short` - wrapper for `short`

## How to Run

1. Compile the Java files:
   ```bash
   javac *.java
   ```

2. Run individual programs:
   ```bash
   java AutoBoxingProgram
   java AutoUnBoxingProgram
   java BoxingProgram
   java UnBoxingProgram
   java ParseMethodForStringToPrimitiveValues
   ```

## Key Concepts

### Auto-Boxing
Automatic conversion of primitive type to its wrapper class object.
```java
Integer obj = 10;  // auto-boxing
```

### Auto-Unboxing
Automatic conversion of wrapper class object to its primitive type.
```java
int num = obj;  // auto-unboxing
```

### Manual Boxing
Explicitly creating wrapper class objects.
```java
Integer obj = new Integer(10);
```

### Manual Unboxing
Explicitly converting wrapper objects to primitives.
```java
int num = obj.intValue();
```

### Parsing Strings
Converting string values to primitive types.
```java
int num = Integer.parseInt("123");
double d = Double.parseDouble("45.67");
```

## Requirements

- Java Development Kit (JDK) 8 or higher
- Any text editor or IDE (Eclipse, IntelliJ IDEA, VS Code, etc.)

## Author

Core Java Programs - Wrapper Classes Tutorial
