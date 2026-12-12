package datehelpertest.combinatorialtesting;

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

public class CombinatorialTests {
    @BeforeAll
    static void generateTestCases() {
        DateHelperBlockTestGenerator gen = new DateHelperBlockTestGenerator();
        // gen getDaysBetween pair-wise
        gen.generate("CombinatorialTestInput_getDaysBetweenTwoDate.txt",
                "CombinatorialTestOutput_getDaysBetweenTwoDate_2ndOrder.txt",
                DateHelperBlockTestGenerator.combinationTypes.PW);
        gen.reset();

        // gen getDaysBetween thrice-wise
        gen.generate("CombinatorialTestInput_getDaysBetweenTwoDate.txt",
                "CombinatorialTestOutput_getDaysBetweenTwoDate_3rdOrder.txt",
                DateHelperBlockTestGenerator.combinationTypes.TW);
        gen.reset();

        // parseDate pair-wise
        gen.generate("CombinatorialTestInput_parseDate.txt",
                "CombinatorialTestOutput_parseDate.txt",
                DateHelperBlockTestGenerator.combinationTypes.PW);
        gen.reset();

        // getDesiredFormat pair-wise
        gen.generate("CombinatorialTestInput_getDesiredFormat.txt",
                "CombinatorialTestOutput_getDesiredFormat.txt",
                DateHelperBlockTestGenerator.combinationTypes.PW);
        gen.reset();
    }

