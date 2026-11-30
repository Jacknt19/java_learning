# Recursion 1 — Factorial

You will write a Java method that calculates a factorial. The goal is to practice **recursion**, where a method calls itself. When you finish, running the starter program will print `5! = 120`.

## 1. Trace an example on paper

The factorial of a positive whole number is the product of the whole numbers from 1 through that number. For example, `4! = 4 × 3 × 2 × 1 = 24`. By definition, `0! = 1`.

Start with `4!`. Which smaller factorial could you use to calculate it? Keep going until you reach a factorial whose value you already know. Then work back up and write down the value each step returns.

## 2. Implement the method

Complete the TODO in `src/Factorial.java`. Keep the method declaration as provided.

```java
public static long factorial(int n)
```

- `n` is a whole number from **0 through 20**, inclusive. You can assume that every caller gives you a value in this range.
- Return the factorial as a `long`. This type can hold the larger results in the exercise.
- Use recursion. Choose a **base case**, an input you can answer immediately, and make each recursive call move closer to that case.
- Have the method return its result. The supplied `Main` class handles printing.

| Method call | Expected result |
| --- | ---: |
| `factorial(0)` | 1 |
| `factorial(1)` | 1 |
| `factorial(2)` | 2 |
| `factorial(4)` | 24 |
| `factorial(5)` | 120 |
| `factorial(20)` | 2432902008176640000 |

## 3. Run the program and check your work

From the `01_recursion/factorial` folder, run these commands with a JDK installed. The tests use plain Java and need no extra dependencies.

```sh
javac -d out src/Factorial.java src/Main.java test/FactorialTest.java
java -cp out Main
java -cp out FactorialTest
```

The starter compiles. Until you finish the TODO, `Main` prints a reminder and the six checks report that the method is unfinished. After each edit, compile again before rerunning the program or the tests. You are done when the tests pass and your method calls itself on a smaller input. The tests check the results, so check the recursive call in your code yourself.
