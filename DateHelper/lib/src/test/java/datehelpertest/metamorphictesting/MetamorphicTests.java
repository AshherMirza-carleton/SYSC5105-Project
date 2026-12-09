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
        // getDaysBetweenTwoDate -------------------------------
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

        // getHoursBetweenTwoDate -------------------------------
        // Assert with regular seeded inputs
        assert(DateHelper.getHoursBetweenTwoDate(oldDate,newDate,format) > DateHelper.getHoursBetweenTwoDate(oldDate,newDate,inverseFormat));
        assert(0L > DateHelper.getHoursBetweenTwoDate(oldDate,newDate,inverseFormat));

        // Generate and assert with additional inputs
        // Shift date new date input forward more to test if assertion still holds.
        // Reset old/newer
        old = LocalDate.parse(oldDate, DateTimeFormatter.ofPattern(format.getDateFormat()));
        newer = LocalDate.parse(newDate, DateTimeFormatter.ofPattern(format.getDateFormat()));
        for (int i = 1; i < 7; i++){
            int shift = i * 3; // Shift by an arbitary number of days
            String shiftedOld = old.plusDays(shift).format(DateTimeFormatter.ofPattern(format.getDateFormat()));
            String shiftedNew = newer.plusDays(shift).format(DateTimeFormatter.ofPattern(format.getDateFormat()));

            assert(DateHelper.getHoursBetweenTwoDate(shiftedOld,shiftedNew,format) >
                    DateHelper.getHoursBetweenTwoDate(shiftedOld,shiftedNew,inverseFormat));
            assert(0L > DateHelper.getHoursBetweenTwoDate(shiftedOld,shiftedNew,inverseFormat));
        }

        // getMinutesBetweenTwoDates -------------------------------
        // Assert with regular seeded inputs
        assert(DateHelper.getMinutesBetweenTwoDates(oldDate,newDate,format) > DateHelper.getMinutesBetweenTwoDates(oldDate,newDate,inverseFormat));
        assert(0L > DateHelper.getMinutesBetweenTwoDates(oldDate,newDate,inverseFormat));

        // Generate and assert with additional inputs
        // Shift date new date input forward more to test if assertion still holds.
        // Reset old/newer
        old = LocalDate.parse(oldDate, DateTimeFormatter.ofPattern(format.getDateFormat()));
        newer = LocalDate.parse(newDate, DateTimeFormatter.ofPattern(format.getDateFormat()));
        for (int i = 1; i < 7; i++){
            int shift = i * 3; // Shift by an arbitary number of days
            String shiftedOld = old.plusDays(shift).format(DateTimeFormatter.ofPattern(format.getDateFormat()));
            String shiftedNew = newer.plusDays(shift).format(DateTimeFormatter.ofPattern(format.getDateFormat()));

            assert(DateHelper.getMinutesBetweenTwoDates(shiftedOld,shiftedNew,format) >
                    DateHelper.getMinutesBetweenTwoDates(shiftedOld,shiftedNew,inverseFormat));
            assert(0L > DateHelper.getMinutesBetweenTwoDates(shiftedOld,shiftedNew,inverseFormat));
        }
    }

    @ParameterizedTest
    @CsvSource(value = {
            "11/11/20,S_DDMMyy"
    })
    void MR2Test(String date, DateHelper.DateFormats format){
        // getDaysBetweenTwoDate -------------------------------
        // Assert with regular seeded inputs
        assert(DateHelper.getDaysBetweenTwoDate(date,date,format) == 0);

        // Generate and assert with additional inputs
        // Shift date new date input forward more to test if assertion still holds.
        LocalDate old = LocalDate.parse(date, DateTimeFormatter.ofPattern(format.getDateFormat()));
        for (int i = 1; i < 7; i++){
            int shift = i * 3; // Shift by an arbitary number of days
            String shiftedDate = old.plusDays(shift).format(DateTimeFormatter.ofPattern(format.getDateFormat()));

            assert(DateHelper.getDaysBetweenTwoDate(shiftedDate,shiftedDate,format) == 0);
        }

        // getHoursBetweenTwoDate -------------------------------
        // Assert with regular seeded inputs
        assert(DateHelper.getHoursBetweenTwoDate(date,date,format) == 0);

        // Generate and assert with additional inputs
        // Shift date new date input forward more to test if assertion still holds.
        old = LocalDate.parse(date, DateTimeFormatter.ofPattern(format.getDateFormat()));
        for (int i = 1; i < 7; i++){
            int shift = i * 3; // Shift by an arbitary number of days
            String shiftedDate = old.plusDays(shift).format(DateTimeFormatter.ofPattern(format.getDateFormat()));

            assert(DateHelper.getHoursBetweenTwoDate(shiftedDate,shiftedDate,format) == 0);
        }

        // getMinutesBetweenTwoDates -------------------------------
        // Assert with regular seeded inputs
        assert(DateHelper.getMinutesBetweenTwoDates(date,date,format) == 0);

        // Generate and assert with additional inputs
        // Shift date new date input forward more to test if assertion still holds.
        old = LocalDate.parse(date, DateTimeFormatter.ofPattern(format.getDateFormat()));
        for (int i = 1; i < 7; i++){
            int shift = i * 3; // Shift by an arbitary number of days
            String shiftedDate = old.plusDays(shift).format(DateTimeFormatter.ofPattern(format.getDateFormat()));

            assert(DateHelper.getMinutesBetweenTwoDates(shiftedDate,shiftedDate,format) == 0);
        }

    }

    void MR3Test(){}
}
