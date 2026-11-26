package quadraticsolvertest.categorypartitiontesting;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import quadraticsolver.Quadratic;
import quadraticsolvertest.utils.RootHelper;

public class QuadraticCategoryPartitionTest{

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

    @ParameterizedTest(name="{0}")
    @CsvFileSource(files = "src/test/resources/CategoryPartitionTest_VALID_TC_Quadratic.csv", delimiter=',', numLinesToSkip= 1)
    void ValidCaseTesting(String testName, Double a, Double b, Double c) {
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> { assertDoesNotThrow(()->Quadratic.solveQuadratic(a, b, c)); }, () -> String.format("Infinite loop / timeout triggered for a=%g, b=%g, c=%g", a, b, c));
            String output = byteOutputStream.toString().trim();
            RootHelper.VerifyRoots(a, b, c, output);
    }

    @ParameterizedTest(name="{0}")
    @CsvFileSource(files = "src/test/resources/CategoryPartitionTest_ERROR_TC_Quadratic.csv", delimiter=',', numLinesToSkip= 1)
    void ErrorCaseTesting(String testName, Double a, Double b, Double c) {
         assertThrows(ArithmeticException.class,() -> Quadratic.solveQuadratic(a, b, c));
    }
}


