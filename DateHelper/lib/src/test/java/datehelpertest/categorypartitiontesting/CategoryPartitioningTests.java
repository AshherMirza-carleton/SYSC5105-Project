package datehelpertest.categorypartitiontesting;

import org.junit.jupiter.api.BeforeAll;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import static org.junit.jupiter.api.Assertions.*;

import datehelper.DateHelper;
import datehelpertest.utils.DateHelperBlockTestGenerator;

public class CategoryPartitioningTests {
    // private MockedStatic<DateUtils> dateUtilsMock;

    @BeforeAll
    static void setUp() {
        // dateUtilsMock = mockStatic(DateUtils.class);
        DateHelperBlockTestGenerator gen = new DateHelperBlockTestGenerator();
        // gen getDaysBetween
        gen.generate("","");
        // gen getHoursBetween
        gen.generate("","");
        // gen getMinutesBetween
        gen.generate("","");
        // gen dateFromDays
        gen.generate("","");
        // parse date one
        gen.generate("","");
        // parse date two
        gen.generate("","");
    }

    @ParameterizedTest
    @CsvFileSource(resources = "",numLinesToSkip = 1)
    void getDaysTest(String oldDate, String newDate, DateHelper.DateFormats format, Long expectedDays){
        Long result = DateHelper.getDaysBetweenTwoDate(oldDate,newDate,format);
        assertEquals(result, expectedDays);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "",numLinesToSkip = 1)
    void getHoursTest(String oldDate, String newDate, DateHelper.DateFormats format, Long expectedDays){
        Long result = DateHelper.getHoursBetweenTwoDate(oldDate,newDate,format);
        assertEquals(result, expectedDays);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "",numLinesToSkip = 1)
    void getMinutesTest(String oldDate, String newDate, DateHelper.DateFormats format, Long expectedDays){
        Long result = DateHelper.getMinutesBetweenTwoDates(oldDate,newDate,format);
        assertEquals(result, expectedDays);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "",numLinesToSkip = 1)
    void getDateFromDaysTest(int num, String expectedDate){
        String result = DateHelper.getDateFromDays(num);
        assertEquals(result, expectedDate);
    }

    // One param parse date
    @ParameterizedTest
    @CsvFileSource(resources = "",numLinesToSkip = 1)
    void parseOneParamTest(String date, long expectedFormat){
        long result = DateHelper.parseAnyDate(date);
        assertEquals(result,expectedFormat);
    }

    // Two param parse date
    @ParameterizedTest
    @CsvFileSource(resources = "",numLinesToSkip = 1)
    void parseTwoParamTest(String date, DateHelper.DateFormats format, long expectedFormat){
        long result = DateHelper.parseDate(date,format);
        assertEquals(result,expectedFormat);
    }

    // One param desired format
    @ParameterizedTest
    @CsvFileSource(resources = "",numLinesToSkip = 1)
    void getDesiredFormatOneParamTest(DateHelper.DateFormats format, String expectedFormat){
        String result = DateHelper.getDesiredFormat(format);
        assertEquals(result,expectedFormat);
    }

    // Two param desired format
    @ParameterizedTest
    @CsvFileSource(resources = "",numLinesToSkip = 1)
    void getDesiredFormatTwoParamTest(DateHelper.DateFormats format, long date, String expectedFormat){
        String result = DateHelper.getDesiredFormat(format,date);
        assertEquals(result,expectedFormat);
    }
}
