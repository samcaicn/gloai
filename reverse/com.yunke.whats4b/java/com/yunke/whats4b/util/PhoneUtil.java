package com.yunke.whats4b.util;
public class PhoneUtil {
    private static final Object[] Double = None;
    public static final int NETWORKTYPE_GPRS = 1;
    public static final int NETWORKTYPE_INVALID = 0;
    public static final int NETWORKTYPE_WIFI = 2;
    private static com.yunke.whats4b.util.PhoneUtil instance;
    private android.content.Context act;
    private android.telephony.TelephonyManager tm;

    static PhoneUtil()
    {
        return;
    }

    private PhoneUtil(android.content.Context p2)
    {
        this.tm = ((android.telephony.TelephonyManager) p2.getSystemService("phone"));
        this.act = p2;
        return;
    }

    public static long get12HourTime(android.content.Context p3)
    {
        return p3.getSharedPreferences("pictureHourTime", 0).getLong("hourTime12", 0);
    }

    public static long get24HourTime(android.content.Context p3)
    {
        return p3.getSharedPreferences("pictureHourTime", 0).getLong("hourTime24", 0);
    }

    public static long get48HourTime(android.content.Context p3)
    {
        return p3.getSharedPreferences("pictureHourTime", 0).getLong("hourTime48", 0);
    }

    public static long get6HourTime(android.content.Context p3)
    {
        return p3.getSharedPreferences("pictureHourTime", 0).getLong("hourTime6", 0);
    }

    public static long get72HourTime(android.content.Context p3)
    {
        return p3.getSharedPreferences("pictureHourTime", 0).getLong("hourTime72", 0);
    }

    public static int getBackUpDataBaseRadomTime(android.content.Context p2)
    {
        return p2.getSharedPreferences("backUpData", 0).getInt("backUpRadomTime", 0);
    }

    public static int getBackUpSuccessCount(android.content.Context p2)
    {
        return p2.getSharedPreferences("backUpData", 0).getInt("backUpSuccessCount", 0);
    }

    public static int getBackUpTotalCount(android.content.Context p2)
    {
        return p2.getSharedPreferences("backUpData", 0).getInt("backUpTotalCount", 0);
    }

    public static long getBeatSendTime(android.content.Context p3)
    {
        return p3.getSharedPreferences("beatSendTime", 0).getLong("beatTime", 0);
    }

    public static String getBrand()
    {
        return android.os.Build.BRAND;
    }

    public static long getFirstNextDayRebootTime(android.content.Context p3)
    {
        return p3.getSharedPreferences("backUpData", 0).getLong("firstNextDayRebootTime", 0);
    }

    public static com.yunke.whats4b.util.PhoneUtil getInstance(android.content.Context p1)
    {
        com.yunke.whats4b.util.PhoneUtil v0_0 = com.yunke.whats4b.util.PhoneUtil.instance;
        if (v0_0 != null) {
            if (v0_0.act != p1) {
                com.yunke.whats4b.util.PhoneUtil.instance = new com.yunke.whats4b.util.PhoneUtil(p1);
            }
        } else {
            com.yunke.whats4b.util.PhoneUtil.instance = new com.yunke.whats4b.util.PhoneUtil(p1);
        }
        return com.yunke.whats4b.util.PhoneUtil.instance;
    }

    public static String getModel()
    {
        return android.os.Build.MODEL;
    }

    public static String getNetWorkType(android.content.Context p3)
    {
        boolean v3_5 = ((android.net.ConnectivityManager) p3.getSystemService("connectivity")).getActiveNetworkInfo();
        if ((v3_5) && (v3_5.isConnected())) {
            boolean v3_1 = v3_5.getTypeName();
            if (!v3_1.equalsIgnoreCase("WIFI")) {
                if (v3_1.equalsIgnoreCase("MOBILE")) {
                    return "MOBILE";
                }
            } else {
                return "WIFI";
            }
        }
        return "";
    }

