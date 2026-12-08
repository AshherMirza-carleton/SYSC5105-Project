package datehelpertest.categorypartitiontesting;

import datehelpertest.utils.DateHelperOracle;
import org.junit.jupiter.api.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

import datehelper.DateHelper;
import datehelpertest.utils.DateHelperBlockTestGenerator;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.text.ParseException;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class CategoryPartitioningTests {
    private static MockedStatic<Calendar> calendarMockedStatic;

    @BeforeAll
    static void generateTestCases() {
        // Generate values
        DateHelperBlockTestGenerator gen = new DateHelperBlockTestGenerator();
        // gen getDaysBetween
        gen.generate("CategoryTestInput_getDaysBetweenTwoDate.txt",
                "CategoryTestOutput_getDaysBetweenTwoDate.txt",
                DateHelperBlockTestGenerator.combinationTypes.BCC);
        gen.reset();
        // gen getHoursBetween
        gen.generate("CategoryTestInput_getHoursBetweenTwoDate.txt",
                "CategoryTestOutput_getHoursBetweenTwoDate.txt",
                DateHelperBlockTestGenerator.combinationTypes.BCC);
        gen.reset();
        // gen getMinutesBetween
        gen.generate("CategoryTestInput_getMinutesBetweenTwoDate.txt",
                "CategoryTestOutput_getMinutesBetweenTwoDate.txt",
                DateHelperBlockTestGenerator.combinationTypes.BCC);
        gen.reset();
        // gen dateFromDays
        gen.generate("CategoryTestInput_getDateFromDays.txt",
                "CategoryTestOutput_getDateFromDays.txt",
                DateHelperBlockTestGenerator.combinationTypes.BCC);
        gen.reset();
        // parse date one
        gen.generate("CategoryTestInput_parseAnyDate.txt",
                "CategoryTestOutput_parseAnyDate.txt",
                DateHelperBlockTestGenerator.combinationTypes.BCC);
        gen.reset();
        // parse date two
        gen.generate("CategoryTestInput_getDateFromDays.txt",
                "CategoryTestOutput_getDateFromDays.txt",
                DateHelperBlockTestGenerator.combinationTypes.BCC);
        gen.reset();
        // gen getDesiredFormat one param
        gen.generate("CategoryTestInput_getDesiredFormat1.txt",
                "CategoryTestOutput_getDesiredFormat1.txt",
                DateHelperBlockTestGenerator.combinationTypes.BCC);
        gen.reset();
        // gen getDesiredFormat two param
        gen.generate("CategoryTestInput_getDesiredFormat2.txt",
                "CategoryTestOutput_getDesiredFormat2.txt",
                DateHelperBlockTestGenerator.combinationTypes.BCC);
        gen.reset();
    }

    // ----------------------------------------- VALID TEST CASES -------------------------------------------------
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getDaysBetweenTwoDate_ValidSet.txt",numLinesToSkip = 1)
    void getDaysBetweenTwoDateTest(String oldDate, String newDate, DateHelper.DateFormats format){
        Long expected = DateHelperOracle.expectedDays(oldDate, newDate, format);
        Long result = DateHelper.getDaysBetweenTwoDate(oldDate, newDate, format);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getHoursBetweenTwoDate_ValidSet.txt",numLinesToSkip = 1)
    void getHoursBetweenTwoDateTest(String oldDate, String newDate, DateHelper.DateFormats format){
        Long expected = DateHelperOracle.expectedHours(oldDate, newDate, format);
        Long result = DateHelper.getHoursBetweenTwoDate(oldDate, newDate, format);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getMinutesBetweenTwoDate_ValidSet.txt",numLinesToSkip = 1)
    void getMinutesBetweenTwoDatesTest(String oldDate, String newDate, DateHelper.DateFormats format){
        Long expected = DateHelperOracle.expectedMinutes(oldDate, newDate, format);
        Long result = DateHelper.getMinutesBetweenTwoDates(oldDate, newDate, format);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getDateFromDays_ValidSet.txt",numLinesToSkip = 1)
    void getDateFromDaysTest(int num){
        // Mock the calendar so it resets.
        try (MockedStatic<Calendar> mocked = Mockito.mockStatic(Calendar.class, Mockito.CALLS_REAL_METHODS)) {
            mocked.when(Calendar::getInstance).thenAnswer(invocation ->
                    new GregorianCalendar(2000, Calendar.JANUARY, 1, 12, 0));

            String result = DateHelper.getDateFromDays(num);
            String expected = DateHelperOracle.expectedGetDateFromDays(num);

            assertEquals(expected, result);
        }
    }

    // One param parse date
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_parseAnyDate_ValidSet.txt",numLinesToSkip = 1)
    void parseOneParamTest(String date){
        long result = DateHelper.parseAnyDate(date);
        long expected = DateHelperOracle.expectedParseAnyDate(date);
        assertEquals(expected,result);
    }

    // Two param parse date
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_parseDate_ValidSet.txt",numLinesToSkip = 1)
    void parseTwoParamTest(DateHelper.DateFormats format, String date){
        long result = DateHelper.parseDate(date,format);
        long expected = DateHelperOracle.expectedParseDate(date, format);
        assertEquals(expected,result);
    }

    // One param desired format
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getDesiredFormat1_ValidSet.txt",numLinesToSkip = 1)
    void getDesiredFormatOneParamTest(DateHelper.DateFormats format){
        String result = DateHelper.getDesiredFormat(format);
        String expected = DateHelperOracle.expectedDesiredFormat(format);
        assertEquals(expected,result);
    }

    // Two param desired format
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getDesiredFormat2_ValidSet.txt",numLinesToSkip = 1)
    void getDesiredFormatTwoParamTest(DateHelper.DateFormats format, long date){
        String result = DateHelper.getDesiredFormat(format,date);
        String expected = DateHelperOracle.expectedDesiredFormat(format,date);
        assertEquals(expected,result);
    }

    // ----------------------------------------- ERROR TEST CASES -------------------------------------------------

    //TODO: add between tests here
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getDaysBetweenTwoDate_ErrorSet.txt",numLinesToSkip = 1)
    void getDaysBetweenTwoDateErrorTest(String oldDate, String newDate, String format){
        if (oldDate == null || oldDate.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () ->
                    DateHelper.getDaysBetweenTwoDate(null, newDate, DateHelper.DateFormats.valueOf(format)));
        }
        if (newDate == null || newDate.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () ->
                    DateHelper.getDaysBetweenTwoDate(oldDate, null, DateHelper.DateFormats.valueOf(format)));
        }
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () -> DateHelper.getDaysBetweenTwoDate(oldDate, newDate, null));
        }
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getHoursBetweenTwoDate_ErrorSet.txt",numLinesToSkip = 1)
    void getHoursBetweenTwoDateErrorTest(String oldDate, String newDate, String format){
        if (oldDate == null || oldDate.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () ->
                    DateHelper.getHoursBetweenTwoDate(null, newDate, DateHelper.DateFormats.valueOf(format)));
        }
        if (newDate == null || newDate.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () ->
                    DateHelper.getHoursBetweenTwoDate(oldDate, null, DateHelper.DateFormats.valueOf(format)));
        }
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () -> DateHelper.getHoursBetweenTwoDate(oldDate, newDate, null));
        }
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getMinutesBetweenTwoDate_ErrorSet.txt",numLinesToSkip = 1)
    void getMinutesBetweenTwoDatesErrorTest(String oldDate, String newDate, String format){
        if (oldDate == null || oldDate.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () ->
                    DateHelper.getMinutesBetweenTwoDates(null, newDate, DateHelper.DateFormats.valueOf(format)));
        }
        if (newDate == null || newDate.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () ->
                    DateHelper.getMinutesBetweenTwoDates(oldDate, null, DateHelper.DateFormats.valueOf(format)));
        }
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () -> DateHelper.getMinutesBetweenTwoDates(oldDate, newDate, null));
        }
    }

    // One param parse date
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_parseAnyDate_ErrorSet.txt",numLinesToSkip = 1)
    void parseOneParamErrorTest(String date){
        if (date.compareTo("null") == 0) {
            assertEquals(0L, DateHelper.parseAnyDate(null));
        } else {
            String finalDate = date;
            assertThrows(ParseException.class, () -> DateHelper.parseAnyDate(finalDate));
            assertEquals(0L, DateHelper.parseAnyDate(date));
        }
    }

    // Two param parse date
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_parseDate_ErrorSet.txt",numLinesToSkip = 1)
    void parseTwoParamErrorTest(String format, String date){
        if (format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () -> DateHelper.parseDate(date, null));
        } else {
            if (date == null) {
                assertThrows(NullPointerException.class,
                        () -> DateHelper.parseDate(null, DateHelper.DateFormats.valueOf(format)));
            } else {
                long result = DateHelper.parseDate(date, DateHelper.DateFormats.valueOf(format));
                // Use the same generation as in Block.
                Calendar target = Calendar.getInstance();
                target.clear();
                target.set(2026, Calendar.NOVEMBER, 13, 12, 0, 0);
                long targetTime = target.getTimeInMillis();

                assertTrue(result == 0L || result != targetTime);
            }
        }
    }

    // One param desired format
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getDesiredFormat1_ErrorSet.txt",numLinesToSkip = 1)
    void getDesiredFormatOneParamErrorTest(String format){
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () -> DateHelper.getDesiredFormat(null));
        }
    }

    // Two param desired format
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CategoryTestOutput_getDesiredFormat2_ErrorSet.txt",numLinesToSkip = 1)
    void getDesiredFormatTwoParamErrorTest(String format, long date){
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () -> DateHelper.getDesiredFormat(null, date));
        } else {
            assertThrows(NullPointerException.class, () -> DateHelper.getDesiredFormat(DateHelper.DateFormats.valueOf(format), date));
        }
    }

}
