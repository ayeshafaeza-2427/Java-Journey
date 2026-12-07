
# Introduction to Java

## 1. What is Java?

Java is a high-level, object-oriented, class-based programming language developed by James Gosling at Sun Microsystems. It was released in 1995.

Java is widely used for web applications, desktop applications, enterprise software, and Android development.

## 2. Features of Java

1. Simple – Easy to learn and understand.
2. Object-Oriented – Based on classes and objects.
3. Platform Independent – Java follows the principle of Write Once, Run Anywhere (WORA).
4. Secure – Provides security features for applications.
5. Robust – Supports exception handling and memory management.
6. Multithreaded – Supports multiple threads running simultaneously.
7. Portable – Java programs can run on different platforms.

## 3. JDK, JRE and JVM

### JVM (Java Virtual Machine)
JVM executes Java bytecode and makes Java platform independent.

### JRE (Java Runtime Environment)
JRE provides the environment required to run Java applications. It includes the JVM and runtime libraries.

### JDK (Java Development Kit)
JDK provides tools required to develop, compile, and run Java programs. It includes the JRE and development tools such as the Java compiler.

## 4. How Java Works

1. Write source code in a `.java` file.
2. Compile the source code using the Java compiler (`javac`).
3. The compiler generates bytecode (`.class`).
4. JVM executes the bytecode.

## 5. First Java Program

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

### Output

```text
Hello, World!
```

## 6. Important Points

- Java source files use the `.java` extension.
- Compiled Java bytecode files use the `.class` extension.
- `javac` is used to compile Java programs.
- `java` is used to execute Java programs.
- Java is case-sensitive.
