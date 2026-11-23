package datehelpertest.categorypartitiontesting;

import java.time.Duration;
import java.util.Locale;

import android.text.format.DateUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import org.mockito.MockedStatic;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;
import org.mockito.Mockito;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import datehelper.DateHelper;
import datehelpertest.utils.DateHelperCategoryTestGenerator;

public class PrettifyDateCategoryPartitionTest {
    private final long stubTimeStamp = 1700000000000L; // TODO: Find long for year 2000
    private MockedStatic<DateUtils> dateUtilsMock;
    private MockedStatic<Locale> localeMock;

    @BeforeEach
    public void setUp() {
        dateUtilsMock = mockStatic(DateUtils.class);
//        localeMock = mockStatic(Locale.class);
    }

    @AfterEach
    public void tearDown() {
        // Mandatory: closes the static mock after every test method
        dateUtilsMock.close();
    }

    @Test
    void prettifyDate_formatsAsTimeOnly(){
        // testing gen
        DateHelperCategoryTestGenerator DHGen = new DateHelperCategoryTestGenerator();
        DHGen.generate("src/test/resources/PrettifyDateBlocks.csv");

        dateUtilsMock.when(() -> DateUtils.isToday(stubTimeStamp)).thenReturn(true);

        String actual = DateHelper.prettifyDate(stubTimeStamp);
        String expected = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(stubTimeStamp);

        assertEquals(expected, actual);
    }

    @Test
    void prettifyDate_formatsAsTimeAndDate(){
        // testing gen
        DateHelperCategoryTestGenerator DHGen = new DateHelperCategoryTestGenerator();
        DHGen.generate("src/test/resources/PrettifyDateBlocks.csv");

        dateUtilsMock.when(() -> DateUtils.isToday(stubTimeStamp)).thenReturn(false);

        String actual = DateHelper.prettifyDate(stubTimeStamp);
        String expected = new SimpleDateFormat("dd MMM hh:mm a", Locale.getDefault()).format(stubTimeStamp);

        assertEquals(expected, actual);
    }
}
