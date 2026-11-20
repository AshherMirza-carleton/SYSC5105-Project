package quadraticsolvertest.metamorphictesting;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import quadraticsolver.Quadratic;
import quadraticsolvertest.utils.RootHelper;
import quadraticsolvertest.utils.RootHelper.Root;

public class QuadraticMetamorphicTest {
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

    private record Result(Root x1, Root x2){}

    private static Result ParseOutputString(String output) {
        String[] lines = output.split("\\R");
        Root x1, x2 = new Root(RootHelper.RootType.PARSE_ERROR, Double.NaN, Double.NaN);
        x1 = RootHelper.Parse(lines[0]);
        if(x1.type() == RootHelper.RootType.COMPLEX_ROOTS) { // complex roots
            /* Other root is a complex conjugate */
            x2 = new Root(x1.type(), x1.real(), -1*x1.Imag());
        }
        else if(x1.type() == RootHelper.RootType.REAL_ROOTS) { //Real Roots                
            /* Check if x1 == x2 */
            if (lines.length > 1) {
                x2 = RootHelper.Parse(lines[1]);
            }
            else {
                x2 = x1; // Same repeated roots
            }
        }
        return new Result(x1, x2);
    }

    @ParameterizedTest (name = "{0}")
    @CsvSource ({
        "DistinctRealRoots,1.0, -5.0, 6.0",
        "RepeatedRealRoot,1.0, -4.0, 4.0",
        "ComplexConjugateRoots, 1.0,  2.0, 5.0",
        "Symetric, 2.5,  0.0, -10.0"
    })
    void MetamophicTest(String name, Double a, Double b, Double c) {
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> { assertDoesNotThrow(()->Quadratic.solveQuadratic(a, b, c)); }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", a, b, c));
        String output = byteOutputStream.toString().trim();
        Result result = ParseOutputString(output);

        // MR-1: Vieta's Formula for Quadratic Equation
        if(result.x1.type() == RootHelper.RootType.REAL_ROOTS) {
            assertEquals((-1*b), a*(result.x1.real() + result.x2.real()), TOLERANCE);
            assertEquals(c, a*(result.x1.real() * result.x2.real()), TOLERANCE);
        } 
        else {
            assertEquals((-1 * (b)), (2*a) * result.x1.real(), TOLERANCE);
            assertEquals((c), a * (Math.pow(result.x1.real(), 2) + Math.pow(result.x1.Imag(), 2)), TOLERANCE);
        }

        // MR-2 - Reciprocal Roots of Quadratic Equation
        if((a != 0)  && (c != 0)){
            byteOutputStream.reset();
            assertTimeoutPreemptively(Duration.ofMillis(500), () -> { assertDoesNotThrow(()->Quadratic.solveQuadratic(c, b, a)); }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", c, b, a));
            output = byteOutputStream.toString().trim();
            Result result_mr2 = ParseOutputString(output);
            if(result.x1.type() == RootHelper.RootType.REAL_ROOTS){
                assertTrue((Math.abs(result_mr2.x1.real()-(1/result.x1.real())) <= TOLERANCE) || (Math.abs(result_mr2.x1.real()-(1/result.x2.real())) <= TOLERANCE));
                assertTrue((Math.abs(result_mr2.x2.real()-(1/result.x1.real())) <= TOLERANCE) || (Math.abs(result_mr2.x2.real()-(1/result.x2.real())) <= TOLERANCE));
            }
            else {
                Double computed_real_x1 = result.x1.real() / (Math.pow(result.x1.real(), 2) + Math.pow(result.x1.Imag(), 2));
                Double computed_imag_x1 = result.x1.Imag() / (Math.pow(result.x1.real(), 2) + Math.pow(result.x1.Imag(), 2));
                Double computed_real_x2 = result.x2.real() / (Math.pow(result.x2.real(), 2) + Math.pow(result.x2.Imag(), 2));
                Double computed_imag_x2 = result.x2.Imag() / (Math.pow(result.x2.real(), 2) + Math.pow(result.x2.Imag(), 2));
                assertTrue((Math.abs(result_mr2.x1.real()- computed_real_x1) <= TOLERANCE) || (Math.abs(result_mr2.x1.real()-computed_real_x2) <= TOLERANCE));
                assertTrue((Math.abs(result_mr2.x1.Imag()- computed_imag_x1) <= TOLERANCE) || (Math.abs(result_mr2.x1.Imag()-computed_imag_x2) <= TOLERANCE));

                assertTrue((Math.abs(result_mr2.x2.real()- computed_real_x1) <= TOLERANCE) || (Math.abs(result_mr2.x2.real()-computed_real_x2) <= TOLERANCE));
                assertTrue((Math.abs(result_mr2.x2.Imag()- computed_imag_x1) <= TOLERANCE) || (Math.abs(result_mr2.x2.Imag()-computed_imag_x2) <= TOLERANCE));

            }
            
        }

        //MR-3 - Horizontal Shifting 
        byteOutputStream.reset();
        Double omega = 5.0;
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> { 
            assertDoesNotThrow(()->Quadratic.solveQuadratic(a, (b - (2*a*omega)), ((a* Math.pow(omega,2)) - (b*omega) + c))); 
        }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", c, b, a));
        output = byteOutputStream.toString().trim();
        Result result_mr3 = ParseOutputString(output);
        assertEquals(result.x1.real() + omega, result_mr3.x1.real());
        assertEquals(result.x2.real() + omega, result_mr3.x2.real());

        //MR4- Hrizontal Reflection
        byteOutputStream.reset();
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> { 
            assertDoesNotThrow(()->Quadratic.solveQuadratic(a, (-1*b), c)); 
        }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", c, b, a));
        output = byteOutputStream.toString().trim();
        Result result_mr4 = ParseOutputString(output);
        assertTrue(((result.x1.real() * -1) == result_mr4.x1.real()) || ((result.x1.real() * -1) == result_mr4.x2.real()));
        assertTrue(((result.x2.real() * -1) == result_mr4.x2.real()) || ((result.x2.real() * -1) == result_mr4.x1.real()));

        //MR5 - Hrizontal Reflection
        byteOutputStream.reset();
        Double k = 4.0; // Arbitary constant number.
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> { 
            assertDoesNotThrow(()->Quadratic.solveQuadratic((k*a), (k*b), (k*c))); 
        }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", c, b, a));
        output = byteOutputStream.toString().trim();
        Result result_mr5 = ParseOutputString(output);
        assertEquals(result.x1.real(), result_mr5.x1.real());
        assertEquals(result.x2.real(), result_mr5.x2.real());
    }


}

