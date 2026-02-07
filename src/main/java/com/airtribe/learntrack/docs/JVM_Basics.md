
# JVM Basics – LearnTrack

This document explains core Java concepts in simple terms.

---

## What is JDK?

JDK (Java Development Kit) is a complete package required to develop Java applications.
It includes following:
- Java compiler
- Java Runtime Environment (JRE)
- Development tools

---

## What is JRE?

JRE (Java Runtime Environment) is required to run Java applications.
It contains:
- JVM
- Core Java libraries

---

## What is JVM?

JVM (Java Virtual Machine) is the engine that runs Java programs.
It does following things. 
- Loads compiled Java bytecode
  - classloaders load all classes into method area.
  - Linking happens in which bytecode correctness is checked, memory allocation for static variables with default values.
  - Initialization happens in which static variables are assigned values, static blocks are executed.
- Execution happens which include interpreter and JIT compiler(caches frequently used bytecode) converting bytecode into machine code.
- Manages memory and execution

The JVM is platform-dependent, but Java programs are not.

---

## What is Bytecode?

Bytecode is an intermediate code generated after compiling a `.java` file.
- It is stored in `.class` files
---

## What does “Write Once, Run Anywhere” mean?

Java programs are compiled into platform-independent bytecode.
This bytecode can run on any system that has a compatible JVM installed.

This means the same compiled Java program can run on windows, linux, or macOS without any changes,
as long as the compatible JVM is available on those systems.

---
