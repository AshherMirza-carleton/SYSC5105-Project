package datehelpertest.categorypartitiontesting;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import android.text.format.DateUtils;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.mockito.Mockito.mockStatic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import datehelper.DateHelper;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

public class PrettifyDateCategoryPartitionTest {
    private long stubTimeStamp = 946684800L; // Year 2000
    private MockedStatic<DateUtils> dateUtilsMock;

    @BeforeEach
    public void setUp() {
        dateUtilsMock = mockStatic(DateUtils.class);
    }

    @AfterEach
    public void tearDown() {
        // Mandatory: closes the static mock after every test method
        dateUtilsMock.close();
    }

    @Test
    void PrettifyDateLongParamTest(){
        dateUtilsMock.when(() -> DateUtils.isToday(stubTimeStamp)).thenReturn(true);
        System.out.println(DateHelper.prettifyDate(stubTimeStamp));
    }
}
