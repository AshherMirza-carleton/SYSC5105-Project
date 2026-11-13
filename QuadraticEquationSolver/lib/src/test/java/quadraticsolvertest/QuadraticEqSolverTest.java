package quadraticsolvertest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import quadraticsolver.QuadraticEqSolver;

class QuadraticEqSolverTest {
    private static final Double TOLERANCE = 1e-7;

    @ParameterizedTest 
    @CsvFileSource(files = "src/test/resources/Pairwise.csv", delimiter=',', numLinesToSkip= 1)
    void PairwiseTesting(Double a, Double b, Double c) {
        
        QuadraticEqSolver.Solution solution = QuadraticEqSolver.Solver(a, b, c);
        VerifyRoots(a, b, c, solution);

    }

    @ParameterizedTest 
    @CsvFileSource(files = "src/test/resources/Three-way.csv", delimiter=',', numLinesToSkip= 1)
    void ThreeWayTesting(Double a, Double b, Double c) {
        
        QuadraticEqSolver.Solution solution = QuadraticEqSolver.Solver(a, b, c);
        VerifyRoots(a, b, c, solution);

    }

    private void VerifyRoots(Double a, Double b, Double c, QuadraticEqSolver.Solution result) {

        Double discriminant = Math.pow(b, 2) - (4*a*c);
        if(a == 0) {
            assertEquals(result.type(), QuadraticEqSolver.RootType.NOT_QUADRATIC);
            assertEquals(result.x1().real(), Double.NaN);
            assertEquals(result.x1().imaginary(), Double.NaN);
            assertEquals(result.x2().real(), Double.NaN);
            assertEquals(result.x2().imaginary(), Double.NaN);
        }
        else if (Double.isNaN(discriminant) || !Double.isFinite(discriminant) || discriminant == Math.pow(b, 2)) {
            assertEquals(result.type(), QuadraticEqSolver.RootType.ARITHMETIC_OVERFLOW);
            assertEquals(result.x1().real(), Double.NaN);
            assertEquals(result.x1().imaginary(), Double.NaN);
            assertEquals(result.x2().real(), Double.NaN);
            assertEquals(result.x2().imaginary(), Double.NaN);
        }
        else if(discriminant < 0) {
            assertEquals(result.type(), QuadraticEqSolver.RootType.COMPLEX_ROOTS);
            assertEquals(result.x1().real(), result.x2().real(), TOLERANCE);
            assertEquals(result.x1().imaginary(), (-1 * result.x2().imaginary()), TOLERANCE);
            assertEquals(result.x1().real(), (-1 * (b/(2*a))), TOLERANCE);
            assertEquals((Math.pow(result.x1().real(), 2) + Math.pow(result.x1().imaginary(), 2)), (c/a), TOLERANCE);
        }
        else if (discriminant >= 0) {
            assertEquals(result.type(), QuadraticEqSolver.RootType.REAL_ROOTS);
            assertEquals(result.x1().imaginary(), 0);
            assertEquals(result.x2().imaginary(), 0);
            assertEquals((result.x1().real() + result.x2().real()) , (-1 *(b/a)), TOLERANCE);
            assertEquals((result.x1().real() * result.x2().real()) , (c/a), TOLERANCE);
        }
    }
}
