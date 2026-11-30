---
name: school-exercise
description: Create a small, testable Java starter project when the learner asks for a school exercise on a topic, with or without a reference assignment.
---

Create the exercise files directly in a fresh, descriptively named folder in the learner's project. Read any supplied reference first. Match its difficulty, organization, and level of detail using an original scenario. For a topic alone, use the following Praktikum format.

Open docs/instractions.md with the topic, learning goal, and a concrete description of what the finished program can do. Follow with numbered tasks in the order the learner can tackle them. For class-design work, group requirements by attributes, constructors, and methods. Distinguish design choices left to the learner from required names or types. Include a modeling or tracing step when it serves the topic. Use straightforward language and define new terms. Keep docs/README.md as a short entry point linking to instractions.md.

For each required operation give its owning file/class and exact Java declaration (including visibility, static where needed, parameter types and names, and return type). Explain what each input means, what is returned or printed, and which object state changes. Define relevant boundaries and error behavior. Show a concrete call or sequence with the expected result. Identify what is provided and what the learner implements. Give enough information to derive the behavior independently while leaving the algorithm to the learner.

Create compilable starter classes with those declarations, focused TODO comments, and explicit unfinished placeholders where Java needs a return value. Include a runnable Main for executable exercises. Reuse the project's Java and test conventions and provide any minimal build files needed for independent use.

Write automated tests for the specified behavior, including representative values, meaningful boundaries and documented invalid inputs. Test public outcomes and allow alternative correct implementations. Make failures identify the behavior still to implement. End the handout with exact build, run and test steps and the expected initial test status. Execute those steps from the exercise folder and check that unfinished tasks cause the expected failures, that tests are discovered, and that setup errors are resolved. Cross-check all declarations and example results against the tests. Leave the starter unsolved.
