**PROJECT TITLE: YalCompiler**

**GROUP: 21**

NAME1: Anabela Costa e Silva, NR1: 201506034, GRADE1: 20, CONTRIBUTION1: 25
NAME2: Beatriz Souto de Sá Baldaia, NR2: 201505633, GRADE2: 20, CONTRIBUTION2: 25
NAME3: João Francisco Veríssimo Dias Esteves, NR3: 201505145, GRADE3: 20, CONTRIBUTION3: 25
NAME4: Renato Alexandre Sousa Campos, NR4: 201504942, GRADE4: 20, CONTRIBUTION4: 25

GLOBAL Grade of the project: 20

**SUMMARY:**

Our compiler compiles Yal code to Java bytecode. It has an option that optimizes the code, and another that tries to assign the local variables used in each function of each Yal module to the first <n> local variables of the JVM (or to the maximum local variables of the JVM when <n> is greater than the maximum).

**EXECUTE:**

    java -jar yal2jvm.jar <filename> [-o] [-r=<num>]

**DEALING WITH SYNTACTIC ERRORS:**

On ParseException, the parser prints the error location and expected tokens. It then jumps to the next closest token of a given type. After syntactic analysis, if errors are found, execution is halted and a message containing the number of syntactic errors is displayed.

**SEMANTIC ANALYSIS:**

We have a class called Variable that represents a variable in the code. This class has the information about the variable: name, type, value, if it is initialized, if it is an array.
    Our Symbol Table has two HashMaps, one for variables and another for functions. For these HashMaps, the key is the name of the element (variable or function) and the value is an object Variable.
    For the semantic analysis, we read the AST and fill the Symbol Table while detecting errors.
    Our compiler implements all of the Yal language's required semantic rules. When unspecified, the Java equivalents are used.

**INTERMEDIATE REPRESENTATIONS (IRs):**

We have no IR.

**CODE GENERATION:**

Our tool goes through our AST and recursively generates the code for each node.
    After the first lookup to the AST during the semantic analysis, we, again, read the AST. Simultaneously, we consult the Symbol Table and write the instructions to a StringBuilder that, in the end, will be written to a file.
    

**OVERVIEW:**

We used JavaCC to parse the files and build our AST.

We also used Jasmin to transform our Java bytecode files into class files.
    
For variable allocation, we use the graph coloring algorithm. By choosing this approach we do a dataflow analysis to determine the variables' lifetimes. For 'def' and 'use' sets we used two arrays of 'BitSet', where each BitSet represents an instruction line, and each bit in a 'BitSet' means whether a variable is being defined or used.
    After getting the 'use' and 'def' sets, we do the liveness analysis and create the graph.  For this graph, we made the class 'Graph' which contains a HashMap where the key is the variable number, and the value a VertexAttr object.  Each node in the graph is represented by a VertexAttr object which stores the variable color (that will be assigned up ahead) and a HashSet with the variable numbers that interfere with the node (there is interference when 2 variables have lifetimes with non-null intersection).
    After coloring, if the desired maximum number of variables is not enough for a successful allocation, the compiler keeps trying a successively bigger number of variables and, when successful, outputs an error with the required minimum number of variables and does not output any code.

For constant propagation, we defined that a variable is propagated if its 'value' attribute is not null. The value is converted to null every time, in an assignment, the right side has, at least, one variable that is not a constant nor a propagated variable, and also if the assignment occurs inside a 'while' or 'if'. Also, an array is never propagated.
    
We only apply constant folding when, in an assignment, the right side has an arithmetic expression with constants and/or propagated variables. The value that will be assigned to the left side is the result of said operation.

We also implement the loop inversion optimization, which consists in replacing a 'while' loop with an 'if' block containing a 'do-while' loop. This effectively means, if the loop's body is executed at least once, that 2 fewer jump instructions are executed.
    In the first and intermediate iterations there are no gains, but no losses either. Then, in the final iteration, instead of jumping from the end of the body to the condition and then jumping below the loop, it simply falls through the final conditional jump.

**TESTSUITE AND TEST INFRASTRUCTURE:**

We used JUnit 5 to automate our testsuite. It currently has 65 semantic tests, 39 code generation tests, and 20 optimizations tests.
Semantic tests simply assert that the number of semantic errors is equal to the expected.
Code generation tests create JVM code, outputs it to a file and compiles it using jasmin.jar. Usually, during this phase, it asserts that no errors have occurred meanwhile. Finally, the code is run and it asserts that the output is equal to the expected.
Code optimization tests go one step further and assert that excerpts of the JVM code are equal to the expected.

**TASK DISTRIBUTION:**

During checkpoints, our tasks were equally distributed.
Regarding optimizations, although there was a certain degree of contribution from each member in all tasks:
- Anabela Silva was responsible for graph coloring.
- Beatriz Baldaia was responsible for constant propagation.
- João Esteves was responsible for constant folding.
- Renato Campos was responsible for creating and managing test automation.

**PROS:**
    
We used graph coloring to perform the variable allocation. In liveness analysis we found that we could delete some sections of dead code, so we performed some dead-code elimination.

We also implemented constant propagation and folding.

We used "loop inversion" to avoid unnecessary jumps.

For the stack and local variables limits of a function, we calculate the exact number needed by consulting the cost of each instruction (stored in InstructionCost class) during the semantic analysis stage.

Our error messages are very clear and with them, the user can easily detect where the error, whether syntactic or semantic, occurred.

**CONS:**

As we implemented a basic coloring algorithm, we do not consider cases in which a variable can be allocated to a register for part of its live range. For that, we would have had to split live ranges within the iteration structure of the coloring algorithm.

If one variable is initialized but never used, due to constant propagation and constant folding, the respective JVM variable is still needlessly initialized. But, if the variable allocation algorithm (option -r) is used, this initialization disappears.