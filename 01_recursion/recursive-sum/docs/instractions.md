# Recursion 2 — Sum from 1 to N

Write a Java method that adds the whole numbers from 1 through a given number. You will practice choosing a **base case**, an input you can answer immediately, and using the result of a smaller call. Once you finish, the demo will print `Sum from 1 to 5 = 15`.

## 1. Trace an example on paper

The sum from 1 through 4 is `1 + 2 + 3 + 4 = 10`. If you already knew the sum through 3, what would you do with it to find the sum through 4? Write down the smaller calls you would make and the value each returns.

## 2. Implement the method

Complete the TODO in `src/RecursiveSum.java`. Keep this method declaration.

```java
public static int sumTo(int n)
```

- Assume `n` is a whole number from **0 through 100**, inclusive.
- Return the sum from 1 through `n`, including `n`. For `n = 0`, there are no numbers to add, so return `0`.
- Use recursion. Choose a stopping point and make each recursive call move closer to it.
- Return the result. The supplied `Main` class prints it.

| Call | Expected result |
| --- | ---: |
| `sumTo(0)` | 0 |
| `sumTo(1)` | 1 |
| `sumTo(2)` | 3 |
| `sumTo(4)` | 10 |
| `sumTo(5)` | 15 |
| `sumTo(100)` | 5050 |

## 3. Run the program and check your work

From the `recursive-sum` folder, run these commands with a JDK installed.

```sh
javac -d out src/RecursiveSum.java src/Main.java test/RecursiveSumTest.java
java -cp out Main
java -cp out RecursiveSumTest
```

The starter compiles. Until you finish the TODO, the demo prints a reminder and the six checks report that the method is unfinished. Compile again after your changes. The tests check the results. When they pass, check that your method calls itself on a smaller input.
