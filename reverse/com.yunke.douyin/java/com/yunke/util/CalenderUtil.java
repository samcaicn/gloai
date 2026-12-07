package com.yunke.util;
public class CalenderUtil {

    public CalenderUtil()
    {
        return;
    }

    public static String getCalendar()
    {
        try {
            return new java.text.SimpleDateFormat("yyyy-MM-dd_").format(new java.util.Date());
        } catch (Exception) {
            return "";
        }
    }
}
