package com.yunke.shenlanvoice.http;
public class PhoneUtil {
    private static String fileAuthCodeDir;
    private static com.yunke.shenlanvoice.http.PhoneUtil instance;
    public static String sdPath;
    private final String DEVICE_INFO_URI;
    private final String ENTERPRISEPROVIDER_URI;
    private String[] units;

    static PhoneUtil()
    {
        com.yunke.shenlanvoice.http.PhoneUtil.sdPath = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        com.yunke.shenlanvoice.http.PhoneUtil.fileAuthCodeDir = new StringBuilder().append(com.yunke.shenlanvoice.http.PhoneUtil.sdPath).append("/.yunke/shenlan").toString();
        return;
    }

    public PhoneUtil()
    {
        this.DEVICE_INFO_URI = "content://com.android.dialer.deviceInfo/deviceInfo";
        this.ENTERPRISEPROVIDER_URI = "content://com.yunke.enterprisep.service.provider.EnterpriseProvider";
        this.units = new String[] {"B", "KB", "MB", "GB", "TB"});
        return;
    }

    private int getAppEntService()
    {
        return this.getAppVersionCode("com.yunke.enterprisep.service");
    }

    public static String getAuthCode()
    {
        String v0_5 = new java.io.File(com.yunke.shenlanvoice.http.PhoneUtil.fileAuthCodeDir);
        String v2 = "";
        if (v0_5.exists()) {
            try {
                String v1_2 = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(v0_5)));
                String v0_3 = new StringBuilder();
            } catch (Exception) {
                android.util.Log.e("ddddd", new StringBuilder().append("---- ").append(v2).toString());
            }
            while(true) {
                String v3 = v1_2.readLine();
                if (v3 == null) {
                    break;
                }
                v0_3.append(v3);
            }
            v2 = v0_3.toString();
        }
        return v2;
    }

    public static int getDuration(String p4)
    {
        long v0_1 = new android.media.MediaPlayer();
        try {
            v0_1.setDataSource(p4);
            v0_1.prepare();
            return ((int) (((long) v0_1.getDuration()) / 1000));
        } catch (Exception) {
            return 0;
        } catch (Throwable v4_1) {
            throw v4_1;
        }
    }

    public static String getImei()
    {
        String v0 = "";
        try {
            String v1_1 = new java.io.File(new StringBuilder().append(com.yunke.shenlanvoice.http.PhoneUtil.sdPath).append("/.yunke_log/imei.json").toString());
        } catch (Exception) {
            return v0;
        }
        if (!v1_1.exists()) {
            return v0;
        } else {
            String v2_6 = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(v1_1)));
            String v1_5 = new StringBuilder();
            while(true) {
                String v3_0 = v2_6.readLine();
                if (v3_0 == null) {
                    break;
                }
                v1_5.append(v3_0);
            }
            v0 = new org.json.JSONObject(v1_5.toString()).optString("imei");
            android.util.Log.e("ddddd", new StringBuilder().append("---- ").append(v1_5.toString()).append(" -deviceimei- ").append(v0).toString());
            return v0;
        }
    }

    private String getImeiFromContentProvider()
    {
        String v3 = "";
        try {
            String v2_4;
            android.content.ContentResolver v4_3 = new android.os.Bundle();
            v4_3.putInt("slot_id", 0);
            android.os.Bundle v5_2 = new android.os.Bundle();
            v5_2.putInt("slot_id", 1);
            String v2_2 = com.yunke.shenlanvoice.VoiceApp.mContext.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "getIMEI", 0, v4_3);
            String v0_1 = com.yunke.shenlanvoice.VoiceApp.mContext.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "getIMEI", 0, v5_2);
        } catch (Exception) {
            return v3;
        }
        if (v2_2 == null) {
            v2_4 = "";
        } else {
            v2_4 = v2_2.getString("imei", "");
        }
        String v0_2;
        if (v0_1 == null) {
            v0_2 = "";
        } else {
            v0_2 = v0_1.getString("imei", "");
        }
        v3 = this.selectImei(v2_4, v0_2);
        return v3;
    }

    private String getImeiFromDatabase()
    {
        String v0_0 = 0;
        try {
            int v1_1 = com.yunke.shenlanvoice.VoiceApp.mContext.getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.deviceInfo/deviceInfo"), 0, 0, 0, 0);
            try {
                if ((v1_1 != 0) && (v1_1.moveToFirst())) {
                    String v2_2 = v1_1.getColumnIndex("imei1");
                    String v3_1 = v1_1.getColumnIndex("imei2");
                    if ((v2_2 >= null) || (v3_1 >= null)) {
                        String v2_4 = v1_1.getString(v2_2);
                        String v3_2 = v1_1.getString(v3_1);
                        android.util.Log.e("d", new StringBuilder().append("IMEI号码   IMEI号码2-- ").append(v2_4).append(" --- ").append(v3_2).toString());
                        v0_0 = this.selectImei(v2_4, v3_2);
                    }
                }
            } catch (String v0_1) {
                if (v1_1 != 0) {
                    v1_1.close();
                }
                throw v0_1;
            }
            if (v1_1 == 0) {
                return v0_0;
            } else {
                v1_1.close();
                return v0_0;
            }
        } catch (Exception) {
            v1_1 = 0;
            if (v1_1 == 0) {
                return v0_0;
            }
        } catch (int v1_2) {
            v1_1 = 0;
            v0_1 = v1_2;
        } catch (Exception) {
        }
    }

    public static com.yunke.shenlanvoice.http.PhoneUtil getInstance()
    {
        if (com.yunke.shenlanvoice.http.PhoneUtil.instance == null) {
            try {
                if (com.yunke.shenlanvoice.http.PhoneUtil.instance == null) {
                    com.yunke.shenlanvoice.http.PhoneUtil.instance = new com.yunke.shenlanvoice.http.PhoneUtil();
                }
            } catch (com.yunke.shenlanvoice.http.PhoneUtil v1_3) {
                throw v1_3;
            }
        }
        return com.yunke.shenlanvoice.http.PhoneUtil.instance;
    }

    private String getPhoneImei()
    {
        try {
            String v1 = com.yunke.shenlanvoice.http.SPUtils.getPhoneIMEI(com.yunke.shenlanvoice.VoiceApp.mContext, "IMEI", "");
            android.util.Log.d("dd", new StringBuilder().append("最终的 IMEI  ==== ").append(v1).toString());
        } catch (Exception) {
            return v1;
        }
        if ((android.text.TextUtils.isEmpty(v1)) || (v1.length() < 15)) {
            v1 = com.yunke.shenlanvoice.http.PhoneUtil.getImei();
            if (android.text.TextUtils.isEmpty(v1)) {
                v1 = this.getImeiFromDatabase();
            }
            if (android.text.TextUtils.isEmpty(v1)) {
                v1 = this.getImeiFromContentProvider();
            }
            if ((android.text.TextUtils.isEmpty(v1)) || (v1.length() < 15)) {
                return v1;
            } else {
                com.yunke.shenlanvoice.http.SPUtils.putPhoneIMEI(com.yunke.shenlanvoice.VoiceApp.mContext, "IMEI", v1);
                return v1;
            }
        } else {
            return v1;
        }
    }

    public static String getTopActivity(android.content.Context p4)
    {
        String v4_14 = ((android.app.ActivityManager) p4.getSystemService("activity"));
        android.content.ComponentName v2 = 0;
        try {
            if (v4_14.getRunningTasks(1).size() > 0) {
                v2 = ((android.app.ActivityManager$RunningTaskInfo) v4_14.getRunningTasks(1).get(0)).topActivity;
                android.util.Log.d("测试", new StringBuilder().append("pkg:").append(v2.getPackageName()).toString());
                android.util.Log.d("测试", new StringBuilder().append("cls:").append(v2.getClassName()).toString());
            }
        } catch (String v4_1) {
            v4_1.printStackTrace();
        }
        String v4_17;
        if (v2 == null) {
            v4_17 = "";
        } else {
            v4_17 = v2.getClassName();
        }
        return v4_17;
    }

    private String getUnit(float p5)
    {
        int v1 = 0;
        while ((p5 > 1149239296) && (v1 < 4)) {
            p5 /= 1149239296;
            v1++;
        }
        java.util.Locale v2_1 = java.util.Locale.getDefault();
        Object[] v3_0 = new Object[2];
        v3_0[0] = Float.valueOf(p5);
        v3_0[1] = this.units[v1];
        return String.format(v2_1, "%.2f%s", v3_0);
    }

    public static boolean isTelephonyCalling()
    {
        int v0_3 = ((android.telephony.TelephonyManager) com.yunke.shenlanvoice.VoiceApp.mContext.getSystemService("phone"));
        int v2 = 1;
        if ((2 != v0_3.getCallState()) && (1 != v0_3.getCallState())) {
            v2 = 0;
        }
        return v2;
    }

    static synthetic void lambda$vibrator$0(android.os.Vibrator p2, long p3)
    {
        if (p2 != null) {
            if (android.os.Build$VERSION.SDK_INT < 26) {
                p2.vibrate(p3);
            } else {
                p2.vibrate(android.os.VibrationEffect.createOneShot(p3, -1));
            }
        }
        return;
    }

    private String selectImei(String p5, String p6)
    {
        if ((android.text.TextUtils.isEmpty(p5)) || (android.text.TextUtils.isEmpty(p6))) {
            if (android.text.TextUtils.isEmpty(p5)) {
                if (android.text.TextUtils.isEmpty(p6)) {
                    return 0;
                } else {
                    return p6;
                }
            } else {
                return p5;
            }
        } else {
            if (Long.parseLong(p5) >= Long.parseLong(p6)) {
                p5 = p6;
            }
            return p5;
        }
    }

    public String checkMIUI()
    {
        String v0_0 = "";
        StringBuilder v1_0 = android.os.Build.MANUFACTURER;
        try {
            if (!android.text.TextUtils.isEmpty(v1_0)) {
                v0_0 = this.getSystemProInfo("ro.build.version.incremental");
            }
        } catch (Exception) {
        }
        return new StringBuilder().append(v1_0).append(android.os.Build.MODEL).append(" ").append(v0_0).toString();
    }

    public int getAppVersionCode(String p3)
    {
        int v0 = 0;
        try {
            int v3_1 = com.yunke.shenlanvoice.VoiceApp.mContext.getPackageManager().getPackageInfo(p3, 0);
        } catch (Exception) {
            return v0;
        }
        if (v3_1 == 0) {
            return v0;
        } else {
            v0 = v3_1.versionCode;
            return v0;
        }
    }

    public String getAppVersionName(String p4)
    {
        String v1 = "";
        if (!android.text.TextUtils.isEmpty(p4)) {
            try {
                String v4_5 = com.yunke.shenlanvoice.VoiceApp.mContext.getPackageManager().getPackageInfo(p4, 0);
            } catch (Exception) {
                return v1;
            }
            if (v4_5 == null) {
                return v1;
            } else {
                v1 = new StringBuilder().append(v4_5.versionName).append("").toString();
                return v1;
            }
        } else {
            return "";
        }
    }

    public String getAvailableSpace()
    {
        String v0_7 = new android.os.StatFs(android.os.Environment.getDataDirectory().getPath());
        String v1_5 = v0_7.getBlockCountLong();
        long v3 = v0_7.getBlockSizeLong();
        return new StringBuilder().append(this.getUnit(((float) (v0_7.getAvailableBlocksLong() * v3)))).append("/").append(this.getUnit(((float) (v1_5 * v3)))).toString();
    }

    public String getDeviceName()
    {
        return android.os.Build.MANUFACTURER;
    }

    public String getIMEI()
    {
        return this.getPhoneImei();
    }

    public String getModel()
    {
        return android.os.Build.MODEL;
    }

    public String getPackageName()
    {
        return com.yunke.shenlanvoice.VoiceApp.mContext.getPackageName();
    }

    public String getRunningTime()
    {
        String v0_0 = android.os.SystemClock.elapsedRealtime();
        String v0_5 = ((v0_0 / 60000) % 60);
        Object[] v4_1 = new Object[2];
        v4_1[0] = Long.valueOf(((v0_0 / 3600000) % 24));
        v4_1[1] = Long.valueOf(v0_5);
        return String.format("%dh%dm", v4_1);
    }

    public String getSysTemDevice()
    {
        return this.getSystemProInfo("ro.product.marketname");
    }

    public String getSystemProInfo(String p7)
    {
        try {
            Class v0_1 = Class.forName("android.os.SystemProperties");
            Class[] v3 = new Class[1];
            v3[0] = String;
            reflect.Method v1_0 = v0_1.getMethod("get", v3);
            Object[] v2_0 = new Object[1];
            v2_0[0] = p7;
            String v7_2 = ((String) v1_0.invoke(v0_1, v2_0));
        } catch (Exception) {
            v7_2 = "";
        }
        return v7_2;
    }

    public String getYunkeAppVersionName()
    {
        return this.getAppVersionName(this.getPackageName());
    }

    public void grantRuntimePermission(String p8)
    {
        try {
            StringBuilder v2_5 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
            String v3_5 = new android.os.Bundle();
            v3_5.putString("packageName", p8);
            com.yunke.shenlanvoice.VoiceApp.mContext.getContentResolver().call(v2_5, "grantRuntimePermission", 0, v3_5);
            StringBuilder v2_0 = new String[1];
            v2_0[0] = new StringBuilder().append("grantRuntimePermission > ").append(p8).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v2_0);
        } catch (String v8_3) {
            String[] v1_1 = new String[1];
            v1_1[0] = new StringBuilder().append("isCompanyMode caught > ").append(v8_3.toString()).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v1_1);
        }
        return;
    }

    public void grantRuntimePermissionKeepAlive(String p8)
    {
        try {
            StringBuilder v2_5 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
            String v3_5 = new android.os.Bundle();
            v3_5.putString("packageName", p8);
            com.yunke.shenlanvoice.VoiceApp.mContext.getContentResolver().call(v2_5, "grantRuntimePermissionKeepAlive", 0, v3_5);
            StringBuilder v2_0 = new String[1];
            v2_0[0] = new StringBuilder().append("grantRuntimePermissionKeepAlive > ").append(p8).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v2_0);
        } catch (String v8_3) {
            String[] v1_1 = new String[1];
            v1_1[0] = new StringBuilder().append("isCompanyMode caught > ").append(v8_3.toString()).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v1_1);
        }
        return;
    }

    public boolean isEnterPrisePhone()
    {
        int v0_1;
        if (this.getAppEntService() <= 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    public boolean isShenLan()
    {
        return android.text.TextUtils.equals(com.yunke.shenlanvoice.http.GreenDaoUtils.getHttpCode(), "shenlan");
    }

    public boolean live_recording_del()
    {
        int v0_0 = com.yunke.shenlanvoice.http.GreenDaoUtils.queryJsonFromUri();
        int v2 = 0;
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            try {
                int v0_1 = new org.json.JSONObject(v0_0).getJSONObject("data");
            } catch (org.json.JSONException) {
                return v2;
            }
            if (v0_1 == 0) {
                return v2;
            } else {
                int v0_2 = v0_1.optInt("live_recording_del", 0);
                String[] v3 = new String[1];
                v3[0] = new StringBuilder().append(" live_recording_del == ").append(v0_2).toString();
                com.yunke.shenlanvoice.http.YunKeLog.e(v3);
                if (v0_2 != 1) {
                    return v2;
                } else {
                    v2 = 1;
                    return v2;
                }
            }
        } else {
            return 0;
        }
    }

    public void vibrator(android.content.Context p5, long p6, long p8)
    {
        android.os.Vibrator v5_2 = ((android.os.Vibrator) p5.getSystemService("vibrator"));
        if (v5_2.hasVibrator()) {
            android.os.Handler v0_5 = new String[1];
            v0_5[0] = new StringBuilder().append("Volume Up Double Click Detected").append(v5_2).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v0_5);
            new android.os.Handler().postDelayed(new com.yunke.shenlanvoice.http.PhoneUtil$$ExternalSyntheticLambda0(v5_2, p6), p8);
        }
        return;
    }
}