    // ----------------------------------------- VALID TEST CASES -------------------------------------------------
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_2ndOrder_ValidSet.txt",numLinesToSkip = 1)
    void getDaysBetweenTwoDate2ndOrderTest(String oldDate, String newDate, DateHelper.DateFormats format){
        Long expected = DateHelperOracle.expectedDays(oldDate, newDate, format);
        Long result = DateHelper.getDaysBetweenTwoDate(oldDate, newDate, format);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_3rdOrder_ValidSet.txt",numLinesToSkip = 1)
    void getDaysBetweenTwoDate3rdOrderTest(String oldDate, String newDate, DateHelper.DateFormats format){
        Long expected = DateHelperOracle.expectedDays(oldDate, newDate, format);
        Long result = DateHelper.getDaysBetweenTwoDate(oldDate, newDate, format);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_2ndOrder_ValidSet.txt",numLinesToSkip = 1)
    void getHoursBetweenTwoDate2ndOrderTest(String oldDate, String newDate, DateHelper.DateFormats format){
        Long expected = DateHelperOracle.expectedHours(oldDate, newDate, format);
        Long result = DateHelper.getHoursBetweenTwoDate(oldDate, newDate, format);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_3rdOrder_ValidSet.txt",numLinesToSkip = 1)
    void getHoursBetweenTwoDate3rdOrderTest(String oldDate, String newDate, DateHelper.DateFormats format){
        Long expected = DateHelperOracle.expectedHours(oldDate, newDate, format);
        Long result = DateHelper.getHoursBetweenTwoDate(oldDate, newDate, format);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_2ndOrder_ValidSet.txt",numLinesToSkip = 1)
    void getMinutesBetweenTwoDate2ndOrderTest(String oldDate, String newDate, DateHelper.DateFormats format){
        Long expected = DateHelperOracle.expectedMinutes(oldDate, newDate, format);
        Long result = DateHelper.getMinutesBetweenTwoDates(oldDate, newDate, format);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_3rdOrder_ValidSet.txt",numLinesToSkip = 1)
    void getMinutesBetweenTwoDate3rdOrderTest(String oldDate, String newDate, DateHelper.DateFormats format){
        Long expected = DateHelperOracle.expectedMinutes(oldDate, newDate, format);
        Long result = DateHelper.getMinutesBetweenTwoDates(oldDate, newDate, format);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_parseDate_ValidSet.txt",numLinesToSkip = 1)
    void parseDateTest(DateHelper.DateFormats format , String date){
        long result = DateHelper.parseDate(date,format);
        long expected = DateHelperOracle.expectedParseDate(date, format);
        assertEquals(expected,result);
    }

    // Two param desired format
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDesiredFormat_ValidSet.txt",numLinesToSkip = 1)
    void getDesiredFormatTest(DateHelper.DateFormats format, long date){
        String result = DateHelper.getDesiredFormat(format,date);
        String expected = DateHelperOracle.expectedDesiredFormat(format,date);
        assertEquals(expected,result);
    }

    // ----------------------------------------- ERROR TEST CASES -------------------------------------------------

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_2ndOrder_ErrorSet.txt",numLinesToSkip = 1)
    void getDaysBetweenTwoDate2ndOrderErrorTest(String oldDate, String newDate, String format){
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class,
                    () -> DateHelper.getDaysBetweenTwoDate(oldDate, newDate, null));
        } else {
            DateHelper.DateFormats dateFormat = DateHelper.DateFormats.valueOf(format);
            try {
                Long result = DateHelper.getDaysBetweenTwoDate(oldDate, newDate, dateFormat);
                assertNull(result);
            } catch (NullPointerException e) {
                assertThrows(NullPointerException.class, () -> {throw e;});
            }
        }
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_3rdOrder_ErrorSet.txt",numLinesToSkip = 1)
    void getDaysBetweenTwoDate3rdOrderErrorTest(String oldDate, String newDate, String format){
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class,
                    () -> DateHelper.getDaysBetweenTwoDate(oldDate, newDate, null));
        } else {
            DateHelper.DateFormats dateFormat = DateHelper.DateFormats.valueOf(format);
            try {
                Long result = DateHelper.getDaysBetweenTwoDate(oldDate, newDate, dateFormat);
                assertNull(result);
            } catch (NullPointerException e) {
                assertThrows(NullPointerException.class, () -> {throw e;});
            }
        }
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_2ndOrder_ErrorSet.txt",numLinesToSkip = 1)
    void getHoursBetweenTwoDate2ndOrderErrorTest(String oldDate, String newDate, String format){
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class,
                    () -> DateHelper.getHoursBetweenTwoDate(oldDate, newDate, null));
        } else {
            DateHelper.DateFormats dateFormat = DateHelper.DateFormats.valueOf(format);
            try {
                Long result = DateHelper.getHoursBetweenTwoDate(oldDate, newDate, dateFormat);
                assertNull(result);
            } catch (NullPointerException e) {
                assertThrows(NullPointerException.class, () -> {throw e;});
            }
        }
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_3rdOrder_ErrorSet.txt",numLinesToSkip = 1)
    void getHoursBetweenTwoDate3rdOrderErrorTest(String oldDate, String newDate, String format){
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class,
                    () -> DateHelper.getHoursBetweenTwoDate(oldDate, newDate, null));
        } else {
            DateHelper.DateFormats dateFormat = DateHelper.DateFormats.valueOf(format);
            try {
                Long result = DateHelper.getHoursBetweenTwoDate(oldDate, newDate, dateFormat);
                assertNull(result);
            } catch (NullPointerException e) {
                assertThrows(NullPointerException.class, () -> {throw e;});
            }
        }
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_2ndOrder_ErrorSet.txt",numLinesToSkip = 1)
    void getMinutesBetweenTwoDate2ndOrderErrorTest(String oldDate, String newDate, String format){
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class,
                    () -> DateHelper.getMinutesBetweenTwoDates(oldDate, newDate, null));
        } else {
            DateHelper.DateFormats dateFormat = DateHelper.DateFormats.valueOf(format);
            try {
                Long result = DateHelper.getMinutesBetweenTwoDates(oldDate, newDate, dateFormat);
                assertNull(result);
            } catch (NullPointerException e) {
                assertThrows(NullPointerException.class, () -> {throw e;});
            }
        }
    }

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDaysBetweenTwoDate_3rdOrder_ErrorSet.txt",numLinesToSkip = 1)
    void getMinutesBetweenTwoDate3rdOrderErrorTest(String oldDate, String newDate, String format){
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class,
                    () -> DateHelper.getMinutesBetweenTwoDates(oldDate, newDate, null));
        } else {
            DateHelper.DateFormats dateFormat = DateHelper.DateFormats.valueOf(format);
            try {
                Long result = DateHelper.getMinutesBetweenTwoDates(oldDate, newDate, dateFormat);
                assertNull(result);
            } catch (NullPointerException e) {
                assertThrows(NullPointerException.class, () -> {throw e;});
            }
        }
    }

    // Two param parse date
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_parseDate_ErrorSet.txt",numLinesToSkip = 1)
    void parseDateErrorTest(String format, String date){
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

    // Two param desired format
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/test-outputs/CombinatorialTestOutput_getDesiredFormat_ErrorSet.txt",numLinesToSkip = 1)
    void getDesiredFormatTwoParamErrorTest(String format, long date){
        if (format == null || format.compareTo("null") == 0) {
            assertThrows(NullPointerException.class, () -> DateHelper.getDesiredFormat(null, date));
        } else {
            assertThrows(NullPointerException.class, () -> DateHelper.getDesiredFormat(DateHelper.DateFormats.valueOf(format), date));
        }
    }
}