    public static String getPhoneIp()
    {
        try {
            String v0_0 = java.net.NetworkInterface.getNetworkInterfaces();
        } catch (Exception) {
            return "";
        }
        while (v0_0.hasMoreElements()) {
            java.util.Enumeration v1_3 = ((java.net.NetworkInterface) v0_0.nextElement()).getInetAddresses();
            while (v1_3.hasMoreElements()) {
                java.net.InetAddress v2_2 = ((java.net.InetAddress) v1_3.nextElement());
                if ((!v2_2.isLoopbackAddress()) && ((v2_2 instanceof java.net.Inet4Address))) {
                    return v2_2.getHostAddress().toString();
                }
            }
        }
        return "";
    }

    public static String getProcessName()
    {
        if (android.os.Build$VERSION.SDK_INT < 28) {
            return com.yunke.whats4b.util.PhoneUtil.getProcessNameOld();
        } else {
            return android.app.Application.getProcessName();
        }
    }

    private static String getProcessNameOld()
    {
        String v0 = 0;
        try {
            Class[] v4 = new Class[0];
            String v1_1 = Class.forName("android.app.ActivityThread", 0, android.app.Application.getClassLoader()).getDeclaredMethod("currentProcessName", v4);
            v1_1.setAccessible(1);
            boolean v2_1 = new Object[0];
            String v1_2 = v1_1.invoke(0, v2_1);
        } catch (Throwable) {
            return v0;
        }
        if (!(v1_2 instanceof String)) {
            return v0;
        } else {
            v0 = ((String) v1_2);
            return v0;
        }
    }

    public static long getReceiveTime(android.content.Context p3)
    {
        return p3.getSharedPreferences("receiveTime", 0).getLong("receiveTime", 0);
    }

    public static long getSendTime(android.content.Context p3)
    {
        return p3.getSharedPreferences("sendTime", 0).getLong("sendTime", 0);
    }

    public static String getVersion()
    {
        return android.os.Build$VERSION.RELEASE;
    }

