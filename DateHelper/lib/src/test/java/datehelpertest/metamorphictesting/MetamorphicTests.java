package datehelpertest.metamorphictesting;

import datehelper.DateHelper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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
        // Shift date new date input forward more to test if assertion still holds.
        LocalDate old = LocalDate.parse(oldDate, DateTimeFormatter.ofPattern(format.getDateFormat()));
        LocalDate newer = LocalDate.parse(newDate, DateTimeFormatter.ofPattern(format.getDateFormat()));
        for (int i = 1; i < 7; i++){
            int shift = i * 3; // Shift by an arbitary number of days
            String shiftedOld = old.plusDays(shift).format(DateTimeFormatter.ofPattern(format.getDateFormat()));
            String shiftedNew = newer.plusDays(shift).format(DateTimeFormatter.ofPattern(format.getDateFormat()));

            assert(DateHelper.getDaysBetweenTwoDate(shiftedOld,shiftedNew,format) >
                    DateHelper.getDaysBetweenTwoDate(shiftedOld,shiftedNew,inverseFormat));
            assert(0L > DateHelper.getDaysBetweenTwoDate(shiftedOld,shiftedNew,inverseFormat));
        }
    }

    void MR2Test(String oldDate, String newDate, DateHelper.DateFormats format){

    }

    void MR3Test(){}
}
