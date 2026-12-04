package datehelpertest.categorypartitiontesting;

import java.util.Locale;

import android.text.format.DateUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.params.ParameterizedTest;
import org.mockito.MockedStatic;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

import java.text.SimpleDateFormat;

import datehelper.DateHelper;
import datehelpertest.utils.DateHelperCategoryTestGenerator;
import org.mockito.internal.matchers.Null;

public class GetBetweenTwoDatesTest {
    private MockedStatic<DateUtils> dateUtilsMock;

    @BeforeEach
    public void setUp() {
        dateUtilsMock = mockStatic(DateUtils.class);
        DateHelperCategoryTestGenerator gen = new DateHelperCategoryTestGenerator();
    }

    @AfterEach
    public void tearDown() {
        // Mandatory: closes the static mock after every test method
        dateUtilsMock.close();
    }

    @ParameterizedTest
    void getDaysTest(String oldDate, String newDate, DateHelper.DateFormats format, Long expectedDays){
        Long result = DateHelper.getDaysBetweenTwoDate(oldDate,newDate,format);
        assertEquals(result, expectedDays);
    }

    @ParameterizedTest
    void getHoursTest(String oldDate, String newDate, DateHelper.DateFormats format, Long expectedDays){

    }

    @Test
    void getMinutesTest(){

    }
}
