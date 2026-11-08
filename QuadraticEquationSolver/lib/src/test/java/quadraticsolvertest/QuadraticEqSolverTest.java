package quadraticsolvertest;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import quadraticsolver.QuadraticEqSolver;

class QuadraticEqSolverTest {
    @Test void QuadraticSolverSanityTest() {
        QuadraticEqSolver.Solution Result = QuadraticEqSolver.Solver(0, 2, 3);
        assertTrue(Result.type() == QuadraticEqSolver.RootType.NOT_QUADRATIC);
    }
}
