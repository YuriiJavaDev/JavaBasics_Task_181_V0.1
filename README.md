# Inventory Debugger (JavaBasics_Task_181_V0.1)

## 📖 Description
This project focuses on identifying and analyzing memory-related errors in Java. By attempting to access a non-existent array index (index 5 in a 3-slot array), we trigger an `ArrayIndexOutOfBoundsException`. The goal is to study the Stack Trace to find the specific line number where the boundary violation occurred.

## 📋 Requirements Compliance
- **Task**: Declare an `int[] playerInventory` with a size of 3.
- **Goal**: Access index 5 to trigger an exception.
- **Analysis**: Use the console Stack Trace to pinpoint the error location and exception type.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
Arrays in Java have a fixed length determined at the time of creation. Any attempt to access an index outside the range `[0, length - 1]` causes the JVM to throw an `ArrayIndexOutOfBoundsException`. The Stack Trace provides a detailed report, showing the exception name and the exact file and line number where the illegal access happened.

## 📋 Expected result
```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 3
	at com.yurii.pavlenko.Solution.main(Solution.java:14)

Process finished with exit code 1
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {

    public static void main(String[] args) {

        int[] playerInventory = {101, 102, 103};

        // This line will trigger an ArrayIndexOutOfBoundsException
        int mysticalArtifact = playerInventory[5];

        // This line will never be reached
        System.out.println("Artifact ID: " + mysticalArtifact);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
