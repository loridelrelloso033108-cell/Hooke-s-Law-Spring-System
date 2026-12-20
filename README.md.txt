
 Hooke's Law Spring System & Oscillation Period Calculator

- Project Overview

This project is a Java Console Engineering Solver and Simulator that applies Hooke's Law and Simple Harmonic Motion principles to calculate different properties of an ideal spring system.

The program allows users to calculate restoring force, elastic potential energy, angular frequency, oscillation period, and frequency. It also supports series and parallel spring combinations and a parametric sweep using different displacement values.

- Engineering Formulas

1. Restoring Force: F = -kx
2. Elastic Potential Energy: E = 1/2 kx²
3. Angular Frequency: ω = √(k/m)
4. Oscillation Period: T = 2π√(m/k)
5. Frequency: f = 1/T
6. Series Equivalent Spring Constant: 1/keq = 1/k1 + 1/k2 + ...
7. Parallel Equivalent Spring Constant: keq = k1 + k2 + ...

- Object-Oriented Programming Implementation

The project consists of two Java classes:

SpringSystem.java
- Contains private attributes for mass, spring constant, and displacement.
- Implements default and parameterized constructors.
- Provides getters and validated setters.
- Contains seven computational methods.

Main.java
- Handles user input and menu navigation.
- Displays calculated spring properties.
- Calculates series and parallel spring combinations.
- Performs a parametric sweep using arrays and loops.
- Validates user inputs.

- Parametric Sweep

The program evaluates nine displacement values ranging from -0.100 m to 0.100 m.

It displays the corresponding restoring force, elastic potential energy, and oscillation period in a formatted console table.

- Input Validation

The program checks for:
- Negative or zero mass.
- Negative or zero spring constants.
- Non-numerical inputs.
- Invalid menu selections.
- Invalid numbers of springs.
- Non-finite numerical values.

- AI Assistance Disclosure

AI assistance was used for the initial code structure, Java syntax, computational method organization, and debugging guidance.

The formulas were checked against standard Hooke's Law and Simple Harmonic Motion equations. Numerical test cases were used to verify the calculations.

The student is responsible for reviewing, testing, and understanding the submitted implementation.
