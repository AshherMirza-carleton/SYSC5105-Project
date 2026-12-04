package datehelpertest.categorypartitiontesting;

import android.text.format.DateUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import static org.junit.jupiter.api.Assertions.*;

import datehelper.DateHelper;
import datehelpertest.utils.DateHelperCategoryTestGenerator;

public class GetBetweenTwoDatesTest {
    // private MockedStatic<DateUtils> dateUtilsMock;

    @BeforeAll
    static void setUp() {
        // dateUtilsMock = mockStatic(DateUtils.class);
        DateHelperCategoryTestGenerator gen = new DateHelperCategoryTestGenerator();
    }

//    @AfterEach
//    public void tearDown() {
//        // Mandatory: closes the static mock after every test method
//        dateUtilsMock.close();
//    }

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
}
