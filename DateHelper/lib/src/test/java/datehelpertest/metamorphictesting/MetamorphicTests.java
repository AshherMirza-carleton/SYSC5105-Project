package datehelpertest.metamorphictesting;

import datehelper.DateHelper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class MetamorphicTests {

    @ParameterizedTest
    @CsvSource(value = {
            "11/11/20,12/11/20,S_DDMMyy,S_YYMMDD"
    })
    void MR1Test(String oldDate, String newDate, DateHelper.DateFormats format, DateHelper.DateFormats inverseFormat) {
        // Assert with regular seeded inputs
        assert(DateHelper.getDaysBetweenTwoDate(oldDate,newDate,format) > DateHelper.getDaysBetweenTwoDate(oldDate,newDate,inverseFormat));
        assert(0L > DateHelper.getDaysBetweenTwoDate(oldDate,newDate,inverseFormat));

        // Generate and assert with additional inputs

    }

    void MR2Test(){}

    void MR3Test(){}
}
