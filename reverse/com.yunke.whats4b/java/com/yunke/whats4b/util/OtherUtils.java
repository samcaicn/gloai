package com.yunke.whats4b.util;
public class OtherUtils {
    private static final String TAG = "OtherUtils";

    public OtherUtils()
    {
        return;
    }

    public static long UTCTime2LocalTime(long p4, String p6)
    {
        java.text.ParseException v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        v0_1.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        try {
            String v1_2 = v0_1.parse(v0_1.format(Long.valueOf(p4)));
            v0_1.setTimeZone(java.util.TimeZone.getDefault());
            String v1_5 = v0_1.format(Long.valueOf(v1_2.getTime()));
            try {
                long v4_2 = v0_1.parse(v1_5).getTime();
                return v4_2;
            } catch (java.text.ParseException v0_3) {
                com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("LocationService.UTCTime2LocalTime: parse local time string caught exception. ").append(v1_5).toString(), v0_3);
                return v4_2;
            }
        } catch (java.text.ParseException v0_2) {
            com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("LocationService.UTCTime2LocalTime: parse utc time string caught exception. ").append(v1_5).toString(), v0_2);
            return p4;
        }
        v4_2 = v0_1.parse(v1_5).getTime();
        return v4_2;
    }

    public static short[] bufferByte2ShortLittle(byte[] p1, int p2)
    {
        if ((p1 != null) && (p1.length != 0)) {
            if (p2 == null) {
                p2 = p1.length;
            }
            short[] v2_3 = new short[(p2 / 2)];
            java.nio.ByteBuffer.wrap(p1).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(v2_3);
            return v2_3;
        } else {
            com.yunke.util.YunkeLog.e("OtherUtils", "bufferByte2ShortLittle: invalid input.");
            return 0;
        }
    }

    public static void clearByteBuffer(byte[] p3)
    {
        if (p3 != null) {
            int v0 = p3.length;
            if (v0 != 0) {
                int v2 = 0;
                while (v2 < v0) {
                    p3[v2] = 0;
                    v2++;
                }
            }
        }
        return;
    }

    public static String getCurrentTimeString(String p1)
    {
        return new java.text.SimpleDateFormat(p1).format(java.util.Calendar.getInstance().getTime());
    }

    public static String getDateTimeFromLong(long p1)
    {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date(p1));
    }

    public static long getDateTimeLongFromString(String p3, String p4)
    {
        try {
            String v0_0 = java.util.Calendar.getInstance();
            v0_0.setTime(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p3));
            return v0_0.getTimeInMillis();
        } catch (long v3_1) {
            com.yunke.util.YunkeLog.e(p4, "OtherUtils.getDateTimeLongFromString: caught exception. ", v3_1);
            return -1;
        }
    }

    public static int getDateTimeTypeWithCurDate(long p8)
    {
        if (p8 > 0) {
            int v0_3 = java.util.Calendar.getInstance();
            v0_3.setTime(new java.util.Date(p8));
            int v9 = v0_3.get(1);
            int v2 = v0_3.get(2);
            int v4 = v0_3.get(5);
            v0_3.setTime(new java.util.Date(System.currentTimeMillis()));
            int v5_2 = v0_3.get(1);
            int v6_1 = v0_3.get(2);
            int v0_2 = v0_3.get(5);
            if ((v9 != v5_2) || ((v2 != v6_1) || (v4 != v0_2))) {
                return 2;
            } else {
                return 1;
            }
        } else {
            return -1;
        }
    }

    public static int getDigNumber(int p2)
    {
        Object[] v0_1 = new Object[1];
        v0_1[0] = Integer.valueOf(p2);
        return String.format("%d", v0_1).length();
    }

    public static String getDigtalStr(int p3, int p4)
    {
        StringBuffer v0_0 = com.yunke.whats4b.util.OtherUtils.getDigNumber(p3);
        int v1 = 0;
        if (v0_0 >= p4) {
            Object[] v4_3 = new Object[1];
            v4_3[0] = Integer.valueOf(p3);
            return String.format("%d", v4_3);
        } else {
            Object[] v4_1 = (p4 - v0_0);
            StringBuffer v0_2 = new StringBuffer();
            while (v1 < v4_1) {
                v0_2.append("0");
                v1++;
            }
            v0_2.append(p3);
            return v0_2.toString();
        }
    }

    public static final float getFloatFromString(String p2, float p3)
    {
        try {
            String v2_3 = new Float(p2).floatValue();
            return v2_3;
        } catch (Exception) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getFloatFromString: invalid flaot string -> ").append(v2_3).toString());
            return p3;
        }
    }

    public static int getIntFromString(String p2, int p3)
    {
        try {
            String v2_3 = new Integer(p2).intValue();
            return v2_3;
        } catch (Exception) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getIntFromString: invalid integer string -> ").append(v2_3).toString());
            return p3;
        }
    }

    public static final long getLongFromString(String p2, long p3)
    {
        try {
            String v2_3 = new Long(p2).longValue();
            return v2_3;
        } catch (Exception) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getLongFromString: invalid long string -> ").append(v2_3).toString());
            return p3;
        }
    }

    public static String getUTCDateTimeFromLong(long p2)
    {
        java.text.SimpleDateFormat v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        v0_1.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return v0_1.format(Long.valueOf(p2));
    }

    public static boolean isEmpty(String p1)
    {
        if ((!android.text.TextUtils.isEmpty(p1)) && (!p1.equals("null"))) {
            int v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return v1_2;
    }

    public static boolean isEmpty(java.util.List p0)
    {
        if ((p0 != 0) && (!p0.isEmpty())) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static boolean isEmpty(java.util.Map p0)
    {
        if ((p0 != 0) && (!p0.isEmpty())) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static boolean isEmpty(java.util.Set p0)
    {
        if ((p0 != 0) && (!p0.isEmpty())) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static boolean isEmpty(Object[] p0)
    {
        if ((p0 != 0) && (p0.length != 0)) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static varargs boolean isEmpty(String[] p4)
    {
        int v2 = 0;
        while (v2 < p4.length) {
            if (!android.text.TextUtils.isEmpty(p4[v2])) {
                v2++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    public static boolean isStrDigital(String p1)
    {
        try {
            new Long(p1).longValue();
            return 1;
        } catch (Exception) {
            return 0;
        }
    }

    public static String outputURLConnectionResponse(java.net.URLConnection p8, String p9)
    {
        if (p8 != null) {
            String v4_2 = new StringBuffer();
            java.io.BufferedReader v5 = 0;
            try {
                Exception v8_1 = p8.getInputStream();
                try {
                    java.io.BufferedReader v6_1 = new java.io.BufferedReader(new java.io.InputStreamReader(v8_1, p9));
                    try {
                        while(true) {
                            Exception v9_3 = v6_1.readLine();
                            v4_2.append(v9_3);
                        }
                        Exception v9_4 = v4_2.toString();
                        try {
                            v6_1.close();
                        } catch (Exception v3_0) {
                            com.yunke.util.YunkeLog.e("OtherUtils", "outputURLConnectionResponse: close buffer reader caught exception -> ", v3_0);
                        }
                        if (v8_1 != null) {
                            try {
                                v8_1.close();
                            } catch (Exception v8_2) {
                                com.yunke.util.YunkeLog.e("OtherUtils", "outputURLConnectionResponse: close input stream caught exception -> ", v8_2);
                            }
                        }
                        return v9_4;
                    } catch (Exception v9_2) {
                        v5 = v6_1;
                        com.yunke.util.YunkeLog.e("OtherUtils", "outputURLConnectionResponse: caught exception -> ", v9_2);
                        if (v5 != null) {
                            try {
                                v5.close();
                            } catch (Exception v9_5) {
                                com.yunke.util.YunkeLog.e("OtherUtils", "outputURLConnectionResponse: close buffer reader caught exception -> ", v9_5);
                            }
                        }
                        if (v8_1 != null) {
                            try {
                                v8_1.close();
                            } catch (Exception v8_4) {
                                com.yunke.util.YunkeLog.e("OtherUtils", "outputURLConnectionResponse: close input stream caught exception -> ", v8_4);
                            }
                        }
                        return "";
                    } catch (Exception v9_1) {
                        v5 = v6_1;
                        if (v5 != null) {
                            try {
                                v5.close();
                            } catch (Exception v3_2) {
                                com.yunke.util.YunkeLog.e("OtherUtils", "outputURLConnectionResponse: close buffer reader caught exception -> ", v3_2);
                            }
                        }
                        if (v8_1 != null) {
                            try {
                                v8_1.close();
                            } catch (Exception v8_3) {
                                com.yunke.util.YunkeLog.e("OtherUtils", "outputURLConnectionResponse: close input stream caught exception -> ", v8_3);
                            }
                        }
                        throw v9_1;
                    }
                    if (v9_3 != null) {
                    }
                } catch (Exception v9_2) {
                }
            } catch (Exception v9_2) {
                v8_1 = 0;
            } catch (Exception v9_1) {
                v8_1 = 0;
            } catch (Exception v9_1) {
            }
        } else {
            return "";
        }
    }

    public static String[] parseStringFromJson(String p5, String[] p6)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            try {
                String v0_3 = new org.json.JSONObject(p5);
                Exception v5_2 = p6.length;
                String[] v2 = new String[v5_2];
                int v3 = 0;
            } catch (Exception v5_1) {
                com.yunke.util.YunkeLog.e("OtherUtils", "parseStringFromJson: caught exception -> ", v5_1);
                return 0;
            }
            while (v3 < v5_2) {
                v2[v3] = v0_3.getString(p6[v3]);
                v3++;
            }
            return v2;
        } else {
            return 0;
        }
    }

    public static void sleepThread(long p1)
    {
        try {
            Thread.sleep(p1);
        } catch (Exception v1_1) {
            com.yunke.util.YunkeLog.e("OtherUtils", "sleepThread: caught exception -> ", v1_1);
        }
        return;
    }
}
