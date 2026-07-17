# Java Programming – 14 Day Practical Lab

B.Tech Semester 3 practical file, following the 14-day lab manual covering Java
fundamentals from JVM basics through classes, constructors, and the `this` keyword.

Each day has three practical programs based on real-world use cases (billing
systems, student records, banking, etc.). Sorting, searching, and collections
are intentionally out of scope — the manual restricts each day to the concepts
covered up to that point.

## Structure

```
JavaPracticals/
├── Day01_JVM_Basics/
├── Day02_DataTypes_Operators/
├── Day03_IO_Comments/
├── Day04_ControlStatements_Loops/
├── Day05_Methods_Parameters/
├── Day06_MethodOverloading/
├── Day07_Arrays_Basics/
├── Day08_Arrays_Methods/
├── Day09_Arrays_AppliedUseCases/
├── Day10_Strings/
├── Day11_Classes_Objects/
├── Day12_Constructors/
├── Day13_ThisKeyword/
└── Day14_MiniHackathon/
```

Each folder contains three `.java` files, one per practical, named after the
public class inside (e.g. `Day02_DataTypes_Operators/EmployeeSalarySlip.java`).

## Running a program

Every file is self-contained and takes input via `Scanner`. To run one:

```bash
javac Day02_DataTypes_Operators/EmployeeSalarySlip.java -d out
java -cp out EmployeeSalarySlip
```

## Topics covered by day

| Day | Topic |
|-----|-------|
| 1 | JDK, JRE, JVM |
| 2 | Data types, variables, operators |
| 3 | Input/output, comments |
| 4 | Control statements and loops |
| 5 | Methods and parameter passing |
| 6 | Method overloading |
| 7 | Arrays – single dimension |
| 8 | Arrays with methods |
| 9 | 2D arrays |
| 10 | Strings |
| 11 | Classes and objects |
| 12 | Constructors |
| 13 | The `this` keyword |
| 14 | Mini-hackathon (integrated) |