    public static boolean isMobileNO(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            return p1.matches("[1][34578]\\d{9}");
        } else {
            return 0;
        }
    }

    public static boolean isNetworkAvailable(android.content.Context p4)
    {
        int v4_4 = ((android.net.ConnectivityManager) p4.getApplicationContext().getSystemService("connectivity"));
        if (v4_4 != 0) {
            int v4_5 = v4_4.getAllNetworkInfo();
            if ((v4_5 != 0) && (v4_5.length > 0)) {
                int v1_1 = 0;
                while (v1_1 < v4_5.length) {
                    if (v4_5[v1_1].getState() != android.net.NetworkInfo$State.CONNECTED) {
                        v1_1++;
                    } else {
                        return 1;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static void set12HourTime(android.content.Context p2, long p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("pictureHourTime", 0).edit();
        v2_2.putLong("hourTime12", p3);
        v2_2.commit();
        return;
    }

    public static void set24HourTime(android.content.Context p2, long p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("pictureHourTime", 0).edit();
        v2_2.putLong("hourTime24", p3);
        v2_2.commit();
        return;
    }

    public static void set48HourTime(android.content.Context p2, long p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("pictureHourTime", 0).edit();
        v2_2.putLong("hourTime48", p3);
        v2_2.commit();
        return;
    }

    public static void set6HourTime(android.content.Context p2, long p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("pictureHourTime", 0).edit();
        v2_2.putLong("hourTime6", p3);
        v2_2.commit();
        return;
    }

    public static void set72HourTime(android.content.Context p2, long p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("pictureHourTime", 0).edit();
        v2_2.putLong("hourTime72", p3);
        v2_2.commit();
        return;
    }

    public static void setBackUpDataBaseRadomTime(android.content.Context p2, int p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("backUpData", 0).edit();
        v2_2.putInt("backUpRadomTime", p3);
        v2_2.commit();
        return;
    }

    public static void setBackUpSuccessCount(android.content.Context p2, int p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("backUpData", 0).edit();
        v2_2.putInt("backUpSuccessCount", p3);
        v2_2.commit();
        return;
    }

    public static void setBackUpTotalCount(android.content.Context p2, int p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("backUpData", 0).edit();
        v2_2.putInt("backUpTotalCount", p3);
        v2_2.commit();
        return;
    }

    public static void setBeatSendTime(android.content.Context p2, long p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("beatSendTime", 0).edit();
        v2_2.putLong("beatTime", p3);
        v2_2.commit();
        return;
    }

    public static void setFirstNextDayRebootTime(android.content.Context p2, long p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("backUpData", 0).edit();
        v2_2.putLong("firstNextDayRebootTime", p3);
        v2_2.commit();
        return;
    }

    public static void setReceiveTime(android.content.Context p2, long p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("receiveTime", 0).edit();
        v2_2.putLong("receiveTime", p3);
        v2_2.commit();
        return;
    }

    public static void setSendTime(android.content.Context p2, long p3)
    {
        android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("sendTime", 0).edit();
        v2_2.putLong("sendTime", p3);
        v2_2.commit();
        return;
    }

    public String getAppVersionCode()
    {
        try {
            String v0_1 = new StringBuilder().append(this.act.getPackageManager().getPackageInfo(this.act.getPackageName(), 0).versionCode).append("").toString();
        } catch (Exception v1_4) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getAppVersionCode caught > ").append(v1_4.toString()).toString(), v1_4);
        }
        return v0_1;
    }

    public String[] getCpuInfo()
    {
        String[] v2_1 = new String[] {"", ""});
        try {
            java.io.BufferedReader v1_2 = new java.io.BufferedReader(new java.io.FileReader("/proc/cpuinfo"), 8192);
            StringBuilder v3_1 = v1_2.readLine().split("\\s+");
            int v5_0 = 2;
        } catch (java.io.IOException) {
            return v2_1;
        }
        while (v5_0 < v3_1.length) {
            v2_1[0] = new StringBuilder().append(v2_1[0]).append(v3_1[v5_0]).append(" ").toString();
            v5_0++;
        }
        v2_1[1] = new StringBuilder().append(v2_1[1]).append(v1_2.readLine().split("\\s+")[2]).toString();
        v1_2.close();
        return v2_1;
    }

    public String getIMEI()
    {
        String v0_1;
        String v0_0 = this.tm;
        if (v0_0 != null) {
            v0_1 = v0_0.getDeviceId();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public String getIMSI()
    {
        String v0_1;
        String v0_0 = this.tm;
        if (v0_0 != null) {
            v0_1 = v0_0.getSubscriberId();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public String getMacAddress()
    {
        return ((android.net.wifi.WifiManager) this.act.getSystemService("wifi")).getConnectionInfo().getMacAddress();
    }

    public String getMetaData(String p4)
    {
        try {
            String v4_1 = this.act.getPackageManager().getApplicationInfo(this.getPackageName(), 128).metaData.getString(p4);
        } catch (String v4_2) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getMetaData caught > ").append(v4_2.toString()).toString(), v4_2);
            v4_1 = "";
        }
        return v4_1;
    }

    public String getPackageName()
    {
        return this.act.getPackageName();
    }

    public String getPhoneNumber()
    {
        String v0_1;
        String v0_0 = this.tm;
        if (v0_0 != null) {
            v0_1 = v0_0.getLine1Number();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public int getScreenHeight()
    {
        return ((android.app.Activity) this.act).getWindowManager().getDefaultDisplay().getHeight();
    }

    public int getScreenWidth()
    {
        return ((android.app.Activity) this.act).getWindowManager().getDefaultDisplay().getWidth();
    }

    public String getTotalMemory()
    {
        try {
            String v0_4 = new java.io.BufferedReader(new java.io.FileReader("/proc/meminfo"), 8192);
            long v1_2 = ((long) (Integer.valueOf(v0_4.readLine().split("\\s+")[1]).intValue() * 1024));
            v0_4.close();
        } catch (java.io.IOException) {
        }
        return android.text.format.Formatter.formatFileSize(this.act, v1_2);
    }

    public boolean isAirModeOpen()
    {
        int v2 = 0;
        if (android.provider.Settings$System.getInt(this.act.getContentResolver(), "airplane_mode_on", 0) == 1) {
            v2 = 1;
        }
        return v2;
    }
}
