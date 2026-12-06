package datehelpertest.utils;

import datehelper.DateHelper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class DateHelperOracle {
    private static Date parse(String value, DateHelper.DateFormats format) throws ParseException {
        return new SimpleDateFormat(
                format.getDateFormat(), Locale.getDefault()
        ).parse(value);
    }

    // Used a similar method to DateHelper to find difference between two dates.
    private static Long difference(String old, String newDate, DateHelper.DateFormats format, TimeUnit unit) {
        try {
            long oldMillis = parse(old, format).getTime();
            long newMillis = parse(newDate, format).getTime();
            return unit.convert(oldMillis - newMillis, TimeUnit.MILLISECONDS);
        } catch (ParseException e) {
            return null;
        }
    }

    public static Long expectedDays(String old, String newDate, DateHelper.DateFormats format) {
        return difference(old, newDate, format, TimeUnit.DAYS);
    }

    public static Long expectedHours(String old, String newDate, DateHelper.DateFormats format) {
        return difference(old, newDate, format, TimeUnit.HOURS);
    }

    public static Long expectedMinutes(String old, String newDate, DateHelper.DateFormats format) {
        return difference(old, newDate, format, TimeUnit.MINUTES);
    }
}
