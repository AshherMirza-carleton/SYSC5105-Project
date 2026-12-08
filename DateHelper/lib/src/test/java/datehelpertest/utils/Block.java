package datehelpertest.utils;

import datehelper.DateHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

public class Block {
    private String id;
    private ArrayList<DHProperties> properties;
    private ArrayList<DHProperties> constraints;
    // only used for ALL_DATE_FORMAT, null otherwise
    private DateHelper.DateFormats format;

    public Block(String id, ArrayList<String> properties, ArrayList<String> constraints, DateHelper.DateFormats format) {
        this.id = id;
        this.properties = new ArrayList<>();
        this.constraints = new ArrayList<>();
        for ( String p: properties) {
            this.properties.add(DHProperties.valueOf(p.trim().toUpperCase()));
        }
        for ( String c: constraints) {
            this.constraints.add(DHProperties.valueOf(c.trim().toUpperCase()));
        }
        // only used for ALL_DATE_FORMAT and ALL_VALID_DATE
        this.format = format;
        // remove base if format is not S_DDMMyyHHMMA, which is out set base for all dateformats
        if (format != DateHelper.DateFormats.S_DDMMyyHHMMA && this.properties.contains(DHProperties.BASE)) {
            this.properties.remove(DHProperties.BASE);
        }
    }

    public boolean isConstraint(DHProperties c){
        return constraints.contains(c);
    }
    public void addConstraint(DHProperties c){
        this.constraints.add(c);
    }

    public ArrayList<DHProperties> getProperties() {
        return properties;
    }

    public String getId() {
        return id;
    }
    public DateHelper.DateFormats getFormat(){
        return format;
    }

    public String generateValues() {
        String val = "";
        for (DHProperties p: properties) {
            switch (p){
                // Number vals
                case NEGATIVE -> val = "-100";
                case POSITIVE -> val = "100";
                case ZERO -> val = "0";
                case LEAP_DAY_OFFSET -> val = "59";
                // Null
                case NULL -> val = "null";
                case EMPTY -> val = "";
                // Generic base dates
                case VALID_DATE -> val = "11/11/2026";
                case VALID_DATE_HM -> {
                    if (isConstraint(DHProperties.AS_LONG)) {
                        val = Long.toString(1794416400000L);
                    } else {
                        val = "11/11/2026, 12:00p.m.";
                    }
                }
                case INVALID_DATE -> val = "bad-fake-date";
                // dates for between methods
                case SAME_DATE -> val = "11/11/2026, 12:00";
                case NEWER_DATE -> val = "12/11/2026, 12:00";
                case OLDER_DATE -> val = "10/11/2026, 12:00";
                case NEWER_DATE_HOURS -> val = "11/11/2026, 13:00";
                case OLDER_DATE_HOURS -> val = "11/11/2026, 11:00";
                case NEWER_DATE_MINUTES -> val = "11/11/2026, 12:01";
                case OLDER_DATE_MINUTES -> val = "11/11/2026, 11:59";
                // dates based on enum format
                case ALL_DATE_FORMATS -> val = format.name();
                case ALL_VALID_DATE -> {
                    Calendar base = new GregorianCalendar(2026, Calendar.NOVEMBER, 13, 12, 0);
                    base.set(Calendar.SECOND, 0);
                    base.set(Calendar.MILLISECOND, 0);
                    if (isConstraint(DHProperties.AS_LONG)) {
                        val = Long.toString(base.getTimeInMillis());
                    } else {
                        val = new SimpleDateFormat(format.getDateFormat(), Locale.getDefault()).format(base.getTime());
                    }
                }
            }
        }
        return  val;
    }
}
