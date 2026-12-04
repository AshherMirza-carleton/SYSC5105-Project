package datehelpertest.categorypartitiontesting;

import datehelper.DateHelper;
import datehelpertest.utils.DateHelperCategoryTestGenerator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParseDateTest {

    @BeforeAll
    static void setUp() {
        DateHelperCategoryTestGenerator gen = new DateHelperCategoryTestGenerator();
        // parse date one
        gen.generate("");
        // parse date two
        gen.generate("");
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
}
