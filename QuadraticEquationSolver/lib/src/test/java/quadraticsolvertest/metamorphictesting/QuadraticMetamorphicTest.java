package quadraticsolvertest.metamorphictesting;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class QuadraticMetamorphicTest {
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
    
}

