/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package springmain;

/**
 *
 * @author ASUS 2
 */
public class SpringSystem {

    // ==========================================
    // 1. PRIVATE ATTRIBUTES (ENCAPSULATION)
    // ==========================================
    private double mass;
    private double springConstant;
    private double displacement;

    // ==========================================
    // 2. DEFAULT CONSTRUCTOR
    // ==========================================
    public SpringSystem() {
        this.mass = 1.0;
        this.springConstant = 100.0;
        this.displacement = 0.0;
    }

    // ==========================================
    // 3. PARAMETERIZED CONSTRUCTOR
    // ==========================================
    public SpringSystem(double mass, double springConstant,
            double displacement) {

        // Initialize safe default values
        this.mass = 1.0;
        this.springConstant = 100.0;
        this.displacement = 0.0;

        // Apply validated setters
        setMass(mass);
        setSpringConstant(springConstant);
        setDisplacement(displacement);
    }

    // ==========================================
    // 4. VALIDATED SETTERS
    // ==========================================
    public void setMass(double mass) {

        if (!Double.isFinite(mass) || mass <= 0) {
            System.out.println(
                    "Error: Mass must be greater than zero. "
                    + "Previous valid value retained."
            );
        } else {
            this.mass = mass;
        }
    }

    public void setSpringConstant(double springConstant) {

        if (!Double.isFinite(springConstant)
                || springConstant <= 0) {

            System.out.println(
                    "Error: Spring constant must be greater than zero. "
                    + "Previous valid value retained."
            );

        } else {
            this.springConstant = springConstant;
        }
    }

    public void setDisplacement(double displacement) {

        if (!Double.isFinite(displacement)) {

            System.out.println(
                    "Error: Displacement must be a finite number. "
                    + "Previous valid value retained."
            );

        } else {
            this.displacement = displacement;
        }
    }

    // ==========================================
    // 5. GETTERS
    // ==========================================
    public double getMass() {
        return mass;
    }

    public double getSpringConstant() {
        return springConstant;
    }

    public double getDisplacement() {
        return displacement;
    }

    // ==========================================
    // 6. COMPUTATIONAL METHODS
    // ==========================================
    // METHOD 1: Hooke's Law - Restoring Force
    public double calculateRestoringForce() {

        return -springConstant * displacement;
    }

    // METHOD 2: Elastic Potential Energy
    public double calculateElasticPotentialEnergy() {

        return 0.5 * springConstant
                * Math.pow(displacement, 2);
    }

    // METHOD 3: Angular Frequency
    public double calculateAngularFrequency() {

        return Math.sqrt(springConstant / mass);
    }

    // METHOD 4: Oscillation Period
    public double calculateOscillationPeriod() {

        return 2 * Math.PI
                * Math.sqrt(mass / springConstant);
    }

    // METHOD 5: Frequency
    public double calculateFrequency() {

        return 1.0 / calculateOscillationPeriod();
    }

    // METHOD 6: Equivalent Spring Constant in Series
    public double calculateSeriesEquivalentSpringConstant(
            double[] springConstants) {

        if (springConstants == null
                || springConstants.length == 0) {

            System.out.println(
                    "Error: At least one spring is required."
            );

            return Double.NaN;
        }

        double reciprocalSum = 0.0;

        for (double k : springConstants) {

            if (!Double.isFinite(k) || k <= 0) {

                System.out.println(
                        "Error: All spring constants must be positive."
                );

                return Double.NaN;
            }

            reciprocalSum += 1.0 / k;
        }

        return 1.0 / reciprocalSum;
    }

    // METHOD 7: Equivalent Spring Constant in Parallel
    public double calculateParallelEquivalentSpringConstant(
            double[] springConstants) {

        if (springConstants == null
                || springConstants.length == 0) {

            System.out.println(
                    "Error: At least one spring is required."
            );

            return Double.NaN;
        }

        double total = 0.0;

        for (double k : springConstants) {

            if (!Double.isFinite(k) || k <= 0) {

                System.out.println(
                        "Error: All spring constants must be positive."
                );

                return Double.NaN;
            }

            total += k;
        }

        return total;
    }
}
