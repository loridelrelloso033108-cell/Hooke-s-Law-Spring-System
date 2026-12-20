/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package springmain;

import java.util.Scanner;

/**
 *
 * @author ASUS 2
 */
public class SpringMain {

    /**
     * @param args the command line arguments
     */
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("       HOOKE'S LAW SPRING SYSTEM");
        System.out.println("       OSCILLATION PERIOD CALCULATOR");
        System.out.println("==============================================");

        // Get valid initial parameters
        System.out.println("\nENTER SPRING SYSTEM PARAMETERS");

        double mass = readPositiveDouble(
                "Enter mass (kg): ");

        double springConstant = readPositiveDouble(
                "Enter spring constant (N/m): ");

        double displacement = readFiniteDouble(
                "Enter displacement (m): ");

        // Create SpringSystem object
        SpringSystem spring = new SpringSystem(
                mass, springConstant, displacement);

        int choice;

        do {

            System.out.println("\n==============================================");
            System.out.println("                 MAIN MENU");
            System.out.println("==============================================");
            System.out.println("1. Calculate Spring Properties");
            System.out.println("2. Calculate Spring Combinations");
            System.out.println("3. Perform Parametric Sweep");
            System.out.println("4. Exit");
            System.out.println("==============================================");

            choice = readIntInRange(
                    "Enter your choice: ", 1, 4);

            switch (choice) {

                case 1:
                    displaySpringProperties(spring);
                    break;

                case 2:
                    calculateSpringCombinations(spring);
                    break;

                case 3:
                    performParametricSweep(spring);
                    break;

                case 4:
                    System.out.println("\nThank you for using");
                    System.out.println(
                            "Hooke's Law Spring System!"
                    );
                    System.out.println("Program terminated.");
                    break;
            }

        } while (choice != 4);

        input.close();
    }

    // ==========================================
    // METHOD 1: DISPLAY SPRING PROPERTIES
    // ==========================================
    public static void displaySpringProperties(
            SpringSystem spring) {

        System.out.println("\n==============================================");
        System.out.println("            SPRING SYSTEM RESULTS");
        System.out.println("==============================================");

        System.out.printf(
                "Mass:                       %.4f kg%n",
                spring.getMass());

        System.out.printf(
                "Spring Constant:            %.4f N/m%n",
                spring.getSpringConstant());

        System.out.printf(
                "Displacement:               %.4f m%n",
                spring.getDisplacement());

        System.out.println("----------------------------------------------");

        System.out.printf(
                "Restoring Force:            %.4f N%n",
                spring.calculateRestoringForce());

        System.out.printf(
                "Elastic Potential Energy:   %.4f J%n",
                spring.calculateElasticPotentialEnergy());

        System.out.printf(
                "Angular Frequency:          %.4f rad/s%n",
                spring.calculateAngularFrequency());

        System.out.printf(
                "Oscillation Period:         %.4f s%n",
                spring.calculateOscillationPeriod());

        System.out.printf(
                "Frequency:                  %.4f Hz%n",
                spring.calculateFrequency());

        System.out.println("==============================================");
    }

    // ==========================================
    // METHOD 2: SPRING COMBINATION CALCULATOR
    // ==========================================
    public static void calculateSpringCombinations(
            SpringSystem spring) {

        System.out.println("\n==============================================");
        System.out.println("          SPRING COMBINATION CALCULATOR");
        System.out.println("==============================================");

        int numberOfSprings = readIntInRange(
                "Enter number of springs (1-20): ",
                1, 20);

        double[] springConstants
                = new double[numberOfSprings];

        for (int i = 0; i < numberOfSprings; i++) {

            System.out.printf(
                    "Enter spring constant of Spring %d (N/m): ",
                    i + 1);

            springConstants[i] = readPositiveDouble("");
        }

        double seriesResult
                = spring.calculateSeriesEquivalentSpringConstant(
                        springConstants);

        double parallelResult
                = spring.calculateParallelEquivalentSpringConstant(
                        springConstants);

        System.out.println("\n--------- COMBINATION RESULTS ---------");

        System.out.printf(
                "Series Equivalent Constant: %.4f N/m%n",
                seriesResult);

        System.out.printf(
                "Parallel Equivalent Constant: %.4f N/m%n",
                parallelResult);

        System.out.println("---------------------------------------");
    }

    // ==========================================
    // METHOD 3: PARAMETRIC SWEEP
    // ==========================================
    public static void performParametricSweep(
            SpringSystem spring) {

        System.out.println("\n==============================================");
        System.out.println("               PARAMETRIC SWEEP");
        System.out.println("==============================================");

        // Array of displacement values
        double[] displacementValues = {
            -0.100, -0.075, -0.050,
            -0.025, 0.000, 0.025,
            0.050, 0.075, 0.100
        };

        System.out.printf(
                "Mass: %.4f kg%n",
                spring.getMass());

        System.out.printf(
                "Spring Constant: %.4f N/m%n",
                spring.getSpringConstant());

        System.out.println(
                "\n---------------------------------------------------------------");

        System.out.printf(
                "%-15s %-17s %-17s %-15s%n",
                "Displacement",
                "Force",
                "Energy",
                "Period");

        System.out.println(
                "---------------------------------------------------------------");

        for (double x : displacementValues) {

            // Create a temporary object for each displacement
            SpringSystem temporarySpring
                    = new SpringSystem(
                            spring.getMass(),
                            spring.getSpringConstant(),
                            x);

            System.out.printf(
                    "%-15.4f %-17.4f %-17.4f %-15.4f%n",
                    x,
                    temporarySpring.calculateRestoringForce(),
                    temporarySpring.calculateElasticPotentialEnergy(),
                    temporarySpring.calculateOscillationPeriod());
        }

        System.out.println(
                "---------------------------------------------------------------");

        System.out.println(
                "Parametric sweep completed successfully!");
    }

    // ==========================================
    // METHOD 4: POSITIVE DOUBLE INPUT VALIDATION
    // ==========================================
    public static double readPositiveDouble(String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextDouble()) {

                double value = input.nextDouble();

                if (Double.isFinite(value) && value > 0) {
                    return value;
                }

                System.out.println(
                        "Invalid input. Value must be greater than zero.");

            } else {

                input.next();

                System.out.println(
                        "Invalid input. Please enter a numerical value.");
            }
        }
    }

    // ==========================================
    // METHOD 5: FINITE DOUBLE INPUT VALIDATION
    // ==========================================
    public static double readFiniteDouble(String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextDouble()) {

                double value = input.nextDouble();

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println(
                        "Invalid input. Enter a finite number.");

            } else {

                input.next();

                System.out.println(
                        "Invalid input. Please enter a numerical value.");
            }
        }
    }

    // ==========================================
    // METHOD 6: INTEGER RANGE VALIDATION
    // ==========================================
    public static int readIntInRange(
            String message, int minimum, int maximum) {

        while (true) {

            System.out.print(message);

            if (input.hasNextInt()) {

                int value = input.nextInt();

                if (value >= minimum && value <= maximum) {
                    return value;
                }

                System.out.printf(
                        "Invalid input. Enter a number from %d to %d.%n",
                        minimum, maximum);

            } else {

                input.next();

                System.out.println(
                        "Invalid input. Please enter a whole number.");
            }
        }
    }
}
