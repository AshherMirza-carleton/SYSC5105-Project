package datehelpertest.utils;

import datehelper.DateHelper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateHelperOracle {
    private static Date parse(String value, DateHelper.DateFormats format) throws ParseException {
        return new SimpleDateFormat(
                format.getDateFormat(), Locale.getDefault()
        ).parse(value);
    }


}
