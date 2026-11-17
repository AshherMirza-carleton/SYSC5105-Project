package quadraticsolvertest.combinatorialtesting;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import quadraticsolver.Quadratic;
import quadraticsolvertest.utils.RootParser;

public class QuadraticCombinatorialTest {

    private static final Double TOLERANCE = 1.0e-8;

    private final ByteArrayOutputStream byteOutputStream = new ByteArrayOutputStream();
    private final PrintStream printOut = System.out;
    
    @BeforeEach
    void SetUp() {
        System.setOut(new PrintStream(byteOutputStream, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void TearDown() {
        System.setOut(printOut);
    }

    private void VerifyRoots(Double a, Double b, Double c, String output) {
        Double determinant = b*b - (4* a*c);
        String[] lines = output.split("\\R");

        if (determinant >= 0) { // Real Roots
            RootParser.Root x1, x2;
            x1 = RootParser.Parse(lines[0]);
            
            /* Check if x1 == x2 */
            if (lines.length > 1) {
                x2 = RootParser.Parse(lines[1]);
            }
            else {
                x2 = x1; // Same repeated roots
            }

            assertEquals(RootParser.RootType.REAL_ROOTS, x1.type());
            assertEquals(RootParser.RootType.REAL_ROOTS, x2.type());
            assertEquals((-1*b), a*(x1.real() + x2.real()), TOLERANCE);
            assertEquals(c, a*(x1.real() * x2.real()), TOLERANCE);
        }
        else if(determinant < 0) { // Complex Roots
            RootParser.Root x1 = RootParser.Parse(lines[0]); // root 1

            /* Other root is a complex conjugate */
            RootParser.Root x2 = new RootParser.Root(x1.type(), x1.real(), -1*x1.Imag());

            assertEquals(RootParser.RootType.COMPLEX_ROOTS, x1.type());
            assertEquals(RootParser.RootType.COMPLEX_ROOTS, x2.type());

            assertEquals((-1 * (b)), (2*a) * x1.real(), TOLERANCE);
            assertEquals((c), a * (Math.pow(x1.real(), 2) + Math.pow(x1.Imag(), 2)), TOLERANCE);                
        }
    }

    @ParameterizedTest 
    @CsvFileSource(files = "src/test/resources/Pairwise.csv", delimiter=',', numLinesToSkip= 1)
    void PairwiseTesting(Double a, Double b, Double c) {
        Double determinant = b*b - (4*a*c);
        if(determinant == b*b || Double.isNaN(determinant)) {
           assertThrows(ArithmeticException.class,() -> Quadratic.solveQuadratic(a, b, c));
        }
        else {
            assertTimeoutPreemptively(Duration.ofMillis(500), () -> { assertDoesNotThrow(()->Quadratic.solveQuadratic(a, b, c)); }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", a, b, c));
            String output = byteOutputStream.toString().trim();
            VerifyRoots(a, b, c, output);
        }
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/Three-way.csv", delimiter=',', numLinesToSkip= 1)
    void ThreeWayTesting(Double a, Double b, Double c) {
        Double determinant = b*b - (4* a*c);
        if(determinant == b*b || Double.isNaN(determinant)) {
           assertThrows(ArithmeticException.class,() -> Quadratic.solveQuadratic(a, b, c));
        }
        else {
            assertTimeoutPreemptively(Duration.ofMillis(500), () -> { assertDoesNotThrow(()->Quadratic.solveQuadratic(a, b, c)); }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", a, b, c));
            String output = byteOutputStream.toString().trim();
            VerifyRoots(a, b, c, output);
        }
    }
}
