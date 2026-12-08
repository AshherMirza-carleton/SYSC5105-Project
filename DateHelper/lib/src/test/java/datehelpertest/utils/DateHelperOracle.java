package datehelpertest.utils;

import datehelper.DateHelper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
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


    public static Long expectedParseAnyDate(String date) {
        long time = 0;
        for (DateHelper.DateFormats format : DateHelper.DateFormats.values()) {
            try {
                time = new SimpleDateFormat(format.getDateFormat(), Locale.getDefault()).parse(date).getTime();
            } catch (Exception ignored) {
                // Try the next format.
            }
        }

        return time;
    }
    public static long expectedParseDate(String value, DateHelper.DateFormats format) {
        try {
            return parse(value, format).getTime();
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
    public static String expectedDesiredFormat(DateHelper.DateFormats format) {
        return new SimpleDateFormat(
                format.getDateFormat(), Locale.getDefault()
        ).format(new Date());
    }

    public static String expectedDesiredFormat(DateHelper.DateFormats format, long timestamp) {
        return new SimpleDateFormat(format.getDateFormat(), Locale.getDefault()).format(new Date(timestamp));
    }

    public static String expectedGetDateFromDays(int numOfDays) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, numOfDays);
        return expectedDesiredFormat(DateHelper.DateFormats.D_DDMMyy_N, cal.getTimeInMillis());
    }
}
