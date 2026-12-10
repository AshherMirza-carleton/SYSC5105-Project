package quadraticsolvertest.combinatorialtesting;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import quadraticsolver.Quadratic;
import quadraticsolvertest.utils.RootHelper;

public class QuadraticCombinatorialTest {

    private final ByteArrayOutputStream byteOutputStream = new ByteArrayOutputStream();
    private final PrintStream printOut = System.out;
    
    private static final Double [] a_param_list = {0.0, 2.0, 1.0, 1.0E308, 1.0E-8, -3.0};
    private static final Double [] b_param_list = {0.0, 2.0, 4.0, -2.0, 1.0E8};
    private static final Double [] c_param_list = {0.0, 2.0, 1.0, 1.0E-8, -5.0};

     @BeforeEach
    void SetUp() {
        System.setOut(new PrintStream(byteOutputStream, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void TearDown() {
        System.setOut(printOut);
    }

    static List<Arguments> PairwiseListGenerator() {
        List<Arguments> testCases = new ArrayList<>();

        for (int a_idx = 0; a_idx < a_param_list.length; a_idx++) {
            for (int b_idx = 0; b_idx < b_param_list.length; b_idx++) {
                testCases.add(Arguments.of(
                    a_param_list[a_idx],
                    b_param_list[b_idx],
                    c_param_list[(a_idx + b_idx) % c_param_list.length]
                ));
            }
        }

        return testCases;
    }

    static List<Arguments> ThreewayListGenerator() {
        List<Arguments> testCases = new ArrayList<>();

        for (Double a: a_param_list) {
            for (Double b: b_param_list) {
                for(Double c: c_param_list) {
                    testCases.add(Arguments.of(a, b, c));
                }
            }
        }

        return testCases;
    }

    @ParameterizedTest
    @MethodSource("PairwiseListGenerator")
    void PairwiseTesting(Double a, Double b, Double c) {
        Double determinant = b*b - (4*a*c);
        if(determinant == b*b || Double.isNaN(determinant)) {
            assertThrows(ArithmeticException.class,() -> Quadratic.solveQuadratic(a, b, c));
        }
        else {
            assertTimeoutPreemptively(Duration.ofMillis(500), () -> { assertDoesNotThrow(()->Quadratic.solveQuadratic(a, b, c)); }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", a, b, c));
            String output = byteOutputStream.toString().trim();
            RootHelper.VerifyRoots(a, b, c, output);
        }
    }

    @ParameterizedTest
    @MethodSource("ThreewayListGenerator")
    void ThreeWayTesting(Double a, Double b, Double c) {
        Double determinant = b*b - (4* a*c);
        if(determinant == b*b || Double.isNaN(determinant)) {
           assertThrows(ArithmeticException.class,() -> Quadratic.solveQuadratic(a, b, c));
        }
        else {
            assertTimeoutPreemptively(Duration.ofMillis(500), () -> { assertDoesNotThrow(()->Quadratic.solveQuadratic(a, b, c)); }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", a, b, c));
            String output = byteOutputStream.toString().trim();
            RootHelper.VerifyRoots(a, b, c, output);
        }
    }
    
    @ParameterizedTest(name ="{0}")
    @CsvSource({
        //TestFrameId, Input
        "VI_TF-DecimalPositive,1.2345,1.2345",
        "VI_TF-DecimalNegative,-1.2345,-1.2345",
        "VI_TF-Zero,0.0,0.0",
        "VI_TF-PositiveInteger,12345,12345.0",
        "VI_TF-PositiveExp,1.0E10,1.0E10",
        "VI_TF-NegativeExp,-1.0E10,-1.0E10",
        "VI_TF-LargeExpValue,1.7976931348623157E308,1.7976931348623157E308",
       "VI_TF-SmallExpValue,4.9E-324,4.9E-324",
        "VI_TF-NegativeInteger,-12345,-12345.0",
    })void ValidCaseTesting(String testName, String input, Double expectedValue) {
        Double output =  Quadratic.validateInput(input);
        assertEquals(output,expectedValue);
    }

    @ParameterizedTest(name ="{0}")
    @CsvSource({
        //TestFrameId, Input
        "VI_TF-EmptySting,''",
        "VI_TF-Alphabetic,abcd",
        "VI_TF-Alphanumeric,1234abcd",
        "VI_TF-SpecialSymbol,1234abcd!@#"
    })
    void ErrorCaseTesting(String testName, String input){
        assertThrows(NumberFormatException.class , ()->Quadratic.validateInput(input));
    }
}
