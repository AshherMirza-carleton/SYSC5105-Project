package datehelpertest.categorypartitiontesting;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Locale;

import android.text.format.DateUtils;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import org.mockito.MockedStatic;
import static org.mockito.Mockito.mockStatic;
import org.mockito.Mockito;

import datehelper.DateHelper;
import datehelpertest.utils.DateHelperCategoryTestGenerator;

public class PrettifyDateCategoryPartitionTest {
    private long stubTimeStamp = 946702800000L; // TODO: Find long for year 2000
    private MockedStatic<DateUtils> dateUtilsMock;
    private MockedStatic<Locale> localeMock;

    @BeforeAll
    public static void generateTestCase(){
        DateHelperCategoryTestGenerator DHGen = new DateHelperCategoryTestGenerator();
        DHGen.generate("PrettifyDateBlocks.csv");
    }

    @BeforeEach
    public void setUp() {
        dateUtilsMock = mockStatic(DateUtils.class);
        localeMock = mockStatic(Locale.class);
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
