package Services.utils;

import java.sql.Date;

public class DateTimeManager {
    public static java.util.Date convertToUtilDate(Date date) {
        return new java.util.Date(date.getTime());
    }
    public static Date convertToSqlDate(java.util.Date date) {
        return new Date(date.getTime());
    }
    public static Date getCurrentDate() {
        return new Date(System.currentTimeMillis());
    }
    public static Date getDateFromString(String date) {
        return Date.valueOf(date);
    }
    public static String getStringFromDate(Date date) {
        return date.toString();
    }

    public static void main(String[] args) {
        System.out.println(getCurrentDate());
        System.out.println(getStringFromDate(getDateFromString("2021-09-01")));
    }
}
