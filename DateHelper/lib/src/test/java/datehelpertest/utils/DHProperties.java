package datehelpertest.utils;

public enum DHProperties {
    // Basic constraints
    SINGLE, ERROR, NOT_NULL, NOT_EMPTY, DATE_FORMAT_PAIR, AS_LONG,
    // Basic properties
    BASE, NULL,
    // Long properties
    ZERO,POSITIVE,NEGATIVE,LEAP_DAY_OFFSET,
    // String properties
    EMPTY,NON_NUMERIC,
    // Time properties
    TODAY_TIME,YESTERDAY_TIME,TOMORROW_TIME,
    // Date properties
    INVALID_DATE, VALID_DATE, VALID_DATE_HM, ALL_VALID_DATE,
    SAME_DATE, OLDER_DATE, NEWER_DATE,
    OLDER_DATE_HOURS, NEWER_DATE_HOURS,
    OLDER_DATE_MINUTES, NEWER_DATE_MINUTES,
    // Date enum specific properties
    ALL_DATE_FORMATS
}


