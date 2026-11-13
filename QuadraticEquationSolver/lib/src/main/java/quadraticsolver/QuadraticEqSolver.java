package quadraticsolver;

/**
 * 
 * This class provides a method to solve quadratic equations of the form
 * <pre>{@code
 *   ax² + bx + c = 0
 * }</pre> 
 * It defines an enum to represent the type of roots (real, complex, not quadratic, or arithmetic overflow) 
 * and uses records to hold the roots and the solution.
 * 
 * Usage Example:
 * <pre>{@code
 *    QuadraticEqSolver.Solution solution = QuadraticEqSolver.Solver(a, b, c);
 * }</pre>
 *
 */
public class QuadraticEqSolver {

    /**
     * Represents the type of root of quadratic equation
     */
    public enum RootType {
        /**
         * The equation is not quadratic
         */
        NOT_QUADRATIC,
        /**
         * The quadratic equation has complex roots
         */
        COMPLEX_ROOTS,
        /**
         * The quadratic equation has real roots
         */
        REAL_ROOTS,
        /**
         *The root for a quadratic equation cannot be calculated
         */
        ARITHMETIC_OVERFLOW
    }

    /**
     * 
     * Record to hold a root of quadratic equation
     * 
     * @param real represent the real part of the root. Can also be Double.Nan
     * @param imaginary represent the imaginary part of the root. Can also be Double.Nan
     *
     */
    public static record Root(double real, double imaginary) {}

    /**
     * 
     * Record to hold the Solution of quadratic equation.
     * 
     * @param type  Repesent the type of root held by the record
     * @param x1    Represent the first root of the quadratic equation. Can also be Double.Nan
     * @param x2    Represent the second root of the quadratic equation. Can also be Double.Nan
     * 
     */
    public static record Solution(RootType type, Root x1, Root x2) {}

    /**
     * Default constructor for the QuadraticEqSolver class.
     * This constructor is intentionally left empty as the class only contains static methods 
     * and does not require any instance variables.
     */
    public QuadraticEqSolver() {
        /* Intentionally left empty */
    }
    /**
     * The method to solve a quadratic equation.
     * The equation follows the form 
     * <pre>{@code
     *   ax² + bx + c = 0
     * }</pre>
     * 
     * @param a The quadratic coefficient
     * @param b The linear coefficient
     * @param c The constant term
     * @return A Solution record containing the type of root and the roots themselves
     * 
    */
    public static Solution Solver(double a, double b, double c) {
        if(a == 0)
        {
            return new Solution(RootType.NOT_QUADRATIC, 
                                new Root(Double.NaN, Double.NaN),
                                new Root(Double.NaN, Double.NaN));
        }

        double discriminant = b*b - 4*a*c;
        Root x1, x2;
        RootType type;

        // check for overflow and b^2 >> 4ac
        if (Double.isNaN(discriminant) || discriminant == b*b || !Double.isFinite(discriminant))
        {
            return new Solution(RootType.ARITHMETIC_OVERFLOW, 
                                new Root(Double.NaN, Double.NaN),
                                new Root(Double.NaN, Double.NaN));
        }
        
        if (discriminant < 0)
        { // complex roots
            double real = (-1*b)/(2*a);
            double imaginary = (Math.sqrt(-1*discriminant))/(2*a);
            x1 = new Root(real, imaginary);
            x2 = new Root(real, (-1 * imaginary));
            type = RootType.COMPLEX_ROOTS;
        }
        else
        {   // real roots
            // mixed approach to avoid subtractive cancellation
            double q = (-0.5) * (b +  Math.copySign(1.0, b) * Math.sqrt(discriminant));
            x1 = new Root(q/a, 0);
            x2 = new Root(c/q, 0);
            type = RootType.REAL_ROOTS;
        }
        
        return new Solution(type, x1, x2);
    }

}
