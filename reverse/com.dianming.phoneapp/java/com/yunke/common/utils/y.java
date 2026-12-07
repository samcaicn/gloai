package com.yunke.common.utils;
public class y {
    private static com.yunke.common.utils.y c = None;
    public static final String d = "com.yunke.enterprisep.service";
    public static final String e = "com.yunke.enterprisep";
    public static final String f = "com.yunke.enterprisep.miui";
    public static final String g = "com.yunke.enterprisep.service";
    public static final String h = "com.yunke.enterprisep.companymode";
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    private static final Object[] l;
    private android.telephony.TelephonyManager a;
    private android.content.Context b;

    static y()
    {
        return;
    }

    private y(android.content.Context p2)
    {
        this.a = ((android.telephony.TelephonyManager) p2.getSystemService("phone"));
        this.b = p2;
        return;
    }

    public static String b()
    {
        return android.os.Build.BRAND;
    }

    public static String d(android.content.Context p8)
    {
        boolean v0_1 = com.yunke.util.b.i(p8);
        if (android.text.TextUtils.isEmpty(v0_1)) {
            boolean v0_7 = com.yunke.util.b.e();
            if (android.text.TextUtils.isEmpty(v0_7)) {
                android.database.Cursor v8_1 = p8.getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.deviceInfo/deviceInfo"), 0, 0, 0, 0);
                if ((v8_1 != null) && (v8_1.moveToNext())) {
                    boolean v0_5 = v8_1.getString(v8_1.getColumnIndex("imei1"));
                    boolean v2_3 = v8_1.getString(v8_1.getColumnIndex("imei2"));
                    v8_1.getString(v8_1.getColumnIndex("meid"));
                    if (!v0_5) {
                        if ((!v2_3) || (android.text.TextUtils.isEmpty(v2_3))) {
                            v0_5 = "";
                        } else {
                            v0_5 = v2_3;
                        }
                    } else {
                        if (!v2_3) {
                            if (android.text.TextUtils.isEmpty(v0_5)) {
                            } else {
                            }
                        } else {
                            if ((android.text.TextUtils.isEmpty(v2_3)) && (android.text.TextUtils.isEmpty(v0_5))) {
                            } else {
                                if (v0_5.compareTo(v2_3) >= 0) {
                                } else {
                                }
                            }
                        }
                    }
                    if (!android.text.TextUtils.isEmpty(v0_5)) {
                        v8_1.close();
                        return v0_5;
                    }
                }
                if (v8_1 == null) {
                    return "";
                } else {
                    v8_1.close();
                    return "";
                }
            } else {
                return v0_7;
            }
        } else {
            com.yunke.util.j.c("wxz", "---getWorkImei---");
            return v0_1;
        }
    }

    public static com.yunke.common.utils.y f()
    {
        if (com.yunke.common.utils.y.c == null) {
            com.yunke.common.utils.y.c = new com.yunke.common.utils.y(com.yunke.common.i.c().a());
        }
        return com.yunke.common.utils.y.c;
    }

    public static com.yunke.common.utils.y g(android.content.Context p1)
    {
        if (com.yunke.common.utils.y.c == null) {
            com.yunke.common.utils.y.c = new com.yunke.common.utils.y(com.yunke.common.i.c().a());
        }
        return com.yunke.common.utils.y.c;
    }

    public static String j()
    {
        return android.os.Build.MODEL;
    }

    public static String k(android.content.Context p3)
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

