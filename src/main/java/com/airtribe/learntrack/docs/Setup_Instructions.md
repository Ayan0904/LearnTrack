# Setup Instructions – LearnTrack

This document describes the Java environment setup used for the LearnTrack project.

---

## JDK Version Used

- Java Development Kit (JDK): **JDK 17**
- Vendor: Oracle OpenJDK / OpenJDK compatible
- Operating System: Windows / macOS / Linux

---

## Verifying Java Installation

After installing the JDK, verify the installation using:

```bash
java -version
```

## Hello World Program 

Create a Hello.java file and copy following code.

```java 
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

compile the code using 
```bash
javac Hello.java
```

This command will compile your java code into bytecode and generates Hello.class file.

run Hello.class file

```bash
java Hello
```

this command will invoke jvm to run the bytecode on your machine. 