    private String l(int p4)
    {
        try {
            String v4_3 = Class.forName(this.a.getClass().getName()).getMethod("getDeviceId", new Class[] {Integer.TYPE})).invoke(this.a, new Object[] {Integer.valueOf(p4)}));
        } catch (Exception) {
            return "";
        }
        if (v4_3 == null) {
            return "";
        } else {
            return v4_3.toString();
        }
    }

    public static String n()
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

    private String o(int p4)
    {
        if (this.a != null) {
            if (androidx.core.content.ContextCompat.checkSelfPermission(this.b, "android.permission.READ_PHONE_STATE") == 0) {
                return this.a.getImei(p4);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static String q()
    {
        return android.os.Build$VERSION.RELEASE;
    }

    public static boolean u(android.content.Context p5)
    {
        try {
            android.content.pm.PackageManager vtmp2 = p5.getPackageManager();
            int v2_0 = 0;
        } catch (Exception) {
            return 0;
        }
        while (v2_0 < 5) {
            try {
                if (vtmp2.getPackageInfo(new String[] {"com.yunke.enterprisep", "com.yunke.enterprisep.miui", "com.yunke.enterprisep.service", "com.yunke.enterprisep.service", "com.yunke.enterprisep.companymode"})[v2_0], 0) == null) {
                    v2_0++;
                } else {
                    return 1;
                }
            } catch (android.content.pm.PackageManager$NameNotFoundException) {
            }
        }
        return 0;
    }

    public static boolean v(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            return p1.matches("[1][34578]\\d{9}");
        } else {
            return 0;
        }
    }

    public static boolean w(android.content.Context p4)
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

    public String a()
    {
        try {
            String v1_3 = this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 0);
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v1_3.versionName);
            v2_1.append("");
        } catch (Exception) {
        }
        return v2_1.toString();
    }

    public String[] c()
    {
        String[] v3 = new String[2];
        v3[0] = "";
        v3[1] = "";
        try {
            java.io.BufferedReader v1_2 = new java.io.BufferedReader(new java.io.FileReader("/proc/cpuinfo"), 8192);
            String v5_2 = v1_2.readLine().split("\\s+");
            int v7_1 = 2;
        } catch (java.io.IOException) {
            return v3;
        }
        while (v7_1 < v5_2.length) {
            String v8_2 = new StringBuilder();
            v8_2.append(v3[0]);
            v8_2.append(v5_2[v7_1]);
            v8_2.append(" ");
            v3[0] = v8_2.toString();
            v7_1++;
        }
        String v0_1 = v1_2.readLine().split("\\s+");
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append(v3[1]);
        v4_2.append(v0_1[2]);
        v3[1] = v4_2.toString();
        v1_2.close();
        return v3;
    }

    public String e()
    {
        String v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("getIMEI---getIMEI----getIMEI");
        com.yunke.util.j.d("getIMEI---getIMEI----getIMEI");
        if ((android.os.Build$VERSION.SDK_INT < 29) || (!com.yunke.common.utils.y.u(com.yunke.common.i.c().a()))) {
            String v1_3 = com.yunke.util.b.e();
            if (android.text.TextUtils.isEmpty(v1_3)) {
                v0_0.c("getIMEI---当前非工作手机，正常获取");
                com.yunke.util.j.d("getIMEI---当前非工作手机，正常获取");
                String v3_0 = com.yunke.common.utils.b0.h("key_miui_imei", "");
                if (android.text.TextUtils.isEmpty(v3_0)) {
                    String v0_1 = this.a;
                    if (v0_1 != null) {
                        try {
                            String v0_2 = v0_1.getImei(0);
                            String v3_3 = this.a.getImei(1);
                        } catch (Exception) {
                            return "";
                        }
                        if ((android.text.TextUtils.isEmpty(v3_3)) || (android.text.TextUtils.isEmpty(v0_2))) {
                            String v3_5;
                            if (!android.text.TextUtils.isEmpty(v0_2)) {
                                v3_5 = v0_2;
                            } else {
                                v3_5 = "";
                            }
                            com.yunke.common.utils.b0.s("key_miui_imei", v3_5);
                            return v0_2;
                        } else {
                            if (v0_2.compareTo(v3_3) >= 0) {
                                v0_2 = v3_3;
                            } else {
                            }
                            com.yunke.common.utils.b0.s("key_miui_imei", v0_2);
                            return v0_2;
                        }
                    } else {
                        return "";
                    }
                } else {
                    String v1_8 = new StringBuilder();
                    v1_8.append("---sp中获取--");
                    v1_8.append(v3_0);
                    v0_0.c(v1_8.toString());
                    return v3_0;
                }
            } else {
                return v1_3;
            }
        } else {
            v0_0.c("getIMEI---当前工作手机，获取老板IMEI");
            com.yunke.util.j.d("getIMEI---当前工作手机，获取老板IMEI");
            return this.r(com.yunke.common.i.c().a());
        }
    }

    public String h()
    {
        return ((android.net.wifi.WifiManager) this.b.getSystemService("wifi")).getConnectionInfo().getMacAddress();
    }

    public String i(String p4)
    {
        try {
            return this.b.getPackageManager().getApplicationInfo(this.m(), 128).metaData.getString(p4);
        } catch (Exception) {
            return "";
        }
    }

    public String m()
    {
        return this.b.getPackageName();
    }

    public String p()
    {
        try {
            String v0_4 = new java.io.BufferedReader(new java.io.FileReader("/proc/meminfo"), 8192);
            long v1_2 = ((long) (Integer.valueOf(v0_4.readLine().split("\\s+")[1]).intValue() * 1024));
            v0_4.close();
        } catch (java.io.IOException) {
        }
        return android.text.format.Formatter.formatFileSize(this.b, v1_2);
    }

    public String r(android.content.Context p4)
    {
        String v0_1 = com.yunke.common.utils.b0.h("key_miui_imei", "");
        if (android.text.TextUtils.isEmpty(v0_1)) {
            v0_1 = com.yunke.common.utils.y.d(p4);
        }
        String v1_2 = new StringBuilder();
        v1_2.append("getWorkPhoneImei---");
        v1_2.append(v0_1);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        return v0_1;
    }

    public boolean s()
    {
        if (android.provider.Settings$System.getInt(this.b.getContentResolver(), "airplane_mode_on", 0) != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean t()
    {
        try {
            int v0_2 = this.a.getCallState();
        } catch (Exception) {
            com.yunke.util.j.a("权限", "电话没有权限");
            return 0;
        }
        if ((v0_2 != 2) && (v0_2 != 1)) {
            return 0;
        } else {
            return 1;
        }
    }
}
