package com.yunke.whats4b.util;
public class YunkeUtil {
    private static final android.net.Uri COMPANY_MODEL = None;
    private static final android.net.Uri PHONE_MODEL = None;
    private static final String TAG = "YunkeUtil";
    private static com.yunke.whats4b.database.DBManager mDBManager;

    static YunkeUtil()
    {
        com.yunke.whats4b.util.YunkeUtil.PHONE_MODEL = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/phone/config");
        com.yunke.whats4b.util.YunkeUtil.COMPANY_MODEL = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/company/setting");
        com.yunke.whats4b.util.YunkeUtil.mDBManager = 0;
        return;
    }

    public YunkeUtil()
    {
        return;
    }

    public static void closeCursor(android.database.Cursor p2)
    {
        if (p2 != null) {
            try {
                p2.close();
            } catch (Exception v2_1) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("closeCursor caught > ").append(v2_1.toString()).toString(), v2_1);
            }
        }
        return;
    }

    public static void closeCursor(android.database.Cursor p1, String p2)
    {
        if (p1 != null) {
            try {
                p1.close();
            } catch (Exception v1_1) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append(p2).append(" close cursor caught > ").append(v1_1.toString()).toString(), v1_1);
            }
        }
        return;
    }

    public static void closeDb(android.database.sqlite.SQLiteDatabase p2)
    {
        try {
            if ((p2 != null) && (p2.isOpen())) {
                p2.close();
            }
        } catch (Exception v2_1) {
            com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("closeDb caught > ").append(v2_1.toString()).toString(), v2_1);
        }
        return;
    }

    public static void detectUploadDir()
    {
        java.io.File v0_1 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.DOU_YIN_FILE_PATH);
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return;
    }

    public static String[] getAccountAttr(android.content.Context p4)
    {
        String[] v0 = com.yunke.whats4b.util.YunkeUtil.getAccountAttrByGZT(p4);
        if ((v0 == null) || ((v0.length < 3) || ((android.text.TextUtils.isEmpty(v0[0])) || (android.text.TextUtils.isEmpty(v0[1]))))) {
            return com.yunke.whats4b.util.YunkeUtil.getAccountAttrByQYFW(p4);
        } else {
            return v0;
        }
    }

    public static String[] getAccountAttrByGZT(android.content.Context p12)
    {
        int v5 = 0;
        try {
            Exception v12_2 = p12.getContentResolver().query(com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN"}), 0, 0, 0);
            try {
                if ((v12_2 != null) && (v12_2.moveToNext())) {
                    String v0_9 = v12_2.getString(v12_2.getColumnIndex("TOKEN"));
                    String v1_3 = v12_2.getString(v12_2.getColumnIndex("COMPANY"));
                    int v2_2 = v12_2.getString(v12_2.getColumnIndex("ID"));
                    if ((!android.text.TextUtils.isEmpty(v2_2)) && (!android.text.TextUtils.isEmpty(v0_9))) {
                        String[] v6_5 = new String[3];
                        v6_5[0] = v2_2;
                        v6_5[1] = v0_9;
                        v6_5[2] = v1_3;
                        if (v12_2 != null) {
                            try {
                                v12_2.close();
                            } catch (Exception v12_1) {
                                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getAccountAttrByGZT caught > ").append(v12_1.toString()).toString(), v12_1);
                            }
                        }
                        return v6_5;
                    }
                }
            } catch (String v0_7) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getAccountAttrByGZT caught > ").append(v0_7.toString()).toString(), v0_7);
                if (v12_2 == null) {
                    return 0;
                } else {
                    try {
                        v12_2.close();
                    } catch (Exception v12_4) {
                        String v0_11 = new StringBuilder();
                        com.yunke.util.YunkeLog.e("YunkeUtil", v0_11.append("getAccountAttrByGZT caught > ").append(v12_4.toString()).toString(), v12_4);
                    }
                    return 0;
                }
            }
            if (v12_2 == null) {
                return 0;
            } else {
                try {
                    v12_2.close();
                } catch (Exception v12_4) {
                    v0_11 = new StringBuilder();
                }
                return 0;
            }
        } catch (String v0_7) {
            v12_2 = 0;
        } catch (String v0_6) {
            if (v5 != 0) {
                try {
                    v5.close();
                } catch (Exception v12_3) {
                    com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getAccountAttrByGZT caught > ").append(v12_3.toString()).toString(), v12_3);
                }
            }
            throw v0_6;
        } catch (String v0_6) {
            v5 = v12_2;
        }
    }

    public static String[] getAccountAttrByQYFW(android.content.Context p6)
    {
        try {
            int v6_8 = p6.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "getLoginInfo", 0, 0);
        } catch (int v6_6) {
            com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getAccountAttrByQYFW caught > ").append(v6_6.toString()).toString(), v6_6);
            return 0;
        }
        if (v6_8 == 0) {
            return 0;
        } else {
            int v6_1 = v6_8.getString("loginInfo", "");
            if (!android.text.TextUtils.isEmpty(v6_1)) {
                String v1_4 = new org.json.JSONObject(v6_1);
                int v6_3 = v1_4.optString("token");
                int v2_2 = v1_4.optString("userId");
                String v3_1 = v1_4.optString("userCompanyId");
                String v1_6 = v1_4.optString("phone");
                if ((android.text.TextUtils.isEmpty(v2_2)) || (android.text.TextUtils.isEmpty(v6_3))) {
                    return 0;
                } else {
                    String[] v4_4 = new String[4];
                    v4_4[0] = v2_2;
                    v4_4[1] = v6_3;
                    v4_4[2] = v3_1;
                    v4_4[3] = v1_6;
                    return v4_4;
                }
            } else {
                return 0;
            }
        }
    }

    public static String getAndroidDataVoice(java.util.List p4, java.util.Map p5)
    {
        if (p4 != null) {
            try {
                if (p4.size() > 0) {
                    String v4_3 = p4.iterator();
                    while (v4_3.hasNext()) {
                        com.yunke.whats4b.bean.Voice_V1 v1_1 = ((com.yunke.whats4b.bean.Voice_V1) v4_3.next());
                        if ((!android.text.TextUtils.isEmpty(v1_1.getUrl())) && (v1_1.getUrl().contains("Android/data/com.tencent.mm/MicroMsg"))) {
                            if ((p5 == null) || (p5.get(v1_1.getUrl()) == null)) {
                                return v1_1.getUrl();
                            } else {
                            }
                        }
                    }
                } else {
                }
            } catch (String v4_2) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("isContainsAndroidDataVoice caught > ").append(v4_2.toString()).toString(), v4_2);
            }
        }
        return "";
    }

    public static String getBucketName(android.content.Context p13, String p14, String p15)
    {
        if (!android.text.TextUtils.isEmpty(p14)) {
            p14.hashCode();
            String v0_3 = -1;
            int v3_5 = 1;
            switch (p14.hashCode()) {
                case -577741570:
                    if (p14.equals("picture")) {
                        v0_3 = 0;
                    } else {
                    }
                    break;
                case 3143036:
                    if (p14.equals("file")) {
                        v0_3 = 1;
                    } else {
                    }
                    break;
                case 112202875:
                    if (p14.equals("video")) {
                        v0_3 = 2;
                    } else {
                    }
                    break;
                case 112386354:
                    if (p14.equals("voice")) {
                        v0_3 = 3;
                    } else {
                    }
                    break;
                case 1721948868:
                    if (p14.equals("weChatCall")) {
                        v0_3 = 4;
                    } else {
                    }
                    break;
                default:
            }
            String v2_10 = "sp_oss_bucket_weChatPic";
            switch (v0_3) {
                case 0:
                case 2:
                    break;
                case 1:
                    v2_10 = "sp_oss_bucket_weChatFile";
                case 0:
                case 2:
                    break;
                case 3:
                    v2_10 = "sp_oss_bucket_weChatVoice";
                    break;
                case 4:
                    v2_10 = "sp_oss_bucket_weChatCall";
                    break;
                default:
                    com.yunke.util.YunkeLog.e(p15, new StringBuilder().append("getBucketName：invalid type=").append(p14).toString());
                    return 0;
            }
            String v1_1 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p13, 0, "sp_oss_bucket_name", v2_10);
            com.yunke.util.YunkeLog.v(p15, new StringBuilder().append("getBucketName：bucketName=").append(v1_1).append(" type=").append(p14).toString());
            String v5_9 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p13, 0, "sp_oss_bucket_name", "sp_oss_bucket_name_change_time");
            if ((!android.text.TextUtils.isEmpty(v1_1)) && (!android.text.TextUtils.isEmpty(v5_9))) {
                long v7_3 = System.currentTimeMillis();
                long v9_1 = com.yunke.whats4b.util.OtherUtils.getLongFromString(v5_9, -1);
                if ((v9_1 >= 0) && ((v7_3 - v9_1) <= 86400000)) {
                    v3_5 = 0;
                }
            }
            com.yunke.util.YunkeLog.v(p15, new StringBuilder().append("getBucketName： spChangedTime=").append(v5_9).append(" needRequest=").append(v3_5).toString());
            if (v3_5 != 0) {
                com.yunke.whats4b.util.SharedPreferenceUtil.saveBucketMap(p13, com.yunke.whats4b.NetRequest.getNetRequest().requestOSSBucketMap(p13, p15), new StringBuilder().append("").append(System.currentTimeMillis()).toString());
                v1_1 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p13, 0, "sp_oss_bucket_name", v2_10);
            }
            com.yunke.util.YunkeLog.v(p15, new StringBuilder().append("getBucketName：").append(v1_1).append(" type=").append(p14).toString());
            return v1_1;
        } else {
            return 0;
        }
    }

    public static final String[] getCompanyCodeAndIdno(android.content.Context p9)
    {
        int v0_0 = p9.getContentResolver();
        int v8 = 0;
        if (com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL != null) {
            try {
                int v0_1 = v0_0.query(com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN"}), 0, 0, 0);
                try {
                    if ((v0_1 == 0) || (!v0_1.moveToNext())) {
                        if (v0_1 == 0) {
                            return 0;
                        } else {
                            v0_1.close();
                            return 0;
                        }
                    } else {
                        int v9_5 = v0_1.getString(v0_1.getColumnIndex("ID"));
                        String v1_5 = v0_1.getString(v0_1.getColumnIndex("COMPANY"));
                        String[] v2_1 = new String[2];
                        v2_1[0] = v9_5;
                        v2_1[1] = v1_5;
                        if (v0_1 != 0) {
                            v0_1.close();
                        }
                        return v2_1;
                    }
                } catch (int v9_2) {
                    com.yunke.util.YunkeLog.e("YunkeUtil", "getCompanyCode：getidno caught >", v9_2);
                    if (v0_1 == 0) {
                        return 0;
                    } else {
                    }
                }
            } catch (int v9_2) {
                v0_1 = 0;
            } catch (int v9_1) {
                if (v8 != 0) {
                    v8.close();
                }
                throw v9_1;
            } catch (int v9_1) {
                v8 = v0_1;
            }
        } else {
            com.yunke.util.YunkeLog.e("YunkeUtil", "getCompanyCode: getidno LOGIN_MODEL is null");
            return 0;
        }
    }

    public static String getConfigStringValue(String p3, android.content.Context p4, String p5)
    {
        String v4_1 = com.yunke.whats4b.util.YunkeUtil.getPhoneConfigInfo(p4);
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            try {
                String v0_9 = new org.json.JSONObject(v4_1);
            } catch (Exception v3_1) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("YunkeUtil.getConfigStringValue caught > ").append(v3_1.toString()).toString(), v3_1);
                return p5;
            }
            if (!v0_9.optString("code").equals("10000")) {
                return p5;
            } else {
                String v4_6 = new org.json.JSONObject(v0_9.optString("data")).optString(p3);
                try {
                    com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("YunkeUtil.getConfigStringValue: switchName=").append(p3).append(" value=").append(v4_6).toString());
                } catch (Exception v3_1) {
                    p5 = v4_6;
                }
                if (!android.text.TextUtils.isEmpty(v4_6)) {
                    p5 = v4_6;
                    return p5;
                } else {
                    return p5;
                }
            }
        } else {
            com.yunke.util.YunkeLog.e("YunkeUtil", "YunkeUtil.getConfigStringValue invalid phone config.");
            return p5;
        }
    }

    public static float getConfigStringValueFloat(String p3, android.content.Context p4, float p5)
    {
        String v0_1 = new Object[1];
        v0_1[0] = Float.valueOf(p5);
        float v3_1 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue(p3, p4, String.format("%f", v0_1));
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            return com.yunke.whats4b.util.OtherUtils.getFloatFromString(v3_1, p5);
        } else {
            com.yunke.util.YunkeLog.e("YunkeUtil", "YunkeUtil.getConfigStringValueFloat invalid phone config.");
            return p5;
        }
    }

    public static int getConfigStringValueInt(String p3, android.content.Context p4, int p5)
    {
        String v0_1 = new Object[1];
        v0_1[0] = Integer.valueOf(p5);
        int v3_1 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue(p3, p4, String.format("%d", v0_1));
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            return com.yunke.whats4b.util.OtherUtils.getIntFromString(v3_1, p5);
        } else {
            com.yunke.util.YunkeLog.e("YunkeUtil", "YunkeUtil.getConfigStringValueInt invalid phone config.");
            return p5;
        }
    }

    public static long getConfigStringValueLong(String p2, android.content.Context p3, long p4)
    {
        long v2_1 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue(p2, p3, new StringBuilder().append("").append(p4).toString());
        if (!android.text.TextUtils.isEmpty(v2_1)) {
            return com.yunke.whats4b.util.OtherUtils.getLongFromString(v2_1, p4);
        } else {
            com.yunke.util.YunkeLog.e("YunkeUtil", "YunkeUtil.getConfigStringValueLong invalid phone config.");
            return p4;
        }
    }

    public static java.util.ArrayList getDir32Android11(android.content.Context p16)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1_0 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").toString());
        String v2_4 = v1_0.listFiles();
        if ((v1_0.exists()) && ((v2_4 != null) && ((v2_4.length > 0) && ((v2_4 != null) && (v2_4.length > 0))))) {
            int v1_5 = v2_4.length;
            String v11_1 = 0;
            while (v11_1 < v1_5) {
                boolean v12_14 = v2_4[v11_1];
                if ((v12_14.isDirectory()) && ((!android.text.TextUtils.isEmpty(v12_14.getName())) && (v12_14.getName().length() >= 32))) {
                    java.io.File v13_25 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").append(v12_14.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v13_25).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v13_25).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v13_25).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v13_25).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v12_14.getName()))) {
                        v0_1.add(v12_14.getName());
                    }
                }
                v11_1++;
            }
        }
        int v1_7 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").toString());
        String v2_12 = v1_7.listFiles();
        if ((v1_7.exists()) && ((v2_12 != null) && ((v2_12.length > 0) && ((v2_12 != null) && (v2_12.length > 0))))) {
            int v1_11 = v2_12.length;
            int v4_1 = 0;
            while (v4_1 < v1_11) {
                String v11_2 = v2_12[v4_1];
                if ((v11_2.isDirectory()) && ((!android.text.TextUtils.isEmpty(v11_2.getName())) && (v11_2.getName().length() >= 32))) {
                    boolean v12_7 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").append(v11_2.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v12_7).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_7).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_7).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v12_7).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v11_2.getName()))) {
                        v0_1.add(v11_2.getName());
                    }
                }
                v4_1++;
            }
        }
        int v1_13 = com.yunke.whats4b.util.YunkeUtil.getmDBManager(p16).getDir32List(0);
        if ((v1_13 != 0) && (v1_13.size() > 0)) {
            int v1_14 = v1_13.iterator();
            while (v1_14.hasNext()) {
                String v2_16 = ((String) v1_14.next());
                if (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v2_16)) {
                    v0_1.add(v2_16);
                }
            }
        }
        return v0_1;
    }

    public static String getDir32ByDBPath(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            if (p6.contains("/")) {
                String[] v6_1 = p6.split("/");
                if ((v6_1 != null) && (v6_1.length != 0)) {
                    int v2_0 = 0;
                    while (v2_0 < v6_1.length) {
                        String v3 = v6_1[v2_0];
                        if (v3.length() != 32) {
                            v2_0++;
                        } else {
                            return v3;
                        }
                    }
                }
            }
            return "";
        } else {
            return "";
        }
    }

    public static String getDomainUrl(android.content.Context p10)
    {
        Exception v1_1 = p10.getContentResolver();
        String v8 = "";
        if (com.yunke.whats4b.other.MyDBConsts.DOMAIN_MODEL != null) {
            try {
                android.database.Cursor v9 = v1_1.query(com.yunke.whats4b.other.MyDBConsts.DOMAIN_MODEL, new String[] {"HTTP_URL"}), 0, 0, 0);
            } catch (Exception v10_6) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getDomainUrl caught >").append(v10_6.toString()).toString(), v10_6);
                if (v9 != null) {
                    try {
                        v9.close();
                    } catch (Exception v10_8) {
                        com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getDomainUrl caught >").append(v10_8.toString()).toString(), v10_8);
                    }
                }
                return v8;
            } catch (Exception v10_7) {
                if (v9 != null) {
                    try {
                        v9.close();
                    } catch (Exception v1_10) {
                        com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getDomainUrl caught >").append(v1_10.toString()).toString(), v1_10);
                    }
                }
                throw v10_7;
            }
            if ((v9 != null) && (v9.moveToNext())) {
                v8 = new StringBuilder().append(v9.getString(v9.getColumnIndex("HTTP_URL"))).append("/yunkeCellPhone/").toString();
            }
            if (v9 != null) {
                try {
                    v9.close();
                } catch (Exception v10_9) {
                    com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getDomainUrl caught >").append(v10_9.toString()).toString(), v10_9);
                }
            }
            return v8;
        } else {
            com.yunke.util.YunkeLog.e("YunkeUtil", "getDomainUrl is null");
            return "";
        }
    }

    public static java.util.ArrayList getDuoDir32Android11(android.content.Context p15)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1_10 = new java.io.File("/storage/emulated/999/yunke/MicroMsg/");
        java.io.File[] v3_1 = v1_10.listFiles();
        int v9 = 0;
        if ((v1_10.exists()) && ((v3_1 != null) && ((v3_1.length > 0) && ((v3_1 != null) && (v3_1.length > 0))))) {
            String v1_3 = v3_1.length;
            String v10_1 = 0;
            while (v10_1 < v1_3) {
                boolean v11_6 = v3_1[v10_1];
                if ((v11_6.isDirectory()) && ((!android.text.TextUtils.isEmpty(v11_6.getName())) && (v11_6.getName().length() >= 32))) {
                    java.io.File v12_17 = new StringBuilder().append("/storage/emulated/999/yunke/MicroMsg/").append(v11_6.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v12_17).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_17).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_17).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v12_17).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v11_6.getName()))) {
                        v0_1.add(v11_6.getName());
                    }
                }
                v10_1++;
            }
        }
        String v1_5 = new java.io.File("/storage/emulated/999/tencent/MicroMsg/");
        java.io.File[] v3_0 = v1_5.listFiles();
        if ((v1_5.exists()) && ((v3_0 != null) && ((v3_0.length > 0) && ((v3_0 != null) && (v3_0.length > 0))))) {
            String v1_9 = v3_0.length;
            while (v9 < v1_9) {
                String v10_2 = v3_0[v9];
                if ((v10_2.isDirectory()) && ((!android.text.TextUtils.isEmpty(v10_2.getName())) && (v10_2.getName().length() >= 32))) {
                    boolean v11_17 = new StringBuilder().append("/storage/emulated/999/tencent/MicroMsg/").append(v10_2.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v11_17).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v11_17).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v11_17).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v11_17).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v10_2.getName()))) {
                        v0_1.add(v10_2.getName());
                    }
                }
                v9++;
            }
        }
        java.util.Iterator v15_2 = com.yunke.whats4b.util.YunkeUtil.getmDBManager(p15).getDir32List(1);
        if ((v15_2 != null) && (v15_2.size() > 0)) {
            java.util.Iterator v15_3 = v15_2.iterator();
            while (v15_3.hasNext()) {
                String v1_15 = ((String) v15_3.next());
                if (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v1_15)) {
                    v0_1.add(v1_15);
                }
            }
        }
        return v0_1;
    }

    public static java.util.List getDuoFileTag(android.content.Context p15)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v15_17 = com.yunke.whats4b.util.YunkeUtil.getmDBManager(p15).getDir32List(1);
        if ((v15_17 != 0) && (v15_17.size() > 0)) {
            int v15_1 = v15_17.iterator();
            while (v15_1.hasNext()) {
                String v5_4 = ((String) v15_1.next());
                v0_1.add(new StringBuilder().append("/storage/emulated/999/yunke/MicroMsg/").append(v5_4).append("/").toString());
                v0_1.add(new StringBuilder().append("/storage/emulated/999/tencent/MicroMsg/").append(v5_4).append("/").toString());
                v0_1.add(new StringBuilder().append("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/").append(v5_4).append("/").toString());
            }
        }
        int v15_3 = new java.io.File("/storage/emulated/999/yunke/MicroMsg/");
        String v5_2 = v15_3.listFiles();
        int v8 = 0;
        if ((v15_3.exists()) && ((v5_2 != null) && ((v5_2.length > 0) && ((v5_2 != null) && (v5_2.length > 0))))) {
            int v15_8 = v5_2.length;
            int v9_0 = 0;
            while (v9_0 < v15_8) {
                String v10_0 = v5_2[v9_0];
                if ((v10_0.isDirectory()) && ((!android.text.TextUtils.isEmpty(v10_0.getName())) && (v10_0.getName().length() >= 32))) {
                    String v10_3 = new StringBuilder().append("/storage/emulated/999/yunke/MicroMsg/").append(v10_0.getName()).toString();
                    if ((new java.io.File(new StringBuilder().append(v10_3).append("/image2").toString()).exists()) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v10_3).append("/").toString()))) {
                        v0_1.add(new StringBuilder().append(v10_3).append("/").toString());
                    }
                }
                v9_0++;
            }
        }
        int v15_10 = new java.io.File("/storage/emulated/999/tencent/MicroMsg/");
        String v3_3 = v15_10.listFiles();
        if ((v15_10.exists()) && ((v3_3 != null) && ((v3_3.length > 0) && ((v3_3 != null) && (v3_3.length > 0))))) {
            int v15_14 = v3_3.length;
            boolean v11_19 = 0;
            while (v11_19 < v15_14) {
                String v12_19 = v3_3[v11_19];
                if ((v12_19.isDirectory()) && ((!android.text.TextUtils.isEmpty(v12_19.getName())) && (v12_19.getName().length() >= 32))) {
                    String v12_22 = new StringBuilder().append("/storage/emulated/999/tencent/MicroMsg/").append(v12_19.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v12_22).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_22).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_22).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v12_22).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v12_22).append("/").toString()))) {
                        v0_1.add(new StringBuilder().append(v12_22).append("/").toString());
                    }
                }
                v11_19++;
            }
        }
        int v15_16 = new java.io.File("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/");
        java.io.File[] v2_0 = v15_16.listFiles();
        if ((v15_16.exists()) && ((v2_0 != null) && ((v2_0.length > 0) && ((v2_0 != null) && (v2_0.length > 0))))) {
            int v15_21 = v2_0.length;
            while (v8 < v15_21) {
                String v3_4 = v2_0[v8];
                if ((v3_4.isDirectory()) && ((!android.text.TextUtils.isEmpty(v3_4.getName())) && (v3_4.getName().length() >= 32))) {
                    String v3_8 = new StringBuilder().append("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/").append(v3_4.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v3_8).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v3_8).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v3_8).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v3_8).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v3_8).append("/").toString()))) {
                        v0_1.add(new StringBuilder().append(v3_8).append("/").toString());
                    }
                }
                v8++;
            }
        }
        return v0_1;
    }

    public static java.util.List getDuoFileTagAndroid11(android.content.Context p16)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1_9 = new java.io.File("/storage/emulated/999/yunke/MicroMsg/");
        String v3_1 = v1_9.listFiles();
        String v8_1 = 32;
        int v9 = 0;
        if ((v1_9.exists()) && ((v3_1 != null) && ((v3_1.length > 0) && ((v3_1 != null) && (v3_1.length > 0))))) {
            int v1_3 = v3_1.length;
            int v11_0 = 0;
            while (v11_0 < v1_3) {
                String v12_0 = v3_1[v11_0];
                if ((v12_0.isDirectory()) && ((!android.text.TextUtils.isEmpty(v12_0.getName())) && (v12_0.getName().length() >= 32))) {
                    String v12_3 = new StringBuilder().append("/storage/emulated/999/yunke/MicroMsg/").append(v12_0.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v12_3).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_3).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_3).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v12_3).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v12_3).append("/").toString()))) {
                        v0_1.add(new StringBuilder().append(v12_3).append("/").toString());
                    }
                }
                v11_0++;
            }
        }
        int v1_5 = new java.io.File("/storage/emulated/999/tencent/MicroMsg/");
        int v11_1 = v1_5.listFiles();
        if ((v1_5.exists()) && ((v11_1 != 0) && ((v11_1.length > 0) && ((v11_1 != 0) && (v11_1.length > 0))))) {
            int v1_10 = v11_1.length;
            while (v9 < v1_10) {
                boolean v13_31 = v11_1[v9];
                if ((v13_31.isDirectory()) && ((!android.text.TextUtils.isEmpty(v13_31.getName())) && (v13_31.getName().length() >= v8_1))) {
                    String v14_7 = new StringBuilder().append("/storage/emulated/999/tencent/MicroMsg/").append(v13_31.getName()).toString();
                    boolean v13_2 = new StringBuilder().append("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/").append(v13_31.getName()).toString();
                    if ((new java.io.File(new StringBuilder().append(v14_7).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v14_7).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v14_7).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v14_7).append("/emoji").toString()).exists())))) {
                        if (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v14_7).append("/").toString())) {
                            v0_1.add(new StringBuilder().append(v14_7).append("/").toString());
                        }
                        if (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v13_2).append("/").toString())) {
                            v0_1.add(new StringBuilder().append(v13_2).append("/").toString());
                        }
                    }
                }
                v9++;
                v8_1 = 32;
            }
        }
        int v1_12 = com.yunke.whats4b.util.YunkeUtil.getmDBManager(p16).getDir32List(1);
        if ((v1_12 != 0) && (v1_12.size() > 0)) {
            int v1_13 = v1_12.iterator();
            while (v1_13.hasNext()) {
                String v4_4 = ((String) v1_13.next());
                v0_1.add(new StringBuilder().append("/storage/emulated/999/yunke/MicroMsg/").append(v4_4).append("/").toString());
                v0_1.add(new StringBuilder().append("/storage/emulated/999/tencent/MicroMsg/").append(v4_4).append("/").toString());
                v0_1.add(new StringBuilder().append("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/").append(v4_4).append("/").toString());
            }
        }
        return v0_1;
    }

    public static java.util.List getDuoFileUrlTag(android.content.Context p13)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v13_17 = com.yunke.whats4b.util.YunkeUtil.getmDBManager(p13).getDir32List(1);
        if ((v13_17 != 0) && (v13_17.size() > 0)) {
            int v13_1 = v13_17.iterator();
            while (v13_1.hasNext()) {
                v0_1.add(((String) v13_1.next()));
            }
        }
        int v13_3 = new java.io.File("/storage/emulated/999/yunke/MicroMsg/");
        java.io.File[] v2_0 = v13_3.listFiles();
        int v5 = 0;
        if ((v13_3.exists()) && ((v2_0 != null) && ((v2_0.length > 0) && ((v2_0 != null) && (v2_0.length > 0))))) {
            int v13_8 = v2_0.length;
            int v6_0 = 0;
            while (v6_0 < v13_8) {
                String v7_0 = v2_0[v6_0];
                if ((v7_0.isDirectory()) && ((!android.text.TextUtils.isEmpty(v7_0.getName())) && ((v7_0.getName().length() >= 32) && ((new java.io.File(new StringBuilder().append(new StringBuilder().append("/storage/emulated/999/yunke/MicroMsg/").append(v7_0.getName()).toString()).append("/image2").toString()).exists()) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v7_0.getName())))))) {
                    v0_1.add(v7_0.getName());
                }
                v6_0++;
            }
        }
        int v13_10 = new java.io.File("/storage/emulated/999/tencent/MicroMsg/");
        java.io.File[] v2_1 = v13_10.listFiles();
        if ((v13_10.exists()) && ((v2_1 != null) && ((v2_1.length > 0) && ((v2_1 != null) && (v2_1.length > 0))))) {
            int v13_14 = v2_1.length;
            String v8_1 = 0;
            while (v8_1 < v13_14) {
                boolean v9_6 = v2_1[v8_1];
                if ((v9_6.isDirectory()) && ((!android.text.TextUtils.isEmpty(v9_6.getName())) && (v9_6.getName().length() >= 32))) {
                    java.io.File v10_16 = new StringBuilder().append("/storage/emulated/999/tencent/MicroMsg/").append(v9_6.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v10_16).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v10_16).append("/image2").toString()).exists()) || (new java.io.File(new StringBuilder().append(v10_16).append("/video").toString()).exists()))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v9_6.getName()))) {
                        v0_1.add(v9_6.getName());
                    }
                }
                v8_1++;
            }
        }
        int v13_16 = new java.io.File("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/");
        java.io.File[] v2_2 = v13_16.listFiles();
        if ((v13_16.exists()) && ((v2_2 != null) && ((v2_2.length > 0) && ((v2_2 != null) && (v2_2.length > 0))))) {
            int v13_21 = v2_2.length;
            while (v5 < v13_21) {
                String v8_18 = v2_2[v5];
                if ((v8_18.isDirectory()) && ((!android.text.TextUtils.isEmpty(v8_18.getName())) && (v8_18.getName().length() >= 32))) {
                    boolean v9_20 = new StringBuilder().append("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/").append(v8_18.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v9_20).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v9_20).append("/image2").toString()).exists()) || (new java.io.File(new StringBuilder().append(v9_20).append("/video").toString()).exists()))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v8_18.getName()))) {
                        v0_1.add(v8_18.getName());
                    }
                }
                v5++;
            }
        }
        return v0_1;
    }

    public static java.util.List getFileTag(android.content.Context p15)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1 = 0;
        int v15_14 = com.yunke.whats4b.util.YunkeUtil.getmDBManager(p15).getDir32List(0);
        if ((v15_14 != 0) && (v15_14.size() > 0)) {
            int v15_5 = v15_14.iterator();
            while (v15_5.hasNext()) {
                String v7_10 = ((String) v15_5.next());
                v0_1.add(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").append(v7_10).append("/").toString());
                v0_1.add(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").append(v7_10).append("/").toString());
                v0_1.add(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/").append(v7_10).append("/").toString());
            }
        }
        int v15_8 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").toString());
        String v7_8 = v15_8.listFiles();
        if ((v15_8.exists()) && ((v7_8 != null) && ((v7_8.length > 0) && ((v7_8 != null) && (v7_8.length > 0))))) {
            int v15_12 = v7_8.length;
            int v10_0 = 0;
            while (v10_0 < v15_12) {
                boolean v11_30 = v7_8[v10_0];
                if ((v11_30.isDirectory()) && ((!android.text.TextUtils.isEmpty(v11_30.getName())) && (v11_30.getName().length() >= 32))) {
                    boolean v11_33 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").append(v11_30.getName()).toString();
                    if ((new java.io.File(new StringBuilder().append(v11_33).append("/image2").toString()).exists()) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v11_33).append("/").toString()))) {
                        v0_1.add(new StringBuilder().append(v11_33).append("/").toString());
                    }
                }
                v10_0++;
            }
        }
        int v15_15 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").toString());
        String v4_12 = v15_15.listFiles();
        if ((v15_15.exists()) && ((v4_12 != null) && ((v4_12.length > 0) && ((v4_12 != null) && (v4_12.length > 0))))) {
            int v15_19 = v4_12.length;
            boolean v11_29 = 0;
            while (v11_29 < v15_19) {
                String v12_22 = v4_12[v11_29];
                if ((v12_22.isDirectory()) && ((!android.text.TextUtils.isEmpty(v12_22.getName())) && (v12_22.getName().length() >= 32))) {
                    String v12_25 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").append(v12_22.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v12_25).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_25).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v12_25).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v12_25).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v12_25).append("/").toString()))) {
                        v0_1.add(new StringBuilder().append(v12_25).append("/").toString());
                    }
                }
                v11_29++;
            }
        }
        int v15_21 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/").toString());
        java.io.File[] v3_6 = v15_21.listFiles();
        if ((v15_21.exists()) && ((v3_6 != null) && ((v3_6.length > 0) && ((v3_6 != null) && (v3_6.length > 0))))) {
            int v15_4 = v3_6.length;
            while (v1 < v15_4) {
                String v4_0 = v3_6[v1];
                if ((v4_0.isDirectory()) && ((!android.text.TextUtils.isEmpty(v4_0.getName())) && (v4_0.getName().length() >= 32))) {
                    String v4_3 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/").append(v4_0.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v4_3).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v4_3).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v4_3).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v4_3).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v4_3).append("/").toString()))) {
                        v0_1.add(new StringBuilder().append(v4_3).append("/").toString());
                    }
                }
                v1++;
            }
        }
        return v0_1;
    }

    public static java.util.List getFileTagAndroid11(android.content.Context p18)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1_5 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").toString());
        String v2_7 = v1_5.listFiles();
        StringBuilder v9_16 = 32;
        if ((v1_5.exists()) && ((v2_7 != null) && ((v2_7.length > 0) && ((v2_7 != null) && (v2_7.length > 0))))) {
            String v1_14 = v2_7.length;
            int v12_0 = 0;
            while (v12_0 < v1_14) {
                String v13_0 = v2_7[v12_0];
                if ((v13_0.isDirectory()) && ((!android.text.TextUtils.isEmpty(v13_0.getName())) && (v13_0.getName().length() >= 32))) {
                    String v13_3 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").append(v13_0.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v13_3).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v13_3).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v13_3).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v13_3).append("/emoji").toString()).exists())))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v13_3).append("/").toString()))) {
                        v0_1.add(new StringBuilder().append(v13_3).append("/").toString());
                    }
                }
                v12_0++;
            }
        }
        String v1_16 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").toString());
        String v2_15 = v1_16.listFiles();
        if ((v1_16.exists()) && ((v2_15 != null) && ((v2_15.length > 0) && ((v2_15 != null) && (v2_15.length > 0))))) {
            String v1_11 = v2_15.length;
            boolean v14_0 = 0;
            while (v14_0 < v1_11) {
                int v17;
                String v15_0 = v2_15[v14_0];
                if ((!v15_0.isDirectory()) || ((android.text.TextUtils.isEmpty(v15_0.getName())) || (v15_0.getName().length() < v9_16))) {
                    v17 = v1_11;
                } else {
                    StringBuilder v9_4 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").append(v15_0.getName()).toString();
                    v17 = v1_11;
                    String v1_4 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/").append(v15_0.getName()).toString();
                    if ((new java.io.File(new StringBuilder().append(v9_4).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v9_4).append("/image2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v9_4).append("/video").toString()).exists()) || (new java.io.File(new StringBuilder().append(v9_4).append("/emoji").toString()).exists())))) {
                        if (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v9_4).append("/").toString())) {
                            v0_1.add(new StringBuilder().append(v9_4).append("/").toString());
                        }
                        if (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, new StringBuilder().append(v1_4).append("/").toString())) {
                            v0_1.add(new StringBuilder().append(v1_4).append("/").toString());
                        }
                    }
                }
                v14_0++;
                v1_11 = v17;
                v9_16 = 32;
            }
        }
        String v1_21 = com.yunke.whats4b.util.YunkeUtil.getmDBManager(p18).getDir32List(0);
        if ((v1_21 != null) && (v1_21.size() > 0)) {
            String v1_22 = v1_21.iterator();
            while (v1_22.hasNext()) {
                String v2_20 = ((String) v1_22.next());
                v0_1.add(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").append(v2_20).append("/").toString());
                v0_1.add(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").append(v2_20).append("/").toString());
                v0_1.add(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/").append(v2_20).append("/").toString());
            }
        }
        return v0_1;
    }

    public static java.util.List getFileUrlTag(android.content.Context p13)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1 = 0;
        int v13_13 = com.yunke.whats4b.util.YunkeUtil.getmDBManager(p13).getDir32List(0);
        if ((v13_13 != 0) && (v13_13.size() > 0)) {
            int v13_4 = v13_13.iterator();
            while (v13_4.hasNext()) {
                v0_1.add(((String) v13_4.next()));
            }
        }
        int v13_7 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").toString());
        String v2_9 = v13_7.listFiles();
        if ((v13_7.exists()) && ((v2_9 != null) && ((v2_9.length > 0) && ((v2_9 != null) && (v2_9.length > 0))))) {
            int v13_11 = v2_9.length;
            int v7_0 = 0;
            while (v7_0 < v13_11) {
                String v8_3 = v2_9[v7_0];
                if ((v8_3.isDirectory()) && ((!android.text.TextUtils.isEmpty(v8_3.getName())) && ((v8_3.getName().length() >= 32) && ((new java.io.File(new StringBuilder().append(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/yunke/").append("MicroMsg/").append(v8_3.getName()).toString()).append("/image2").toString()).exists()) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v8_3.getName())))))) {
                    v0_1.add(v8_3.getName());
                }
                v7_0++;
            }
        }
        int v13_14 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").toString());
        String v2_15 = v13_14.listFiles();
        if ((v13_14.exists()) && ((v2_15 != null) && ((v2_15.length > 0) && ((v2_15 != null) && (v2_15.length > 0))))) {
            int v13_18 = v2_15.length;
            String v8_2 = 0;
            while (v8_2 < v13_18) {
                boolean v9_17 = v2_15[v8_2];
                if ((v9_17.isDirectory()) && ((!android.text.TextUtils.isEmpty(v9_17.getName())) && (v9_17.getName().length() >= 32))) {
                    java.io.File v10_21 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/tencent/MicroMsg/").append(v9_17.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v10_21).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v10_21).append("/image2").toString()).exists()) || (new java.io.File(new StringBuilder().append(v10_21).append("/video").toString()).exists()))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v9_17.getName()))) {
                        v0_1.add(v9_17.getName());
                    }
                }
                v8_2++;
            }
        }
        int v13_20 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/").toString());
        String v2_22 = v13_20.listFiles();
        if ((v13_20.exists()) && ((v2_22 != null) && ((v2_22.length > 0) && ((v2_22 != null) && (v2_22.length > 0))))) {
            int v13_3 = v2_22.length;
            while (v1 < v13_3) {
                String v8_0 = v2_22[v1];
                if ((v8_0.isDirectory()) && ((!android.text.TextUtils.isEmpty(v8_0.getName())) && (v8_0.getName().length() >= 32))) {
                    boolean v9_10 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/").append(v8_0.getName()).toString();
                    if (((new java.io.File(new StringBuilder().append(v9_10).append("/voice2").toString()).exists()) || ((new java.io.File(new StringBuilder().append(v9_10).append("/image2").toString()).exists()) || (new java.io.File(new StringBuilder().append(v9_10).append("/video").toString()).exists()))) && (!com.yunke.whats4b.util.YunkeUtil.isListContainsString(v0_1, v8_0.getName()))) {
                        v0_1.add(v8_0.getName());
                    }
                }
                v1++;
            }
        }
        return v0_1;
    }

    public static int getFriendsCount(android.content.Context p9, String p10, android.database.sqlite.SQLiteDatabase p11)
    {
        int v8 = 0;
        try {
            com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesLong(p9, 0, "whatsAppTimeInfo", new StringBuilder().append("friends").append(p10).toString(), 0);
            android.database.Cursor v7_0 = p11.rawQuery("SELECT COUNT(*) FROM wa_contacts WHERE is_whatsapp_user = 1", 0);
        } catch (int v9_3) {
            com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getFriendsCount caught > ").append(v9_3.toString()).toString(), v9_3);
            com.yunke.whats4b.util.YunkeUtil.closeCursor(v7_0, "getFriendsCount");
            return v8;
        } catch (int v9_4) {
            com.yunke.whats4b.util.YunkeUtil.closeCursor(v7_0, "getFriendsCount");
            throw v9_4;
        }
        if (v7_0 != null) {
            if (!v7_0.moveToFirst()) {
                com.yunke.whats4b.util.YunkeUtil.closeCursor(v7_0, "getFriendsCount");
                return v8;
            } else {
                v8 = v7_0.getInt(0);
                com.yunke.whats4b.util.YunkeUtil.closeCursor(v7_0, "getFriendsCount");
                return v8;
            }
        } else {
            com.yunke.whats4b.util.YunkeUtil.closeCursor(v7_0, "getFriendsCount");
            return 0;
        }
    }

    public static int getGPSForbidContolStatus(android.content.Context p3, int p4, String p5)
    {
        Exception v3_6 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue("common_config", p3, "");
        if (!android.text.TextUtils.isEmpty(v3_6)) {
            try {
                String v0_1 = new org.json.JSONObject(v3_6).optInt("gps");
                com.yunke.util.YunkeLog.v(p5, new StringBuilder().append("YunkeUtil.getGPSForbidContolStatus common_config=").append(v3_6).append(" gpsForbidControl=").append(v0_1).toString());
                return v0_1;
            } catch (Exception v3_5) {
                com.yunke.util.YunkeLog.e(p5, new StringBuilder().append("YunkeUtil.getGPSForbidContolStatus caught > ").append(v3_5.toString()).toString(), v3_5);
                return p4;
            }
        } else {
            return 0;
        }
    }

    public static String getIMEI(android.content.Context p9)
    {
        long v0_0 = com.yunke.whats4b.util.YunkeUtil.getMotoImei();
        if (android.text.TextUtils.isEmpty(v0_0)) {
            String v2 = "";
            try {
                android.database.Cursor v1_0 = p9.getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.deviceInfo/deviceInfo"), 0, 0, 0, 0);
            } catch (String v9_7) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getIMEI caught > ").append(v9_7.toString()).toString(), v9_7);
                if (v1_0 == null) {
                    return v2;
                } else {
                    v1_0.close();
                    return v2;
                }
                if (v1_0 == null) {
                    return v2;
                } else {
                }
            } catch (String v9_8) {
                if (v1_0 != null) {
                    v1_0.close();
                }
                throw v9_8;
            }
            if ((v1_0 != null) && (v1_0.moveToNext())) {
                v2 = v1_0.getString(v1_0.getColumnIndex("imei1"));
                String v9_6 = v1_0.getString(v1_0.getColumnIndex("imei2"));
                if ((!android.text.TextUtils.isEmpty(v2)) && (!android.text.TextUtils.isEmpty(v9_6))) {
                    if (Long.parseLong(v2) <= Long.parseLong(v9_6)) {
                        if (v1_0 != null) {
                            v1_0.close();
                        }
                        return v2;
                    } else {
                        if (v1_0 != null) {
                            v1_0.close();
                        }
                        return v9_6;
                    }
                }
            }
        } else {
            return v0_0;
        }
    }

    public static org.json.JSONObject getLocationConfigValue(android.content.Context p4)
    {
        String v4_1 = com.yunke.whats4b.util.YunkeUtil.getPhoneConfigInfo(p4);
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            try {
                org.json.JSONObject v0_20 = new org.json.JSONObject(v4_1);
                String v4_2 = v0_20.optString("code");
            } catch (String v4_9) {
                com.yunke.util.YunkeLog.e("Location", new StringBuilder().append("YunkeUtil.getLocationConfigValue caught > ").append(v4_9.toString()).toString(), v4_9);
                return 0;
            }
            if (!v4_2.equals("10000")) {
                com.yunke.util.YunkeLog.e("Location", new StringBuilder().append("YunkeUtil.getLocationConfigValue response code err ").append(v4_2).toString());
                return 0;
            } else {
                String v4_7 = new org.json.JSONObject(v0_20.optString("data")).optString("time_upload_location");
                com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("YunkeUtil.getLocationConfigValue: strPeriod=").append(v4_7).toString());
                if (!android.text.TextUtils.isEmpty(v4_7)) {
                    return new org.json.JSONObject(v4_7);
                } else {
                    com.yunke.util.YunkeLog.e("Location", "YunkeUtil.getLocationConfigValue: invalid period string value.");
                    return 0;
                }
            }
        } else {
            com.yunke.util.YunkeLog.e("Location", "YunkeUtil.getLocationConfigValue invalid phone config.");
            return 0;
        }
    }

    public static String getMotoImei()
    {
        try {
            String v1_2 = com.yunke.whats4b.util.FileUtil.readContentFromFile(new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/.yunke_log/imei.json").toString()));
        } catch (String v1_4) {
            com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getMotoImei caught > ").append(v1_4.toString()).toString(), v1_4);
            return "";
        }
        if (!android.text.TextUtils.isEmpty(v1_2)) {
            return new org.json.JSONObject(v1_2).optString("imei", "");
        } else {
            return "";
        }
    }

    public static String getMyDBCallRecordFormatType(android.content.Context p4)
    {
        String v4_1 = com.yunke.whats4b.util.YunkeUtil.getPhoneConfigInfo(p4);
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            try {
                boolean v0_13 = new org.json.JSONObject(v4_1);
            } catch (String v4_7) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("getMyDBCallRecordFormatType caught > ").append(v4_7.toString()).toString(), v4_7);
                return "myd_call_record_format_type_pcm";
            }
            if (!v0_13.optString("code").equals("10000")) {
                return "myd_call_record_format_type_pcm";
            } else {
                String v4_6 = new org.json.JSONObject(v0_13.optString("data")).optString("myd_call_record_format_type");
                if (!android.text.TextUtils.isEmpty(v4_6)) {
                    if ((!v4_6.equals("myd_call_record_format_type_pcm")) && (!v4_6.equals("myd_call_record_format_type_mp3"))) {
                        return "myd_call_record_format_type_pcm";
                    } else {
                        return v4_6;
                    }
                } else {
                    return "myd_call_record_format_type_pcm";
                }
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "getMyDBCallRecordFormatType: invalid config.");
            return "myd_call_record_format_type_pcm";
        }
    }

    public static java.util.List getNonAndroidDataVoiceList(java.util.List p4)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (p4 != null) {
            try {
                if (p4.size() > 0) {
                    java.util.Iterator v4_2 = p4.iterator();
                    while (v4_2.hasNext()) {
                        com.yunke.whats4b.bean.Voice_V1 v1_1 = ((com.yunke.whats4b.bean.Voice_V1) v4_2.next());
                        if ((!android.text.TextUtils.isEmpty(v1_1.getUrl())) && (!v1_1.getUrl().contains("Android/data/com.tencent.mm/MicroMsg"))) {
                            v0_1.add(v1_1);
                        }
                    }
                } else {
                }
            } catch (java.util.Iterator v4_1) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getNonAndroidDataVoiceList caught > ").append(v4_1.toString()).toString(), v4_1);
            }
        }
        return v0_1;
    }

    public static android.content.pm.PackageInfo getPackageInfo(android.content.Context p2, String p3)
    {
        try {
            return p2.getPackageManager().getPackageInfo(p3, 4096);
        } catch (int v2_4) {
            com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getPackageInfo ").append(p3).append(" caught >").append(v2_4.toString()).toString(), v2_4);
            return 0;
        }
    }

    public static long getPackageVersionCode(android.content.Context p1, String p2)
    {
        try {
            long v1_5 = p1.getPackageManager().getPackageInfo(p2, 4096);
        } catch (long v1_6) {
            com.yunke.util.YunkeLog.e("YunkeUtil", "getPackageVersionCode caught > ", v1_6);
            v1_5 = 0;
        }
        if (v1_5 != 0) {
            return ((long) v1_5.versionCode);
        } else {
            return 0;
        }
    }

    public static String getPackageVersionName(android.content.Context p1, String p2)
    {
        try {
            String v1_4 = p1.getPackageManager().getPackageInfo(p2, 4096);
        } catch (String v1_5) {
            com.yunke.util.YunkeLog.e("YunkeUtil", "getPackageVersionName caught > ", v1_5);
            v1_4 = 0;
        }
        if (v1_4 != null) {
            return v1_4.versionName;
        } else {
            return "";
        }
    }

    public static String getPhoneConfigFromQyfw(android.content.Context p10)
    {
        try {
            android.database.Cursor v3 = p10.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/phoneConfig/query"), new String[] {"config"}), "configType=?", new String[] {"phoneConfig"}), 0);
        } catch (Exception v10_1) {
            android.util.Log.e("YunkeUtil", "getPhoneConfigInfo qyfw: caugth exception.", v10_1);
            if (v3 == null) {
                return "";
            } else {
                v3.close();
                return "";
            }
            if (v3 != null) {
                try {
                    v3.close();
                } catch (Exception v10_5) {
                    android.util.Log.e("YunkeUtil", "getPhoneConfigInfo qyfw : close cs caught exception.", v10_5);
                }
            }
            return Exception v0_3;
        } catch (Exception v10_2) {
            if (v3 != null) {
                try {
                    v3.close();
                } catch (Exception v0_5) {
                    android.util.Log.e("YunkeUtil", "getPhoneConfigInfo qyfw : close cs caught exception.", v0_5);
                }
            }
            throw v10_2;
        } catch (Exception v10_3) {
            android.util.Log.e("YunkeUtil", "getPhoneConfigInfo qyfw : close cs caught exception.", v10_3);
            return "";
        }
        if ((v3 != null) && (v3.moveToNext())) {
            Exception v0_2 = v3.getString(v3.getColumnIndex("config"));
            if (!android.text.TextUtils.isEmpty(v0_2)) {
                int v4_3 = new org.json.JSONObject();
                v4_3.put("code", 10000);
                v4_3.put("data", v0_2);
                v0_3 = v4_3.toString();
                if (!android.text.TextUtils.isEmpty(v0_3)) {
                    com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(p10, 0, "phoneInfo", "phoneConfigInfo", v0_3);
                }
            }
        }
        if (v3 == null) {
            return "";
        } else {
            v3.close();
            return "";
        }
    }

    public static String getPhoneConfigInfo(android.content.Context p7)
    {
        int v0_0 = p7.getContentResolver();
        boolean v1_3 = com.yunke.whats4b.util.YunkeUtil.PHONE_MODEL;
        String v6 = 0;
        if (v1_3) {
            try {
                int v0_1 = v0_0.query(v1_3, new String[] {"JSON"}), 0, 0, 0);
            } catch (int v7_2) {
                v0_1 = 0;
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getPhoneConfigInfo caught > ").append(v7_2.toString()).toString(), v7_2);
                if (v0_1 == 0) {
                    return v6;
                } else {
                    v0_1.close();
                    return v6;
                }
                if (v0_1 != 0) {
                    v0_1.close();
                }
                return 0;
            } catch (int v7_1) {
                if (v6 != null) {
                    v6.close();
                }
                throw v7_1;
            } catch (int v7_1) {
                v6 = v0_1;
            }
            if (v0_1 != 0) {
                try {
                    if (v0_1.getCount() != 0) {
                        if (v0_1.moveToNext()) {
                            v6 = v0_1.getString(v0_1.getColumnIndex("JSON"));
                        }
                    } else {
                        if (v0_1 != 0) {
                            v0_1.close();
                        }
                    }
                } catch (int v7_2) {
                }
            }
            if (v0_1 == 0) {
                return v6;
            } else {
            }
        } else {
            return 0;
        }
    }

    public static String getPictureTAGByContent(String p11)
    {
        if (!android.text.TextUtils.isEmpty(p11)) {
            try {
                if (p11.contains(":")) {
                    String v11_1 = p11.split(":");
                    if (v11_1 != null) {
                        if (v11_1.length > 0) {
                            int v1_2 = v11_1.length;
                            int v4 = 0;
                            while (v4 < v1_2) {
                                String[] v5_0 = v11_1[v4];
                                if (!android.text.TextUtils.isEmpty(v5_0)) {
                                    if (v5_0.contains(" ")) {
                                        String[] v5_1 = v5_0.split(" ");
                                        if (v5_1 != null) {
                                            if (v5_1.length > 0) {
                                                int v7 = 0;
                                                while (v7 < v5_1.length) {
                                                    String v8 = v5_1[v7];
                                                    if ((android.text.TextUtils.isEmpty(v8)) || (v8.length() != 32)) {
                                                        v7++;
                                                    } else {
                                                        return v8.toUpperCase();
                                                    }
                                                }
                                            } else {
                                            }
                                        }
                                    }
                                } else {
                                }
                                v4++;
                            }
                        } else {
                        }
                    }
                    return "";
                }
            } catch (String v11_3) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getPictureNameAndPathByContent caught > ").append(v11_3.toString()).toString(), v11_3);
            }
            return "";
        } else {
            return "";
        }
    }

    public static String getPictureUrlByLength(android.content.Context p6, String p7)
    {
        int v0_0 = p6.getContentResolver();
        String[] v4 = new String[1];
        v4[0] = p7;
        android.database.Cursor v6_1 = v0_0.query(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, 0, "_size = ?", v4, "bucket_display_name");
        if (v6_1 != null) {
            try {
                if (v6_1.moveToNext()) {
                    String v7_3 = v6_1.getString(v6_1.getColumnIndexOrThrow("_data"));
                    com.yunke.whats4b.util.YunkeUtil.closeCursor(v6_1);
                    return v7_3;
                }
            } catch (int v0_2) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getPictureUrlByLength caught > ").append(v0_2.toString()).toString(), v0_2);
            } catch (String v7_2) {
                com.yunke.whats4b.util.YunkeUtil.closeCursor(v6_1);
                throw v7_2;
            }
            com.yunke.whats4b.util.YunkeUtil.closeCursor(v6_1);
            return "";
        } else {
            com.yunke.whats4b.util.YunkeUtil.closeCursor(v6_1);
            return "";
        }
    }

    public static String getQQByPath(String p6)
    {
        String v2 = "";
        if (!android.text.TextUtils.isEmpty(p6)) {
            try {
                int v1_6 = javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder();
                org.w3c.dom.Element v3_0 = new java.io.File(new StringBuilder().append(p6).append("Last_Login.xml").toString());
            } catch (org.w3c.dom.NodeList v6_8) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getQQByPath caught > ").append(v6_8.toString()).toString(), v6_8);
                return v2;
            }
            if (v3_0.exists()) {
                org.w3c.dom.NodeList v6_7 = v1_6.parse(v3_0).getDocumentElement().getChildNodes();
                int v1_1 = 0;
                while (v1_1 < v6_7.getLength()) {
                    org.w3c.dom.Element v3_2 = v6_7.item(v1_1);
                    if ((v3_2 instanceof org.w3c.dom.Element)) {
                        org.w3c.dom.Element v3_3 = ((org.w3c.dom.Element) v3_2);
                        if ((v3_3.getAttribute("name") != null) && ("uin".equals(v3_3.getAttribute("name")))) {
                            v2 = v3_3.getTextContent();
                        }
                    }
                    v1_1++;
                }
                return v2;
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public static String getQQIMEIByPath(String p5, String p6)
    {
        String v2 = "";
        if ((!android.text.TextUtils.isEmpty(p5)) && (!android.text.TextUtils.isEmpty(p6))) {
            try {
                int v6_1 = javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder();
                String v1_2 = new java.io.File(new StringBuilder().append(p5).append("appcenter_mobileinfo.xml").toString());
            } catch (org.w3c.dom.NodeList v5_8) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getQQIMEIByPath caught > ").append(v5_8.toString()).toString(), v5_8);
            }
            if (v1_2.exists()) {
                org.w3c.dom.NodeList v5_7 = v6_1.parse(v1_2).getDocumentElement().getChildNodes();
                int v6_2 = 0;
                while (v6_2 < v5_7.getLength()) {
                    String v1_4 = v5_7.item(v6_2);
                    if ((v1_4 instanceof org.w3c.dom.Element)) {
                        String v1_5 = ((org.w3c.dom.Element) v1_4);
                        if ((v1_5.getAttribute("name") != null) && ("wifi_mac_address".equals(v1_5.getAttribute("name")))) {
                            v2 = v1_5.getTextContent();
                        }
                    }
                    v6_2++;
                }
            } else {
                return "";
            }
        }
        return v2;
    }

    public static String getRealEmojiUrl(String p8, String p9, android.content.Context p10, String p11)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v0_1;
            if (android.os.Build$VERSION.SDK_INT < 30) {
                v0_1 = com.yunke.whats4b.util.YunkeUtil.getFileTag(p10);
            } else {
                v0_1 = com.yunke.whats4b.util.YunkeUtil.getFileTagAndroid11(p10);
            }
            if ((v0_1 != null) && (v0_1.size() > 0)) {
                String v0_15 = v0_1.iterator();
                while (v0_15.hasNext()) {
                    boolean v6_15;
                    boolean v6_9 = ((String) v0_15.next());
                    if (android.text.TextUtils.isEmpty(p9)) {
                        v6_15 = new StringBuilder().append(v6_9).append("emoji/").append(p8).append("_cover").toString();
                    } else {
                        v6_15 = new StringBuilder().append(v6_9).append("emoji/").append(p9).append("/").append(p8).append("_cover").toString();
                    }
                    if (new java.io.File(v6_15).exists()) {
                        return v6_15;
                    }
                }
            }
            StringBuilder v10_3;
            if (android.os.Build$VERSION.SDK_INT < 30) {
                v10_3 = com.yunke.whats4b.util.YunkeUtil.getDuoFileTag(p10);
            } else {
                v10_3 = com.yunke.whats4b.util.YunkeUtil.getDuoFileTagAndroid11(p10);
            }
            if ((v10_3 != null) && (v10_3.size() > 0)) {
                StringBuilder v10_4 = v10_3.iterator();
                while (v10_4.hasNext()) {
                    String v0_8;
                    String v0_3 = ((String) v10_4.next());
                    if (android.text.TextUtils.isEmpty(p9)) {
                        v0_8 = new StringBuilder().append(v0_3).append("emoji/").append(p8).append("_cover").toString();
                    } else {
                        v0_8 = new StringBuilder().append(v0_3).append("emoji/").append(p9).append("/").append(p8).append("_cover").toString();
                    }
                    if (new java.io.File(v0_8).exists()) {
                        return v0_8;
                    }
                }
            }
            if (android.os.Build$VERSION.SDK_INT < 30) {
                return "";
            } else {
                String v8_3;
                if (!"1".equals(p11)) {
                    if (android.text.TextUtils.isEmpty(p9)) {
                        v8_3 = new StringBuilder().append("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/dir32/emoji/").append(p8).append("_cover").toString();
                    } else {
                        v8_3 = new StringBuilder().append("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/dir32/emoji/").append(p9).append("/").append(p8).append("_cover").toString();
                    }
                } else {
                    if (android.text.TextUtils.isEmpty(p9)) {
                        v8_3 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/dir32/emoji/").append(p8).append("_cover").toString();
                    } else {
                        v8_3 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/dir32/emoji/").append(p9).append("/").append(p8).append("_cover").toString();
                    }
                }
                return v8_3;
            }
        } else {
            return "";
        }
    }

    public static String getRealUrl(String p9, android.content.Context p10)
    {
        String v0 = com.yunke.whats4b.util.YunkeUtil.getUrlTag(p9);
        if (!android.text.TextUtils.isEmpty(v0)) {
            String v1_0 = 0;
            if (!p9.startsWith("/storage/emulated/0")) {
                if (p9.startsWith("/storage/emulated/999")) {
                    v1_0 = com.yunke.whats4b.util.YunkeUtil.getDuoFileUrlTag(p10);
                }
            } else {
                v1_0 = com.yunke.whats4b.util.YunkeUtil.getFileUrlTag(p10);
            }
            if ((v1_0 != null) && (v1_0.size() != 0)) {
                java.util.Iterator v10_2 = v1_0.iterator();
                while (v10_2.hasNext()) {
                    boolean v2_3 = p9.replace(v0, ((String) v10_2.next()));
                    boolean v5_2 = new java.io.File(v2_3);
                    if ((v5_2.exists()) && ((v5_2.length() > 0) && (!v5_2.isDirectory()))) {
                        return v2_3;
                    }
                }
                java.util.Iterator v10_3 = v1_0.iterator();
                while (v10_3.hasNext()) {
                    boolean v2_21 = p9.replace(v0, ((String) v10_3.next())).replace("Android/data/com.tencent.mm", "yunke");
                    boolean v5_5 = new java.io.File(v2_21);
                    if ((v5_5.exists()) && ((v5_5.length() > 0) && (!v5_5.isDirectory()))) {
                        return v2_21;
                    }
                }
                java.util.Iterator v10_4 = v1_0.iterator();
                while (v10_4.hasNext()) {
                    boolean v2_16 = p9.replace(v0, ((String) v10_4.next())).replace("/tencent/", "/yunke/");
                    long v6_9 = new java.io.File(v2_16);
                    if ((v6_9.exists()) && ((v6_9.length() > 0) && (!v6_9.isDirectory()))) {
                        return v2_16;
                    }
                }
                java.util.Iterator v10_5 = v1_0.iterator();
                while (v10_5.hasNext()) {
                    String v1_6 = p9.replace(v0, ((String) v10_5.next())).replace("Android/data/com.tencent.mm", "tencent");
                    boolean v2_10 = new java.io.File(v1_6);
                    if ((v2_10.exists()) && ((v2_10.length() > 0) && (!v2_10.isDirectory()))) {
                        return v1_6;
                    }
                }
            }
            return p9;
        } else {
            return p9;
        }
    }

    public static String getRealUrlAndroid11(String p9, android.content.Context p10)
    {
        String v0 = com.yunke.whats4b.util.YunkeUtil.getUrlTag(p9);
        if (!android.text.TextUtils.isEmpty(v0)) {
            String v1_0 = 0;
            if (!p9.startsWith("/storage/emulated/0")) {
                if (p9.startsWith("/storage/emulated/999")) {
                    v1_0 = com.yunke.whats4b.util.YunkeUtil.getDuoFileTagAndroid11(p10);
                }
            } else {
                v1_0 = com.yunke.whats4b.util.YunkeUtil.getFileTagAndroid11(p10);
            }
            if ((v1_0 != null) && (v1_0.size() != 0)) {
                java.util.Iterator v10_2 = v1_0.iterator();
                while (v10_2.hasNext()) {
                    boolean v2_3 = p9.replace(v0, ((String) v10_2.next()));
                    boolean v5_2 = new java.io.File(v2_3);
                    if ((v5_2.exists()) && ((v5_2.length() > 0) && (!v5_2.isDirectory()))) {
                        return v2_3;
                    }
                }
                java.util.Iterator v10_3 = v1_0.iterator();
                while (v10_3.hasNext()) {
                    boolean v2_21 = p9.replace(v0, ((String) v10_3.next())).replace("Android/data/com.tencent.mm", "yunke");
                    boolean v5_5 = new java.io.File(v2_21);
                    if ((v5_5.exists()) && ((v5_5.length() > 0) && (!v5_5.isDirectory()))) {
                        return v2_21;
                    }
                }
                java.util.Iterator v10_4 = v1_0.iterator();
                while (v10_4.hasNext()) {
                    boolean v2_16 = p9.replace(v0, ((String) v10_4.next())).replace("/tencent/", "/yunke/");
                    long v6_9 = new java.io.File(v2_16);
                    if ((v6_9.exists()) && ((v6_9.length() > 0) && (!v6_9.isDirectory()))) {
                        return v2_16;
                    }
                }
                java.util.Iterator v10_5 = v1_0.iterator();
                while (v10_5.hasNext()) {
                    String v1_6 = p9.replace(v0, ((String) v10_5.next())).replace("Android/data/com.tencent.mm", "tencent");
                    boolean v2_10 = new java.io.File(v1_6);
                    if ((v2_10.exists()) && ((v2_10.length() > 0) && (!v2_10.isDirectory()))) {
                        return v1_6;
                    }
                }
            }
            return p9;
        } else {
            return p9;
        }
    }

    public static String getRealVideoUrlAndroid11(String p6, android.content.Context p7, String p8)
    {
        String v1 = "";
        if (!android.text.TextUtils.isEmpty(p6)) {
            String v0_1;
            if (android.os.Build$VERSION.SDK_INT < 30) {
                v0_1 = com.yunke.whats4b.util.YunkeUtil.getFileTag(p7);
            } else {
                v0_1 = com.yunke.whats4b.util.YunkeUtil.getFileTagAndroid11(p7);
            }
            if ((v0_1 != null) && (v0_1.size() > 0)) {
                String v0_2 = v0_1.iterator();
                while (v0_2.hasNext()) {
                    boolean v4_1 = new StringBuilder().append(((String) v0_2.next())).append("video/").append(p6).toString();
                    if (new java.io.File(v4_1).exists()) {
                        return v4_1;
                    }
                }
            }
            StringBuilder v7_1;
            if (android.os.Build$VERSION.SDK_INT < 30) {
                v7_1 = com.yunke.whats4b.util.YunkeUtil.getDuoFileTag(p7);
            } else {
                v7_1 = com.yunke.whats4b.util.YunkeUtil.getDuoFileTagAndroid11(p7);
            }
            if ((v7_1 != null) && (v7_1.size() > 0)) {
                StringBuilder v7_2 = v7_1.iterator();
                while (v7_2.hasNext()) {
                    String v0_12 = new StringBuilder().append(((String) v7_2.next())).append("video/").append(p6).toString();
                    if (new java.io.File(v0_12).exists()) {
                        return v0_12;
                    }
                }
            }
            if (android.os.Build$VERSION.SDK_INT >= 30) {
                if (!p8.startsWith("/storage/emulated/0")) {
                    if (p8.startsWith("/storage/emulated/999")) {
                        v1 = new StringBuilder().append("/storage/emulated/999/Android/data/com.tencent.mm/MicroMsg/dir32/video/").append(p6).toString();
                    }
                } else {
                    v1 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/data/com.tencent.mm/MicroMsg/dir32/video/").append(p6).toString();
                }
            }
            return v1;
        } else {
            return "";
        }
    }

    public static String getRealVoiceUrl(String p8, android.content.Context p9)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v0_1 = com.yunke.whats4b.util.WeixinMD5.stringToMD5(p8.replace("msg_", "").replace(".amr", ""));
            String v2_1 = v0_1.substring(0, 2);
            String v0_2 = v0_1.substring(2, 4);
            String v3_1 = com.yunke.whats4b.util.YunkeUtil.getFileTag(p9);
            if ((v3_1 != null) && (v3_1.size() > 0)) {
                String v3_2 = v3_1.iterator();
                while (v3_2.hasNext()) {
                    boolean v6_16 = new StringBuilder().append(((String) v3_2.next())).append("voice2/").append(v2_1).append("/").append(v0_2).append("/").append(p8).toString();
                    if (new java.io.File(v6_16).exists()) {
                        return v6_16;
                    }
                }
            }
            java.util.Iterator v9_1 = com.yunke.whats4b.util.YunkeUtil.getDuoFileTag(p9);
            if ((v9_1 != null) && (v9_1.size() > 0)) {
                java.util.Iterator v9_2 = v9_1.iterator();
                while (v9_2.hasNext()) {
                    String v3_14 = new StringBuilder().append(((String) v9_2.next())).append("voice2/").append(v2_1).append("/").append(v0_2).append("/").append(p8).toString();
                    if (new java.io.File(v3_14).exists()) {
                        return v3_14;
                    }
                }
            }
            return "";
        } else {
            return "";
        }
    }

    public static String getRealVoiceUrlAndroid11(String p8, android.content.Context p9)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v0_1 = com.yunke.whats4b.util.WeixinMD5.stringToMD5(p8.replace("msg_", "").replace(".amr", ""));
            String v2_1 = v0_1.substring(0, 2);
            String v0_2 = v0_1.substring(2, 4);
            String v3_1 = com.yunke.whats4b.util.YunkeUtil.getFileTagAndroid11(p9);
            if ((v3_1 != null) && (v3_1.size() > 0)) {
                String v3_2 = v3_1.iterator();
                while (v3_2.hasNext()) {
                    boolean v6_16 = new StringBuilder().append(((String) v3_2.next())).append("voice2/").append(v2_1).append("/").append(v0_2).append("/").append(p8).toString();
                    if (new java.io.File(v6_16).exists()) {
                        return v6_16;
                    }
                }
            }
            java.util.Iterator v9_1 = com.yunke.whats4b.util.YunkeUtil.getDuoFileTagAndroid11(p9);
            if ((v9_1 != null) && (v9_1.size() > 0)) {
                java.util.Iterator v9_2 = v9_1.iterator();
                while (v9_2.hasNext()) {
                    String v3_14 = new StringBuilder().append(((String) v9_2.next())).append("voice2/").append(v2_1).append("/").append(v0_2).append("/").append(p8).toString();
                    if (new java.io.File(v3_14).exists()) {
                        return v3_14;
                    }
                }
            }
            return "";
        } else {
            return "";
        }
    }

    public static String getSwitchStringValue(String p7, android.content.Context p8, String p9)
    {
        try {
            String v1_1 = p8.getContentResolver();
            String[] v3 = new String[1];
            v3[0] = p7;
            android.database.Cursor v0 = v1_1.query(com.yunke.whats4b.util.YunkeUtil.PHONE_MODEL, v3, 0, 0, 0);
        } catch (String v7_1) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", "YunkeUtil.getSwitchStringValue caught > ", v7_1);
            if (v0 == null) {
                return p9;
            } else {
                v0.close();
                return p9;
            }
        } catch (String v7_2) {
            if (v0 != null) {
                v0.close();
            }
            throw v7_2;
        }
        if ((v0 != null) && (v0.moveToNext())) {
            p9 = v0.getString(v0.getColumnIndex(p7));
        }
        if (v0 == null) {
            return p9;
        } else {
        }
    }

    public static long getUploadFrequence(android.content.Context p6)
    {
        if (com.yunke.whats4b.util.YunkeUtil.getConfigStringValueInt("ENABLE_FIXED_UPLOAD_PERIOD", p6, 0) != 1) {
            int v1_2 = 600000;
            String v6_1 = com.yunke.whats4b.util.YunkeUtil.getPhoneConfigInfo(p6);
            if (!android.text.TextUtils.isEmpty(v6_1)) {
                try {
                    boolean v4_1 = new org.json.JSONObject(v6_1);
                } catch (String v6_14) {
                    com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getUploadFrequence caught > ").append(v6_14.toString()).toString(), v6_14);
                    v1_2 = 60;
                    return ((long) ((v1_2 * 60) * 1000));
                }
                if (!v4_1.optString("code").equals("10000")) {
                    return ((long) ((v1_2 * 60) * 1000));
                } else {
                    String v6_7;
                    String v6_6 = new org.json.JSONObject(v4_1.optString("data"));
                    if (!v6_6.has("social_setting")) {
                        v6_7 = v6_6.optString("wechat_setting");
                    } else {
                        v6_7 = v6_6.optString("social_setting");
                    }
                    if (!android.text.TextUtils.isEmpty(v6_7)) {
                        v1_2 = new org.json.JSONObject(v6_7).optInt("interval");
                        return ((long) ((v1_2 * 60) * 1000));
                    } else {
                        com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("getUploadFrequence: invalid wechat setting. time=").append(600000).toString());
                        return ((long) 600000);
                    }
                }
            } else {
                com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("getUploadFrequence: invalid config. time=").append(600000).toString());
                return ((long) 600000);
            }
        } else {
            org.json.JSONObject v0_16 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValueLong("FIXED_UPLOAD_PERIOD_IN_MILISECOND", p6, 20000);
            com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("getUploadFrequence: enable fixed upload period. period=").append(v0_16).toString());
            return v0_16;
        }
    }

    public static String getUrlTag(String p5)
    {
        if (p5.contains("/")) {
            String v5_2 = p5.split("/");
            if ((v5_2 != null) && (v5_2.length > 0)) {
                int v1_0 = 0;
                while (v1_0 < v5_2.length) {
                    String v2 = v5_2[v1_0];
                    if ((android.text.TextUtils.isEmpty(v2)) || (v2.length() != 32)) {
                        v1_0++;
                    } else {
                        return v2;
                    }
                }
            }
        }
        return "";
    }

    public static String[] getVoiceNameAndPathByContent(String p5)
    {
        String[] v3_1 = new String[] {"", ""});
        if (!android.text.TextUtils.isEmpty(p5)) {
            try {
                if ((p5.contains("/storage/")) && (p5.contains(".amr"))) {
                    boolean v2_0 = p5.indexOf("/storage/");
                    int v1_1 = p5.indexOf(".amr");
                    if (v1_1 > v2_0) {
                        String v5_1 = p5.substring(v2_0, (v1_1 + 4));
                        v3_1[1] = v5_1;
                        if (v5_1.contains("/")) {
                            v3_1[0] = v5_1.substring((v5_1.lastIndexOf("/") + 1));
                        }
                    }
                }
            } catch (String v5_2) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getVoiceNameAndPathByContent caught > ").append(v5_2.toString()).toString(), v5_2);
            }
            return v3_1;
        } else {
            return v3_1;
        }
    }

    public static String getWhatsAppFileTag(android.content.Context p1)
    {
        return new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/media/com.whatsapp.w4b/WhatsApp Business/").toString();
    }

    public static declared_synchronized java.util.List getWhatsAppFriendList(String p15, android.content.Context p16, String p17, android.database.sqlite.SQLiteDatabase p18, java.util.HashMap p19)
    {
        Class v1 = com.yunke.whats4b.util.YunkeUtil;
        try {
            com.yunke.whats4b.util.YunkeUtil.closeDb(p18);
            int v2_0 = 0;
            java.util.ArrayList v3_1 = new java.util.ArrayList();
            android.database.Cursor v5 = 0;
            try {
                android.database.sqlite.SQLiteDatabase v4_0 = android.database.sqlite.SQLiteDatabase.openDatabase(p17, 0, 1);
                try {
                    int v14 = com.yunke.whats4b.util.YunkeUtil.getFriendsCount(p16, p15, v4_0);
                } catch (Throwable v0_1) {
                    com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getWhatsAppFriendList caught > ").append(v0_1.toString()).toString(), v0_1);
                    com.yunke.whats4b.util.YunkeUtil.closeCursor(v5);
                    com.yunke.whats4b.util.YunkeUtil.closeDb(v4_0);
                    return v3_1;
                }
                while (v2_0 < v14) {
                    if ((v2_0 + 20000) >= v14) {
                        v5 = v4_0.query("wa_contacts", 0, "is_whatsapp_user = 1", 0, 0, 0, new StringBuilder().append("_id asc limit ").append(v2_0).append(",").append((v14 - v2_0)).toString());
                    } else {
                        v5 = v4_0.query("wa_contacts", 0, "is_whatsapp_user = 1", 0, 0, 0, new StringBuilder().append("_id asc limit ").append(v2_0).append(",").append(20000).toString());
                    }
                    if (v5 != null) {
                        com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("getWhatsAppFriendList count:").append(v5.getCount()).toString());
                        if (v5.getCount() == 0) {
                            break;
                        }
                    }
                    while (v5.moveToNext()) {
                        com.yunke.whats4b.bean.WhatsAppFriend v6_26 = new com.yunke.whats4b.bean.WhatsAppFriend();
                        boolean v7_12 = v5.getString(v5.getColumnIndex("jid"));
                        String v8_0 = v5.getString(v5.getColumnIndex("number"));
                        String v9_2 = v5.getString(v5.getColumnIndex("display_name"));
                        if ((android.text.TextUtils.isEmpty(v9_2)) && (v5.getColumnIndex("wa_name") != -1)) {
                            v9_2 = v5.getString(v5.getColumnIndex("wa_name"));
                        }
                        long v10_5 = v5.getLong(v5.getColumnIndex("photo_id_timestamp"));
                        v5.getInt(v5.getColumnIndex("raw_contact_id"));
                        if (!android.text.TextUtils.isEmpty(v7_12)) {
                            if (!android.text.TextUtils.isEmpty(v8_0)) {
                                v6_26.setNumber(v8_0);
                            } else {
                                v6_26.setNumber("");
                            }
                            if (!android.text.TextUtils.isEmpty(v9_2)) {
                                v6_26.setName(v9_2);
                            } else {
                                v6_26.setName("");
                            }
                            v6_26.setUid(v7_12);
                            v6_26.setHeadTime(v10_5);
                            if ((!android.text.TextUtils.isEmpty(v6_26.getUid())) && (!v6_26.getUid().equals(p15))) {
                                if (!"status@broadcast".equals(v7_12)) {
                                    v3_1.add(v6_26);
                                } else {
                                }
                            }
                            v2_0++;
                        } else {
                        }
                    }
                }
                com.yunke.whats4b.util.YunkeUtil.closeCursor(v5);
            } catch (Throwable v0_1) {
                v4_0 = p18;
            } catch (Throwable v0_0) {
                v4_0 = p18;
                com.yunke.whats4b.util.YunkeUtil.closeCursor(v5);
                com.yunke.whats4b.util.YunkeUtil.closeDb(v4_0);
                throw v0_0;
            } catch (Throwable v0_0) {
            }
        } catch (Throwable v0_2) {
            throw v0_2;
        }
    }

    public static com.yunke.whats4b.bean.WhatsAppLoginUser getWhatsAppLoginUserByPath(String p12, android.content.Context p13)
    {
        int v1_1 = 0;
        if (!android.text.TextUtils.isEmpty(p12)) {
            try {
                org.w3c.dom.NodeList v0_8 = javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder();
                String v2_6 = new java.io.File(new StringBuilder().append(p12).append("com.whatsapp.w4b_preferences_light.xml").toString());
            } catch (String v12_4) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getWhatsAppLoginUserByPath caught > ").append(v12_4.toString()).toString(), v12_4);
                int v3_7 = v1_1;
                return v3_7;
            }
            if (v2_6.exists()) {
                v3_7 = new com.yunke.whats4b.bean.WhatsAppLoginUser();
                try {
                    org.w3c.dom.NodeList v0_6 = v0_8.parse(v2_6).getDocumentElement().getChildNodes();
                    int v1_0 = 0;
                } catch (String v12_4) {
                    v1_1 = v3_7;
                }
                while (v1_0 < v0_6.getLength()) {
                    String v2_0 = v0_6.item(v1_0);
                    if ((v2_0 instanceof org.w3c.dom.Element)) {
                        String v2_1 = ((org.w3c.dom.Element) v2_0);
                        if ((v2_1.getAttribute("name") == null) || (!"push_name".equals(v2_1.getAttribute("name")))) {
                            if ((v2_1.getAttribute("name") == null) || (!"registration_jid".equals(v2_1.getAttribute("name")))) {
                                if ((v2_1.getAttribute("name") == null) || (!"ph".equals(v2_1.getAttribute("name")))) {
                                    if ((v2_1.getAttribute("name") == null) || (!"registration_sibling_app_phone_number".equals(v2_1.getAttribute("name")))) {
                                        if ((v2_1.getAttribute("name") != null) && ("saved_user_before_logout".equals(v2_1.getAttribute("name")))) {
                                            String v2_2 = v2_1.getTextContent();
                                            if (!android.text.TextUtils.isEmpty(v2_2)) {
                                                v3_7.setBindPhone(v2_2);
                                            }
                                        }
                                    } else {
                                        String v2_3 = v2_1.getTextContent();
                                        if (!android.text.TextUtils.isEmpty(v2_3)) {
                                            v3_7.setBindPhone(v2_3);
                                        }
                                    }
                                } else {
                                    String v2_4 = v2_1.getTextContent();
                                    if (!android.text.TextUtils.isEmpty(v2_4)) {
                                        v3_7.setBindPhone(v2_4);
                                    }
                                }
                            } else {
                                String v2_5 = v2_1.getTextContent();
                                if (!android.text.TextUtils.isEmpty(v2_5)) {
                                    if ((!v2_5.startsWith("\\+86")) || (v2_5.length() <= 11)) {
                                        if ((!v2_5.startsWith("+86")) || (v2_5.length() <= 11)) {
                                            if ((v2_5.startsWith("86")) && (v2_5.length() > 11)) {
                                                v2_5 = v2_5.replaceFirst("86", "");
                                            }
                                        } else {
                                            v2_5 = v2_5.replace("\\+86", "").replace("+86", "");
                                        }
                                    } else {
                                        v2_5 = v2_5.replace("\\+86", "").replace("+86", "");
                                    }
                                    v3_7.setUid(new StringBuilder().append(v2_5).append("@s.whatsapp.net").toString());
                                }
                            }
                        } else {
                            String v2_12 = v2_1.getTextContent();
                            if (!android.text.TextUtils.isEmpty(v2_12)) {
                                v3_7.setName(v2_12);
                            }
                        }
                    }
                    v1_0++;
                }
                String v12_5 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserNameByPath(p12);
                if (!android.text.TextUtils.isEmpty(v12_5)) {
                    v3_7.setName(v12_5);
                }
                if ((android.text.TextUtils.isEmpty(v3_7.getUid())) && (!android.text.TextUtils.isEmpty(v3_7.getBindPhone()))) {
                    String v12_10 = v3_7.getBindPhone();
                    if ((!v12_10.startsWith("\\+86")) || (v12_10.length() <= 11)) {
                        if ((!v12_10.startsWith("+86")) || (v12_10.length() <= 11)) {
                            if ((v12_10.startsWith("86")) && (v12_10.length() > 11)) {
                                v12_10 = v12_10.replaceFirst("86", "");
                            }
                        } else {
                            v12_10 = v12_10.replace("\\+86", "").replace("+86", "");
                        }
                    } else {
                        v12_10 = v12_10.replace("\\+86", "").replace("+86", "");
                    }
                    v3_7.setUid(new StringBuilder().append(v12_10).append("@s.whatsapp.net").toString());
                }
                if ((!android.text.TextUtils.isEmpty(v3_7.getName())) || (android.text.TextUtils.isEmpty(v3_7.getUid()))) {
                    return v3_7;
                } else {
                    v3_7.setName(v3_7.getUid());
                    return v3_7;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static String getWhatsAppLoginUserNameByPath(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            try {
                int v1_6 = javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder();
                String v3_0 = new java.io.File(new StringBuilder().append(p6).append("startup_prefs.xml").toString());
            } catch (org.w3c.dom.NodeList v6_8) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getWhatsAppLoginUserNameByPath caught > ").append(v6_8.toString()).toString(), v6_8);
                return "";
            }
            if (v3_0.exists()) {
                org.w3c.dom.NodeList v6_7 = v1_6.parse(v3_0).getDocumentElement().getChildNodes();
                int v1_1 = 0;
                while (v1_1 < v6_7.getLength()) {
                    String v3_2 = v6_7.item(v1_1);
                    if ((v3_2 instanceof org.w3c.dom.Element)) {
                        String v3_3 = ((org.w3c.dom.Element) v3_2);
                        if ((v3_3.getAttribute("name") != null) && ("push_name".equals(v3_3.getAttribute("name")))) {
                            String v3_4 = v3_3.getTextContent();
                            if (!android.text.TextUtils.isEmpty(v3_4)) {
                                return v3_4;
                            }
                        }
                    }
                    v1_1++;
                }
                return "";
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public static declared_synchronized java.util.List getWhatsAppMessageList1(String p41, android.content.Context p42, String p43, android.database.sqlite.SQLiteDatabase p44, boolean p45)
    {
        try {
            String v13_16 = new java.util.ArrayList();
            String v12_8 = new java.util.ArrayList();
            int v10_20 = new java.util.ArrayList();
            long v11_41 = new java.util.ArrayList();
            int v9_1 = new java.util.ArrayList();
            String v8_0 = com.yunke.whats4b.database.DBManager.getInstance(p42);
            String v7_0 = new java.util.HashMap();
            String v6_12 = new java.util.HashMap();
            String v5_29 = new java.util.HashMap();
            com.yunke.whats4b.util.YunkeUtil.closeDb(p44);
            String v3_0 = 0;
            try {
                String v2_24 = android.database.sqlite.SQLiteDatabase.openDatabase(p43, 0, 1);
                String v45_4 = v5_29;
                try {
                    try {
                        String v3_15 = v8_0.queryWhatsAppMessageTime(p41);
                        String v18_0 = v13_16;
                        try {
                            String v19 = v9_1;
                            String v13_25 = v10_20;
                            v9_1 = System.currentTimeMillis();
                            try {
                                String v43_2 = v13_25;
                                try {
                                    String v13_9;
                                    StringBuilder vtmp17 = new StringBuilder().append("test lastTime:").append(v3_15).append(":").append(v9_1).append(":");
                                    int v20_0 = v11_41;
                                } catch (Throwable v0_1) {
                                    String v21_0 = v43_2;
                                    String v27_0 = v2_24;
                                    java.util.ArrayList v34_0 = v8_0;
                                    v7_0 = v11_41;
                                    String v43_1 = v12_8;
                                    v8_0 = v18_0;
                                    String v40 = v19;
                                    android.database.Cursor v28_1 = 0;
                                    com.yunke.whats4b.bean.WhatsAppPicture v1_11 = v0_1;
                                    v3_0 = v28_1;
                                    try {
                                        com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getWhatsAppMessageList caught > ").append(v1_11.toString()).toString(), v1_11);
                                        try {
                                            com.yunke.whats4b.util.YunkeUtil.closeCursor(v3_0);
                                        } catch (Throwable v0_30) {
                                            com.yunke.whats4b.bean.WhatsAppPicture v1_7 = v43_1;
                                            String v4_0 = v21_0;
                                            String v2_1 = v34_0;
                                            String v5_0 = v40;
                                            String v3_9 = v0_30;
                                            com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("getWhatsAppMessageList caught > ").append(v3_9.toString()).toString(), v3_9);
                                            com.yunke.whats4b.util.YunkeUtil.closeDb(v27_0);
                                            v2_1.updateWhatsAppVoiceBatch(v1_7);
                                            v2_1.updateWhatsAppPictureBatch(v4_0);
                                            v2_1.updateWhatsAppVideoBatch(v7_0);
                                            v2_1.updateWhatsAppFileBatch(v5_0);
                                            return v8_0;
                                        } catch (Throwable v0_31) {
                                            v1_7 = v43_1;
                                            v4_0 = v21_0;
                                            v2_1 = v34_0;
                                            v5_0 = v40;
                                            String v3_10 = v0_31;
                                            com.yunke.whats4b.util.YunkeUtil.closeDb(v27_0);
                                            v2_1.updateWhatsAppVoiceBatch(v1_7);
                                            v2_1.updateWhatsAppPictureBatch(v4_0);
                                            v2_1.updateWhatsAppVideoBatch(v7_0);
                                            v2_1.updateWhatsAppFileBatch(v5_0);
                                            throw v3_10;
                                        }
                                        com.yunke.whats4b.util.YunkeUtil.closeDb(v27_0);
                                        v2_1 = v34_0;
                                        v2_1.updateWhatsAppVoiceBatch(v43_1);
                                        v2_1.updateWhatsAppPictureBatch(v21_0);
                                        v2_1.updateWhatsAppVideoBatch(v7_0);
                                        v5_0 = v40;
                                    } catch (Throwable v0_29) {
                                        v1_7 = v43_1;
                                        v4_0 = v21_0;
                                        v2_1 = v34_0;
                                        v5_0 = v40;
                                        String v6_0 = v0_29;
                                        try {
                                            com.yunke.whats4b.util.YunkeUtil.closeCursor(v3_0);
                                            throw v6_0;
                                        } catch (Throwable v0_30) {
                                        }
                                    }
                                } catch (Throwable v0_14) {
                                    String v21_1 = v43_2;
                                    v27_0 = v2_24;
                                    v34_0 = v8_0;
                                    v7_0 = v11_41;
                                    v8_0 = v18_0;
                                    android.database.Cursor v28_0 = 0;
                                    v6_0 = v0_14;
                                    v1_7 = v12_8;
                                    v5_0 = v19;
                                    v4_0 = v21_1;
                                    v3_0 = v28_0;
                                    v2_1 = v34_0;
                                }
                                if (v3_15 <= v9_1) {
                                    v13_9 = 0;
                                } else {
                                    v13_9 = 1;
                                }
                                try {
                                    com.yunke.util.YunkeLog.v("YunkeUtil", vtmp17.append(v13_9).toString());
                                } catch (Throwable v0_1) {
                                    v21_0 = v43_2;
                                    v27_0 = v2_24;
                                    v34_0 = v8_0;
                                    v43_1 = v12_8;
                                    v8_0 = v18_0;
                                    v40 = v19;
                                    v7_0 = v20_0;
                                } catch (Throwable v0_14) {
                                    v21_1 = v43_2;
                                    v27_0 = v2_24;
                                    v34_0 = v8_0;
                                    v8_0 = v18_0;
                                    v7_0 = v20_0;
                                }
                                if ((v3_15 / 1000) <= (v9_1 / 1000)) {
                                    String v13_13 = v12_8;
                                    long v11_22 = (v9_1 - 604800000);
                                    if (v3_15 < v11_22) {
                                        try {
                                            com.yunke.util.YunkeLog.v("YunkeUtil", "change lastTime to one week");
                                            v8_0.updateWhatsAppMessageTime(p41, v11_22);
                                            v3_15 = v11_22;
                                        } catch (Throwable v0_38) {
                                            v21_0 = v43_2;
                                            v1_11 = v0_38;
                                            v27_0 = v2_24;
                                            v34_0 = v8_0;
                                            v43_1 = v13_13;
                                            v8_0 = v18_0;
                                            v40 = v19;
                                            v7_0 = v20_0;
                                            v3_0 = 0;
                                        } catch (Throwable v0_37) {
                                            v4_0 = v43_2;
                                            v6_0 = v0_37;
                                            v27_0 = v2_24;
                                            v2_1 = v8_0;
                                            v1_7 = v13_13;
                                            v8_0 = v18_0;
                                            v5_0 = v19;
                                            v7_0 = v20_0;
                                            v3_0 = 0;
                                        }
                                        try {
                                            com.yunke.whats4b.bean.WhatsAppPicture v1_81 = v2_24.rawQuery("select * from chat", 0);
                                            try {
                                                if (v1_81 != null) {
                                                    while (v1_81.moveToNext()) {
                                                        v7_0.put(Integer.valueOf(v1_81.getInt(v1_81.getColumnIndex("_id"))), Integer.valueOf(v1_81.getInt(v1_81.getColumnIndex("jid_row_id"))));
                                                    }
                                                }
                                                try {
                                                    com.yunke.whats4b.util.YunkeUtil.closeCursor(v1_81);
                                                    v1_81 = v2_24.rawQuery("select * from jid_map", 0);
                                                } catch (Throwable v0_41) {
                                                    v21_0 = v43_2;
                                                    v27_0 = v2_24;
                                                    v34_0 = v8_0;
                                                    v43_1 = v13_13;
                                                    v8_0 = v18_0;
                                                    v40 = v19;
                                                    v7_0 = v20_0;
                                                    v3_0 = v1_81;
                                                    v1_11 = v0_41;
                                                } catch (Throwable v0_40) {
                                                    v21_0 = v43_2;
                                                    v27_0 = v2_24;
                                                    v34_0 = v8_0;
                                                    v8_0 = v18_0;
                                                    v7_0 = v20_0;
                                                    v6_0 = v0_40;
                                                    v3_0 = v1_81;
                                                    v1_7 = v13_13;
                                                    v5_0 = v19;
                                                    v4_0 = v21_0;
                                                }
                                                if (v1_81 != null) {
                                                    while (v1_81.moveToNext()) {
                                                        String v12_6 = v45_4;
                                                        v12_6.put(Integer.valueOf(v1_81.getInt(v1_81.getColumnIndex("lid_row_id"))), Integer.valueOf(v1_81.getInt(v1_81.getColumnIndex("jid_row_id"))));
                                                        v45_4 = v12_6;
                                                    }
                                                }
                                                String v12_5 = v45_4;
                                                com.yunke.whats4b.util.YunkeUtil.closeCursor(v1_81);
                                                v1_81 = v2_24.rawQuery("select * from jid", 0);
                                                if (v1_81 != null) {
                                                    while (v1_81.moveToNext()) {
                                                        v6_12.put(Integer.valueOf(v1_81.getInt(v1_81.getColumnIndex("_id"))), v1_81.getString(v1_81.getColumnIndex("raw_string")));
                                                    }
                                                }
                                                try {
                                                    com.yunke.whats4b.util.YunkeUtil.closeCursor(v1_81);
                                                    String v3_17 = (v3_15 - 86400000);
                                                    String v45_5 = v1_81;
                                                    try {
                                                        com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("getWhatsAppMessageList1 lastTime is ").append(v3_17).toString());
                                                        long v11_10 = v2_24.rawQuery(new StringBuilder().append("select * from message where timestamp > ").append(v3_17).append(" and timestamp <= ").append(v9_1).append(" order by timestamp asc limit 0,").append(3000).toString(), 0);
                                                    } catch (Throwable v0_41) {
                                                        v21_0 = v43_2;
                                                        v27_0 = v2_24;
                                                        v34_0 = v8_0;
                                                        v43_1 = v13_13;
                                                        v8_0 = v18_0;
                                                        v40 = v19;
                                                        v7_0 = v20_0;
                                                        v3_0 = v45_5;
                                                    } catch (Throwable v0_43) {
                                                        v21_0 = v43_2;
                                                        v27_0 = v2_24;
                                                        v34_0 = v8_0;
                                                        v8_0 = v18_0;
                                                        v7_0 = v20_0;
                                                        v3_0 = v45_5;
                                                        v6_0 = v0_43;
                                                    }
                                                    if (v11_10 != 0) {
                                                        String v5_38 = v43_2;
                                                        com.yunke.whats4b.bean.WhatsAppPicture v1_95 = v19;
                                                        String v4_16 = v20_0;
                                                        try {
                                                            try {
                                                                int v20_1 = v4_16;
                                                                try {
                                                                    v21_0 = v5_38;
                                                                    try {
                                                                        com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("getWhatsAppMessageList1 count is ").append(v11_10.getCount()).toString());
                                                                        com.yunke.whats4b.bean.WhatsAppPicture v1_72 = "";
                                                                        try {
                                                                            while (v11_10.moveToNext()) {
                                                                                String v4_32;
                                                                                String v5_42 = new com.yunke.whats4b.bean.WhatsAppMessage();
                                                                                com.yunke.whats4b.bean.WhatsAppPicture v1_100 = v11_10.getInt(v11_10.getColumnIndex("_id"));
                                                                                String v3_26 = v11_10.getInt(v11_10.getColumnIndex("chat_row_id"));
                                                                                if (v7_0.get(Integer.valueOf(v3_26)) == null) {
                                                                                    v4_32 = "";
                                                                                    String v3_41 = v11_10.getString(v11_10.getColumnIndex("key_id"));
                                                                                    java.util.ArrayList v22 = v7_0;
                                                                                    v7_0 = v11_10.getInt(v11_10.getColumnIndex("from_me"));
                                                                                    String v23_2 = v8_0;
                                                                                    v8_0 = v11_10.getInt(v11_10.getColumnIndex("status"));
                                                                                    java.util.HashMap v24 = v12_5;
                                                                                    String v12_11 = v11_10.getString(v11_10.getColumnIndex("text_data"));
                                                                                    v43_1 = v13_13;
                                                                                    int v33;
                                                                                    long v29_0;
                                                                                    android.database.Cursor v17_0;
                                                                                    String v13_19 = v11_10.getString(v11_10.getColumnIndex("timestamp"));
                                                                                    long v25_3 = v6_12;
                                                                                    String v6_16 = v11_10.getString(v11_10.getColumnIndex("participant_hash"));
                                                                                    java.util.ArrayList v14_8 = v11_10.getInt(v11_10.getColumnIndex("recipient_count"));
                                                                                    String v45_6 = v6_16;
                                                                                    String v6_21 = String.valueOf(v11_10.getInt(v11_10.getColumnIndex("message_type")));
                                                                                    String v27_1 = v14_8;
                                                                                    java.util.ArrayList v14_12 = v11_10.getInt(v11_10.getColumnIndex("sender_jid_row_id"));
                                                                                    if (!android.text.TextUtils.isEmpty(v4_32)) {
                                                                                        if (Long.parseLong(v13_19) <= v9_1) {
                                                                                            if (android.text.TextUtils.isEmpty(v3_41)) {
                                                                                                v29_0 = v9_1;
                                                                                                v5_42.setKeyId("");
                                                                                                int v32;
                                                                                                int v9_22;
                                                                                                android.database.Cursor v31;
                                                                                                v5_42.setKey_from_me(v7_0);
                                                                                                v5_42.setStatus(v8_0);
                                                                                                try {
                                                                                                    if ((android.text.TextUtils.isEmpty(v6_21)) || (!"5".equals(v6_21))) {
                                                                                                        v31 = v11_10;
                                                                                                        v32 = v13_19;
                                                                                                        if ((android.text.TextUtils.isEmpty(v6_21)) || (!"90".equals(v6_21))) {
                                                                                                            if (android.text.TextUtils.isEmpty(v12_11)) {
                                                                                                                v5_42.setData("");
                                                                                                                v9_22 = 0;
                                                                                                                if ((android.text.TextUtils.isEmpty(v6_21)) || ((!"0".equals(v6_21)) || (!android.text.TextUtils.isEmpty(v12_11)))) {
                                                                                                                    v5_42.setComment(0);
                                                                                                                    if ((v27_1 > null) && (!android.text.TextUtils.isEmpty(v45_6))) {
                                                                                                                        v5_42.setComment(1);
                                                                                                                    }
                                                                                                                    String v8_48 = v2_24.rawQuery(new StringBuilder().append("select * from message_quoted where key_id = \'").append(v3_41).append("\' or message_row_id = ").append(v1_100).toString(), 0);
                                                                                                                    if ((v8_48 != null) && (v8_48.moveToNext())) {
                                                                                                                        int v10_32 = v8_48.getString(v8_48.getColumnIndex("key_id"));
                                                                                                                        if ((!android.text.TextUtils.isEmpty(v10_32)) && (!android.text.TextUtils.isEmpty(v3_41))) {
                                                                                                                            if (!v10_32.equals(v3_41)) {
                                                                                                                                v5_42.setQuotedId(v10_32);
                                                                                                                            } else {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (v8_48 != null) {
                                                                                                                        v8_48.close();
                                                                                                                    }
                                                                                                                    com.yunke.whats4b.bean.WhatsAppPicture v1_104 = v2_24.rawQuery(new StringBuilder().append("select * from message_media where message_row_id = ").append(v1_100).toString(), 0);
                                                                                                                    String v8_50 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppFileTag(p42);
                                                                                                                    if ((v1_104 != null) && (v1_104.getCount() > 0)) {
                                                                                                                        while (v1_104.moveToNext()) {
                                                                                                                            int v10_7 = v1_104.getString(v1_104.getColumnIndex("media_name"));
                                                                                                                            long v11_9 = v1_104.getString(v1_104.getColumnIndex("file_path"));
                                                                                                                            String v13_12 = v1_104.getString(v1_104.getColumnIndex("enc_file_hash"));
                                                                                                                            if (android.text.TextUtils.isEmpty(v10_7)) {
                                                                                                                                v5_42.setMedia_name("");
                                                                                                                            } else {
                                                                                                                                v5_42.setMedia_name(v10_7);
                                                                                                                            }
                                                                                                                            if (android.text.TextUtils.isEmpty(v11_9)) {
                                                                                                                                if (android.text.TextUtils.isEmpty(v13_12)) {
                                                                                                                                    v5_42.setMedia_url("");
                                                                                                                                } else {
                                                                                                                                    v5_42.setMedia_url(v13_12);
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                v5_42.setMedia_url(new StringBuilder().append(v8_50).append(v11_9).toString());
                                                                                                                            }
                                                                                                                            v1_11 = Throwable v0_27;
                                                                                                                            v27_0 = v2_24;
                                                                                                                            v8_0 = v18_0;
                                                                                                                            v40 = v19;
                                                                                                                            v7_0 = v20_1;
                                                                                                                            v34_0 = v23_2;
                                                                                                                            v3_0 = v31;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if ((android.text.TextUtils.isEmpty(v6_21)) || ((!"7".equals(v6_21)) || (android.text.TextUtils.isEmpty(v12_11)))) {
                                                                                                                        v5_42.setTip(0);
                                                                                                                        if (android.text.TextUtils.isEmpty(v4_32)) {
                                                                                                                            v27_0 = v2_24;
                                                                                                                            v8_0 = v18_0;
                                                                                                                            v40 = v19;
                                                                                                                            v7_0 = v20_1;
                                                                                                                            v34_0 = v23_2;
                                                                                                                            v33 = v25_3;
                                                                                                                            v17_0 = v31;
                                                                                                                            v18_0 = v32;
                                                                                                                            v32 = 1;
                                                                                                                            v5_42.setFriendUid("");
                                                                                                                            v13_13 = v43_1;
                                                                                                                            v20_1 = v7_0;
                                                                                                                            v11_10 = v17_0;
                                                                                                                            v1_72 = v18_0;
                                                                                                                            v7_0 = v22;
                                                                                                                            v12_5 = v24;
                                                                                                                            v2_24 = v27_0;
                                                                                                                            v9_1 = v29_0;
                                                                                                                            v6_12 = v33;
                                                                                                                            v19 = v40;
                                                                                                                            v18_0 = v8_0;
                                                                                                                            v8_0 = v34_0;
                                                                                                                        } else {
                                                                                                                            if (!"-1".equals(v4_32)) {
                                                                                                                                if (!v4_32.endsWith("@temp")) {
                                                                                                                                    String v4_36;
                                                                                                                                    String v7_9;
                                                                                                                                    String v13_26;
                                                                                                                                    v5_42.setFriendUid(v4_32);
                                                                                                                                    if (!v4_32.endsWith("@g.us")) {
                                                                                                                                        v4_36 = 1;
                                                                                                                                        v13_26 = p41;
                                                                                                                                        v7_9 = v25_3;
                                                                                                                                        v5_42.setChatRoomTalker("");
                                                                                                                                    } else {
                                                                                                                                        v4_36 = 1;
                                                                                                                                        if (v7_0 != 1) {
                                                                                                                                            v13_26 = p41;
                                                                                                                                            v7_9 = v25_3;
                                                                                                                                            if (v7_9.get(Integer.valueOf(v14_12)) == null) {
                                                                                                                                                v5_42.setChatRoomTalker("");
                                                                                                                                            } else {
                                                                                                                                                v5_42.setChatRoomTalker(((String) v7_9.get(Integer.valueOf(v14_12))));
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            v13_26 = p41;
                                                                                                                                            v5_42.setChatRoomTalker(p41);
                                                                                                                                            v7_9 = v25_3;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    java.util.ArrayList v14_13;
                                                                                                                                    if (android.text.TextUtils.isEmpty(v32)) {
                                                                                                                                        v14_13 = v32;
                                                                                                                                        v5_42.setTimestamp("");
                                                                                                                                    } else {
                                                                                                                                        v14_13 = v32;
                                                                                                                                        v5_42.setTimestamp(v14_13);
                                                                                                                                    }
                                                                                                                                    if (android.text.TextUtils.isEmpty("")) {
                                                                                                                                        v5_42.setMedia_mine_type("");
                                                                                                                                    } else {
                                                                                                                                        v5_42.setMedia_mine_type("");
                                                                                                                                    }
                                                                                                                                    if (android.text.TextUtils.isEmpty(v6_21)) {
                                                                                                                                        v5_42.setMedia_wa_type("");
                                                                                                                                    } else {
                                                                                                                                        v5_42.setMedia_wa_type(v6_21);
                                                                                                                                    }
                                                                                                                                    v5_42.setMedia_size(0);
                                                                                                                                    if (android.text.TextUtils.isEmpty("")) {
                                                                                                                                        v5_42.setMedia_caption("");
                                                                                                                                    } else {
                                                                                                                                        v5_42.setMedia_caption("");
                                                                                                                                    }
                                                                                                                                    java.util.ArrayList v37;
                                                                                                                                    com.yunke.whats4b.bean.WhatsAppPicture v1_5;
                                                                                                                                    v5_42.setMedia_duration(v9_22);
                                                                                                                                    v5_42.setTimezone(java.util.TimeZone.getDefault().getID());
                                                                                                                                    if (android.text.TextUtils.isEmpty(v5_42.getMedia_wa_type())) {
                                                                                                                                        v27_0 = v2_24;
                                                                                                                                        v32 = v4_36;
                                                                                                                                        v33 = v7_9;
                                                                                                                                        v37 = v18_0;
                                                                                                                                        v40 = v19;
                                                                                                                                        v7_0 = v20_1;
                                                                                                                                        v34_0 = v23_2;
                                                                                                                                        v17_0 = v31;
                                                                                                                                        v18_0 = v14_13;
                                                                                                                                        v1_5 = v5_42;
                                                                                                                                        v8_0 = v37;
                                                                                                                                    } else {
                                                                                                                                        try {
                                                                                                                                            int v35;
                                                                                                                                            java.util.ArrayList v14_1;
                                                                                                                                            if (!"2".equals(v5_42.getMedia_wa_type())) {
                                                                                                                                                v27_0 = v2_24;
                                                                                                                                                v32 = v4_36;
                                                                                                                                                String v45_0 = v5_42;
                                                                                                                                                v33 = v7_9;
                                                                                                                                                int v16_0 = v14_13;
                                                                                                                                                v35 = v20_1;
                                                                                                                                                v34_0 = v23_2;
                                                                                                                                                v17_0 = v31;
                                                                                                                                                v14_1 = v43_1;
                                                                                                                                                try {
                                                                                                                                                    java.util.ArrayList v38;
                                                                                                                                                    String v13_0;
                                                                                                                                                    if (!"1".equals(v45_0.getMedia_wa_type())) {
                                                                                                                                                        v43_1 = v14_1;
                                                                                                                                                        v38 = v16_0;
                                                                                                                                                        v37 = v18_0;
                                                                                                                                                        v13_0 = v21_0;
                                                                                                                                                        try {
                                                                                                                                                            if ("3".equals(v45_0.getMedia_wa_type())) {
                                                                                                                                                                v40 = v19;
                                                                                                                                                                try {
                                                                                                                                                                    long v11_2 = new com.yunke.whats4b.bean.WhatsAppVideo;
                                                                                                                                                                    v21_0 = v13_0;
                                                                                                                                                                    java.util.ArrayList v14_5 = v11_2;
                                                                                                                                                                    v18_0 = v38;
                                                                                                                                                                    try {
                                                                                                                                                                        v11_2(p41, v45_0.getMedia_name(), v45_0.getKeyId(), v45_0.getFriendUid(), String.valueOf(v45_0.getKey_from_me()), v45_0.getTimestamp(), "", v45_0.getMedia_url(), v45_0.getMedia_duration(), ((long) v45_0.getMedia_size()), "0");
                                                                                                                                                                        v7_0 = v35;
                                                                                                                                                                        try {
                                                                                                                                                                            v7_0.add(v14_5);
                                                                                                                                                                            v1_5 = v45_0;
                                                                                                                                                                        } catch (Throwable v0_5) {
                                                                                                                                                                        } catch (Throwable v0_13) {
                                                                                                                                                                            v1_7 = v43_1;
                                                                                                                                                                            v6_0 = v0_13;
                                                                                                                                                                            v3_0 = v17_0;
                                                                                                                                                                            v4_0 = v21_0;
                                                                                                                                                                            v2_1 = v34_0;
                                                                                                                                                                            v8_0 = v37;
                                                                                                                                                                            v5_0 = v40;
                                                                                                                                                                        }
                                                                                                                                                                    } catch (Throwable v0_5) {
                                                                                                                                                                        v7_0 = v35;
                                                                                                                                                                    } catch (Throwable v0_13) {
                                                                                                                                                                        v7_0 = v35;
                                                                                                                                                                    }
                                                                                                                                                                } catch (Throwable v0_5) {
                                                                                                                                                                    v21_0 = v14_5;
                                                                                                                                                                } catch (Throwable v0_12) {
                                                                                                                                                                    v7_0 = v35;
                                                                                                                                                                    v1_7 = v43_1;
                                                                                                                                                                    v6_0 = v0_12;
                                                                                                                                                                    v4_0 = v14_5;
                                                                                                                                                                    v3_0 = v17_0;
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                try {
                                                                                                                                                                    if (!"13".equals(v45_0.getMedia_wa_type())) {
                                                                                                                                                                        try {
                                                                                                                                                                            long v11_0;
                                                                                                                                                                            if (!"9".equals(v45_0.getMedia_wa_type())) {
                                                                                                                                                                                v11_0 = v19;
                                                                                                                                                                                try {
                                                                                                                                                                                    java.util.ArrayList v14_3;
                                                                                                                                                                                    if (!"20".equals(v45_0.getMedia_wa_type())) {
                                                                                                                                                                                        v40 = v11_0;
                                                                                                                                                                                        v14_3 = v13_0;
                                                                                                                                                                                        if ("0".equals(v45_0.getMedia_wa_type())) {
                                                                                                                                                                                            String v13_1 = v38;
                                                                                                                                                                                            com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("txt time:").append(v13_1).append(" data:").append(v45_0.getData()).toString());
                                                                                                                                                                                            v1_5 = v45_0;
                                                                                                                                                                                            v18_0 = v13_1;
                                                                                                                                                                                            v21_0 = v14_3;
                                                                                                                                                                                            v7_0 = v35;
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        String v12_0;
                                                                                                                                                                                        if (!android.text.TextUtils.isEmpty(v45_0.getMedia_name())) {
                                                                                                                                                                                            v12_0 = v45_0;
                                                                                                                                                                                        } else {
                                                                                                                                                                                            v12_0 = v45_0;
                                                                                                                                                                                            v12_0.setMedia_name(new StringBuilder().append(p41).append("_").append(v45_0.getKeyId()).append(".webp").toString());
                                                                                                                                                                                        }
                                                                                                                                                                                        int v10_0 = new com.yunke.whats4b.bean.WhatsAppPicture;
                                                                                                                                                                                        com.yunke.whats4b.bean.WhatsAppPicture v39 = v10_0;
                                                                                                                                                                                        v40 = v11_0;
                                                                                                                                                                                        v45_0 = v12_0;
                                                                                                                                                                                        v11_0 = ((long) v12_0.getMedia_size());
                                                                                                                                                                                        v14_3 = v13_0;
                                                                                                                                                                                        v13_0 = "0";
                                                                                                                                                                                        v10_0(p41, v12_0.getMedia_name(), v12_0.getKeyId(), v12_0.getFriendUid(), String.valueOf(v12_0.getKey_from_me()), v12_0.getTimestamp(), v12_0.getMedia_url(), 0, 0, v11_0, "0");
                                                                                                                                                                                        v14_3.add(v39);
                                                                                                                                                                                    }
                                                                                                                                                                                    v1_5 = v45_0;
                                                                                                                                                                                    v21_0 = v14_3;
                                                                                                                                                                                    v7_0 = v35;
                                                                                                                                                                                    v8_0 = v37;
                                                                                                                                                                                    v18_0 = v38;
                                                                                                                                                                                    v8_0.add(v1_5);
                                                                                                                                                                                } catch (Throwable v0_7) {
                                                                                                                                                                                    v40 = v11_0;
                                                                                                                                                                                    v1_11 = v0_7;
                                                                                                                                                                                    v21_0 = v13_0;
                                                                                                                                                                                } catch (Throwable v0_9) {
                                                                                                                                                                                    v1_11 = v0_9;
                                                                                                                                                                                    v21_0 = v14_3;
                                                                                                                                                                                } catch (Throwable v0_8) {
                                                                                                                                                                                    v1_7 = v43_1;
                                                                                                                                                                                    v6_0 = v0_8;
                                                                                                                                                                                    v4_0 = v14_3;
                                                                                                                                                                                    v3_0 = v17_0;
                                                                                                                                                                                    v2_1 = v34_0;
                                                                                                                                                                                    v7_0 = v35;
                                                                                                                                                                                }
                                                                                                                                                                            } else {
                                                                                                                                                                                String v12_1 = new com.yunke.whats4b.bean.WhatsAppFile;
                                                                                                                                                                                v12_1(p41, v45_0.getMedia_name(), v45_0.getKeyId(), v45_0.getFriendUid(), String.valueOf(v45_0.getKey_from_me()), v45_0.getTimestamp(), v45_0.getMedia_url(), ((long) v45_0.getMedia_size()), "0");
                                                                                                                                                                                v11_0 = v19;
                                                                                                                                                                                v11_0.add(v12_1);
                                                                                                                                                                                v1_5 = v45_0;
                                                                                                                                                                                v40 = v11_0;
                                                                                                                                                                                v21_0 = v13_0;
                                                                                                                                                                            }
                                                                                                                                                                        } catch (Throwable v0_11) {
                                                                                                                                                                            v1_11 = v0_11;
                                                                                                                                                                            v40 = v11_0;
                                                                                                                                                                        } catch (Throwable v0_10) {
                                                                                                                                                                            v1_7 = v43_1;
                                                                                                                                                                            v6_0 = v0_10;
                                                                                                                                                                            v5_0 = v11_0;
                                                                                                                                                                            v4_0 = v13_0;
                                                                                                                                                                            v3_0 = v17_0;
                                                                                                                                                                            v2_1 = v34_0;
                                                                                                                                                                            v7_0 = v35;
                                                                                                                                                                            v8_0 = v37;
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                    }
                                                                                                                                                                    v3_0 = v17_0;
                                                                                                                                                                    v7_0 = v35;
                                                                                                                                                                    v8_0 = v37;
                                                                                                                                                                } catch (Throwable v0_7) {
                                                                                                                                                                    v40 = v19;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            v1_11 = v0_5;
                                                                                                                                                            v3_0 = v17_0;
                                                                                                                                                        } catch (Throwable v0_5) {
                                                                                                                                                            v21_0 = v13_0;
                                                                                                                                                            v40 = v19;
                                                                                                                                                        } catch (Throwable v0_4) {
                                                                                                                                                            v7_0 = v35;
                                                                                                                                                            v1_7 = v43_1;
                                                                                                                                                            v6_0 = v0_4;
                                                                                                                                                            v4_0 = v13_0;
                                                                                                                                                            v3_0 = v17_0;
                                                                                                                                                            v5_0 = v19;
                                                                                                                                                            v2_1 = v34_0;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        try {
                                                                                                                                                            long v11_4;
                                                                                                                                                            String v13_5;
                                                                                                                                                            if (!android.text.TextUtils.isEmpty(v45_0.getMedia_name())) {
                                                                                                                                                                v13_5 = p41;
                                                                                                                                                                v11_4 = v45_0;
                                                                                                                                                            } else {
                                                                                                                                                                v13_5 = p41;
                                                                                                                                                                v11_4 = v45_0;
                                                                                                                                                                v11_4.setMedia_name(new StringBuilder().append(p41).append("_").append(v45_0.getKeyId()).append(".jpg").toString());
                                                                                                                                                            }
                                                                                                                                                            String v12_2 = new com.yunke.whats4b.bean.WhatsAppPicture;
                                                                                                                                                            String v45_1 = v11_4;
                                                                                                                                                            com.yunke.whats4b.bean.WhatsAppPicture v36 = v12_2;
                                                                                                                                                            v43_1 = v14_1;
                                                                                                                                                            v38 = v16_0;
                                                                                                                                                            v37 = v18_0;
                                                                                                                                                            v14_1 = v13_5;
                                                                                                                                                            try {
                                                                                                                                                                v12_2(p41, v11_4.getMedia_name(), v11_4.getKeyId(), v11_4.getFriendUid(), String.valueOf(v11_4.getKey_from_me()), v11_4.getTimestamp(), v11_4.getMedia_url(), 0, 0, ((long) v11_4.getMedia_size()), "0");
                                                                                                                                                                v13_0 = v21_0;
                                                                                                                                                            } catch (Throwable v0_17) {
                                                                                                                                                                v1_11 = v0_17;
                                                                                                                                                                v3_0 = v17_0;
                                                                                                                                                                v40 = v19;
                                                                                                                                                            } catch (Throwable v0_16) {
                                                                                                                                                                v1_7 = v43_1;
                                                                                                                                                                v6_0 = v0_16;
                                                                                                                                                                v3_0 = v17_0;
                                                                                                                                                                v5_0 = v19;
                                                                                                                                                                v4_0 = v21_0;
                                                                                                                                                            }
                                                                                                                                                            v13_0.add(v36);
                                                                                                                                                            v1_5 = v45_1;
                                                                                                                                                            v21_0 = v13_0;
                                                                                                                                                            v40 = v19;
                                                                                                                                                        } catch (Throwable v0_15) {
                                                                                                                                                            v43_1 = v14_1;
                                                                                                                                                            v1_11 = v0_15;
                                                                                                                                                            v3_0 = v17_0;
                                                                                                                                                            v8_0 = v18_0;
                                                                                                                                                            v40 = v19;
                                                                                                                                                            v7_0 = v35;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable v0_2) {
                                                                                                                                                    v43_1 = v14_1;
                                                                                                                                                    v40 = v19;
                                                                                                                                                    v7_0 = v35;
                                                                                                                                                    v1_11 = v0_2;
                                                                                                                                                    v3_0 = v17_0;
                                                                                                                                                    v8_0 = v18_0;
                                                                                                                                                } catch (Throwable v0_3) {
                                                                                                                                                    v7_0 = v35;
                                                                                                                                                    v6_0 = v0_3;
                                                                                                                                                    v1_7 = v14_1;
                                                                                                                                                    v3_0 = v17_0;
                                                                                                                                                    v8_0 = v18_0;
                                                                                                                                                } catch (Throwable v0_18) {
                                                                                                                                                    v1_7 = v43_1;
                                                                                                                                                    v6_0 = v0_18;
                                                                                                                                                    v4_0 = v13_0;
                                                                                                                                                    v3_0 = v17_0;
                                                                                                                                                    v5_0 = v19;
                                                                                                                                                } catch (Throwable v0_19) {
                                                                                                                                                    v1_11 = v0_19;
                                                                                                                                                    v21_0 = v13_0;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                try {
                                                                                                                                                    if (android.text.TextUtils.isEmpty(v5_42.getMedia_name())) {
                                                                                                                                                        v5_42.setMedia_name(new StringBuilder().append(v13_26).append("_").append(v5_42.getKeyId()).append(".opus").toString());
                                                                                                                                                    }
                                                                                                                                                    String v12_3 = new com.yunke.whats4b.bean.WhatsAppVoice;
                                                                                                                                                    v27_0 = v2_24;
                                                                                                                                                    v2_24 = p41;
                                                                                                                                                    v33 = v7_9;
                                                                                                                                                    String v45_3 = v5_42;
                                                                                                                                                    v34_0 = v23_2;
                                                                                                                                                    int v16_4 = v14_13;
                                                                                                                                                    v35 = v20_1;
                                                                                                                                                    v17_0 = v31;
                                                                                                                                                    v20_1 = 0;
                                                                                                                                                    String v13_8 = v12_3;
                                                                                                                                                    v14_1 = v43_1;
                                                                                                                                                    v12_3(p41, v5_42.getMedia_name(), v5_42.getKeyId(), v5_42.getFriendUid(), String.valueOf(v5_42.getKey_from_me()), v5_42.getTimestamp(), v5_42.getMedia_url(), v5_42.getMedia_duration(), ((long) v5_42.getMedia_size()), "0");
                                                                                                                                                    v14_1.add(v13_8);
                                                                                                                                                    v1_5 = v45_3;
                                                                                                                                                    v43_1 = v14_1;
                                                                                                                                                    v8_0 = v18_0;
                                                                                                                                                    v40 = v19;
                                                                                                                                                    v7_0 = v35;
                                                                                                                                                    v18_0 = v16_4;
                                                                                                                                                } catch (Throwable v0_21) {
                                                                                                                                                    v27_0 = v2_24;
                                                                                                                                                    v34_0 = v23_2;
                                                                                                                                                    v1_11 = v0_21;
                                                                                                                                                    v3_0 = v31;
                                                                                                                                                    v8_0 = v18_0;
                                                                                                                                                    v40 = v19;
                                                                                                                                                    v7_0 = v20_1;
                                                                                                                                                } catch (Throwable v0_20) {
                                                                                                                                                    v27_0 = v2_24;
                                                                                                                                                    v17_0 = v31;
                                                                                                                                                    v1_7 = v43_1;
                                                                                                                                                    v6_0 = v0_20;
                                                                                                                                                    v3_0 = v17_0;
                                                                                                                                                    v8_0 = v18_0;
                                                                                                                                                    v5_0 = v19;
                                                                                                                                                    v7_0 = v20_1;
                                                                                                                                                    v4_0 = v21_0;
                                                                                                                                                    v2_1 = v23_2;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (Throwable v0_2) {
                                                                                                                                            v27_0 = v2_24;
                                                                                                                                            v40 = v19;
                                                                                                                                            v7_0 = v20_1;
                                                                                                                                            v34_0 = v23_2;
                                                                                                                                            v17_0 = v31;
                                                                                                                                        } catch (Throwable v0_0) {
                                                                                                                                            v27_0 = v2_24;
                                                                                                                                            v7_0 = v20_1;
                                                                                                                                            v17_0 = v31;
                                                                                                                                            v1_7 = v43_1;
                                                                                                                                            v6_0 = v0_0;
                                                                                                                                            v3_0 = v17_0;
                                                                                                                                            v8_0 = v18_0;
                                                                                                                                            v5_0 = v19;
                                                                                                                                        } catch (Throwable v0_23) {
                                                                                                                                            v1_11 = v0_23;
                                                                                                                                            v43_1 = v14_1;
                                                                                                                                        } catch (Throwable v0_22) {
                                                                                                                                            v6_0 = v0_22;
                                                                                                                                            v1_7 = v14_1;
                                                                                                                                            v3_0 = v17_0;
                                                                                                                                            v8_0 = v18_0;
                                                                                                                                            v5_0 = v19;
                                                                                                                                            v4_0 = v21_0;
                                                                                                                                            v2_1 = v34_0;
                                                                                                                                            v7_0 = v35;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        v5_42.setTip(1);
                                                                                                                    }
                                                                                                                    v27_0 = v2_24;
                                                                                                                    v8_0 = v18_0;
                                                                                                                    v40 = v19;
                                                                                                                    v7_0 = v20_1;
                                                                                                                    v34_0 = v23_2;
                                                                                                                    v33 = v25_3;
                                                                                                                    v17_0 = v31;
                                                                                                                    v18_0 = v32;
                                                                                                                } else {
                                                                                                                    v27_0 = v2_24;
                                                                                                                    v8_0 = v18_0;
                                                                                                                    v40 = v19;
                                                                                                                    v7_0 = v20_1;
                                                                                                                    v34_0 = v23_2;
                                                                                                                    v33 = v25_3;
                                                                                                                    v17_0 = v31;
                                                                                                                    v18_0 = v32;
                                                                                                                    android.database.Cursor v28 = 0;
                                                                                                                }
                                                                                                            } else {
                                                                                                                v5_42.setData(v12_11);
                                                                                                            }
                                                                                                        } else {
                                                                                                            if (android.text.TextUtils.isEmpty(v3_41)) {
                                                                                                            } else {
                                                                                                                String v8_27 = v2_24.rawQuery(new StringBuilder().append("select * from call_log where call_id = \'").append(new StringBuilder().append("call:").append(v3_41).toString()).append("\'").toString(), 0);
                                                                                                                if ((v8_27 == null) || (!v8_27.moveToNext())) {
                                                                                                                    v9_22 = 0;
                                                                                                                } else {
                                                                                                                    v9_22 = v8_27.getInt(v8_27.getColumnIndex("duration"));
                                                                                                                    com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("voicecall keyId:").append(v3_41).append(",duration:").append(v9_22).toString());
                                                                                                                    v5_42.setMedia_duration(v9_22);
                                                                                                                }
                                                                                                                if (v8_27 == null) {
                                                                                                                } else {
                                                                                                                    v8_27.close();
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        String v8_33 = v2_24.rawQuery(new StringBuilder().append("select * from message_location where message_row_id = ").append(v1_100).toString(), 0);
                                                                                                        if ((v8_33 == null) || (!v8_33.moveToNext())) {
                                                                                                            v31 = v11_10;
                                                                                                            v32 = v13_19;
                                                                                                        } else {
                                                                                                            v31 = v11_10;
                                                                                                            v32 = v13_19;
                                                                                                            v5_42.setData(new StringBuilder().append("latitude:").append(v8_33.getString(v8_33.getColumnIndex("latitude"))).append(",longitude:").append(v8_33.getString(v8_33.getColumnIndex("longitude"))).toString());
                                                                                                        }
                                                                                                        if (v8_33 == null) {
                                                                                                        } else {
                                                                                                            v8_33.close();
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable v0_27) {
                                                                                                    v31 = v11_10;
                                                                                                } catch (Throwable v0_26) {
                                                                                                    v31 = v11_10;
                                                                                                    v1_7 = v43_1;
                                                                                                    v6_0 = v0_26;
                                                                                                    v27_0 = v2_24;
                                                                                                    v8_0 = v18_0;
                                                                                                    v5_0 = v19;
                                                                                                    v7_0 = v20_1;
                                                                                                    v4_0 = v21_0;
                                                                                                    v2_1 = v23_2;
                                                                                                    v3_0 = v31;
                                                                                                } catch (Throwable v0_27) {
                                                                                                } catch (Throwable v0_26) {
                                                                                                }
                                                                                            } else {
                                                                                                try {
                                                                                                    v5_42.setKeyId(v3_41);
                                                                                                    v29_0 = v9_1;
                                                                                                } catch (Throwable v0_54) {
                                                                                                    v1_11 = v0_54;
                                                                                                    v27_0 = v2_24;
                                                                                                    v3_0 = v11_10;
                                                                                                    v8_0 = v18_0;
                                                                                                    v40 = v19;
                                                                                                    v7_0 = v20_1;
                                                                                                    v34_0 = v23_2;
                                                                                                } catch (Throwable v0_53) {
                                                                                                    v1_7 = v43_1;
                                                                                                    v6_0 = v0_53;
                                                                                                    v27_0 = v2_24;
                                                                                                    v3_0 = v11_10;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            v27_0 = v2_24;
                                                                                            v29_0 = v9_1;
                                                                                            v17_0 = v11_10;
                                                                                            v8_0 = v18_0;
                                                                                            v40 = v19;
                                                                                            v7_0 = v20_1;
                                                                                            v34_0 = v23_2;
                                                                                            v33 = v25_3;
                                                                                            v20_1 = 0;
                                                                                            v32 = 1;
                                                                                            v18_0 = v13_19;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    try {
                                                                                        String v3_30 = ((Integer) v7_0.get(Integer.valueOf(v3_26))).intValue();
                                                                                    } catch (Throwable v0_50) {
                                                                                        v1_11 = v0_50;
                                                                                        v27_0 = v2_24;
                                                                                        v34_0 = v8_0;
                                                                                        v3_0 = v11_10;
                                                                                        v43_1 = v13_13;
                                                                                    } catch (Throwable v0_49) {
                                                                                        v6_0 = v0_49;
                                                                                        v27_0 = v2_24;
                                                                                        v2_1 = v8_0;
                                                                                        v3_0 = v11_10;
                                                                                        v1_7 = v13_13;
                                                                                        v8_0 = v18_0;
                                                                                        v5_0 = v19;
                                                                                        v7_0 = v20_1;
                                                                                        v4_0 = v21_0;
                                                                                    }
                                                                                    if (!v12_5.containsKey(Integer.valueOf(v3_30))) {
                                                                                        if (v6_12.get(Integer.valueOf(v3_30)) == null) {
                                                                                        } else {
                                                                                            v4_32 = ((String) v6_12.get(Integer.valueOf(v3_30)));
                                                                                        }
                                                                                    } else {
                                                                                        String v3_36 = ((Integer) v12_5.get(Integer.valueOf(v3_30))).intValue();
                                                                                        if (v6_12.get(Integer.valueOf(v3_36)) == null) {
                                                                                        } else {
                                                                                            v4_32 = ((String) v6_12.get(Integer.valueOf(v3_36)));
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } catch (Throwable v0_25) {
                                                                            v1_11 = v0_25;
                                                                            v3_0 = v17_0;
                                                                        } catch (Throwable v0_28) {
                                                                            v1_7 = v43_1;
                                                                            v6_0 = v0_28;
                                                                            v3_0 = v17_0;
                                                                            v4_0 = v21_0;
                                                                            v2_1 = v34_0;
                                                                        }
                                                                        v27_0 = v2_24;
                                                                        v34_0 = v8_0;
                                                                        v17_0 = v11_10;
                                                                        v43_1 = v13_13;
                                                                        v8_0 = v18_0;
                                                                        v40 = v19;
                                                                        v7_0 = v20_1;
                                                                        if (!android.text.TextUtils.isEmpty(v1_72)) {
                                                                            com.yunke.whats4b.util.SharedPreferenceUtil.saveSharedpreferenceLong(p42, 0, "whatsAppMessageTimeInfo", p41, Long.parseLong(v1_72));
                                                                        }
                                                                        try {
                                                                            com.yunke.whats4b.util.YunkeUtil.closeCursor(v17_0);
                                                                        } catch (Throwable v0_48) {
                                                                            v1_7 = v43_1;
                                                                            v3_9 = v0_48;
                                                                            v4_0 = v21_0;
                                                                            v2_1 = v34_0;
                                                                            v5_0 = v40;
                                                                        } catch (Throwable v0_47) {
                                                                            v1_7 = v43_1;
                                                                            v3_10 = v0_47;
                                                                            v4_0 = v21_0;
                                                                            v2_1 = v34_0;
                                                                            v5_0 = v40;
                                                                        }
                                                                    } catch (Throwable v0_25) {
                                                                        v27_0 = v2_24;
                                                                        v34_0 = v8_0;
                                                                        v17_0 = v11_10;
                                                                        v43_1 = v13_13;
                                                                        v8_0 = v18_0;
                                                                        v40 = v19;
                                                                        v7_0 = v20_1;
                                                                    } catch (Throwable v0_51) {
                                                                        v27_0 = v2_24;
                                                                        v34_0 = v8_0;
                                                                        v8_0 = v18_0;
                                                                        v7_0 = v20_1;
                                                                        v6_0 = v0_51;
                                                                        v1_7 = v13_13;
                                                                        v3_0 = v11_10;
                                                                    }
                                                                } catch (Throwable v0_25) {
                                                                    v27_0 = v2_24;
                                                                    v21_0 = v5_38;
                                                                } catch (Throwable v0_45) {
                                                                    v27_0 = v2_24;
                                                                    v34_0 = v8_0;
                                                                    android.database.Cursor v17_5 = v11_10;
                                                                    v8_0 = v18_0;
                                                                    v7_0 = v20_1;
                                                                    v6_0 = v0_45;
                                                                    v4_0 = v5_38;
                                                                    v1_7 = v13_13;
                                                                    v3_0 = v17_5;
                                                                    v5_0 = v19;
                                                                }
                                                            } catch (Throwable v0_25) {
                                                                v27_0 = v2_24;
                                                                v7_0 = v4_16;
                                                                v21_0 = v5_38;
                                                                v34_0 = v8_0;
                                                                v17_0 = v11_10;
                                                                v43_1 = v13_13;
                                                                v8_0 = v18_0;
                                                                v40 = v19;
                                                            } catch (Throwable v0_45) {
                                                                v27_0 = v2_24;
                                                                v7_0 = v4_16;
                                                                v34_0 = v8_0;
                                                                v17_5 = v11_10;
                                                                v8_0 = v18_0;
                                                            }
                                                        } catch (Throwable v0_25) {
                                                            v40 = v1_95;
                                                            v27_0 = v2_24;
                                                            v7_0 = v4_16;
                                                            v21_0 = v5_38;
                                                            v34_0 = v8_0;
                                                            v17_0 = v11_10;
                                                            v43_1 = v13_13;
                                                            v8_0 = v18_0;
                                                        } catch (Throwable v0_44) {
                                                            v27_0 = v2_24;
                                                            v7_0 = v4_16;
                                                            java.util.ArrayList v34_1 = v8_0;
                                                            v8_0 = v18_0;
                                                            v6_0 = v0_44;
                                                            v4_0 = v5_38;
                                                            v3_0 = v11_10;
                                                            v2_1 = v34_1;
                                                            v5_0 = v1_95;
                                                            v1_7 = v13_13;
                                                        }
                                                    } else {
                                                        try {
                                                            com.yunke.whats4b.util.YunkeUtil.closeCursor(v11_10);
                                                        } catch (Throwable v0_33) {
                                                            v4_0 = v43_2;
                                                            v3_9 = v0_33;
                                                            v27_0 = v2_24;
                                                            v2_1 = v8_0;
                                                            v1_7 = v13_13;
                                                            v8_0 = v18_0;
                                                            v5_0 = v19;
                                                            v7_0 = v20_0;
                                                        } catch (Throwable v0_32) {
                                                            v4_0 = v43_2;
                                                            v3_10 = v0_32;
                                                            v27_0 = v2_24;
                                                            v2_1 = v8_0;
                                                            v1_7 = v13_13;
                                                            v5_0 = v19;
                                                            v7_0 = v20_0;
                                                        }
                                                        com.yunke.whats4b.util.YunkeUtil.closeDb(v2_24);
                                                        v8_0.updateWhatsAppVoiceBatch(v13_13);
                                                        v8_0.updateWhatsAppPictureBatch(v43_2);
                                                        v8_0.updateWhatsAppVideoBatch(v20_0);
                                                        v8_0.updateWhatsAppFileBatch(v19);
                                                        return v18_0;
                                                    }
                                                } catch (Throwable v0_41) {
                                                    v21_0 = v43_2;
                                                    v45_5 = v1_81;
                                                } catch (Throwable v0_43) {
                                                    v21_0 = v43_2;
                                                    v45_5 = v1_81;
                                                }
                                            } catch (Throwable v0_41) {
                                                v21_0 = v43_2;
                                                v3_0 = v1_81;
                                                v27_0 = v2_24;
                                                v34_0 = v8_0;
                                                v43_1 = v13_13;
                                                v8_0 = v18_0;
                                                v40 = v19;
                                                v7_0 = v20_0;
                                            } catch (Throwable v0_42) {
                                                v4_0 = v43_2;
                                                v6_0 = v0_42;
                                                v3_0 = v1_81;
                                                v27_0 = v2_24;
                                                v2_1 = v8_0;
                                                v1_7 = v13_13;
                                                v8_0 = v18_0;
                                                v5_0 = v19;
                                                v7_0 = v20_0;
                                            }
                                        } catch (Throwable v0_1) {
                                            v21_0 = v43_2;
                                            v27_0 = v2_24;
                                            v28_1 = 0;
                                            v34_0 = v8_0;
                                            v43_1 = v13_13;
                                            v8_0 = v18_0;
                                            v40 = v19;
                                            v7_0 = v20_0;
                                        } catch (Throwable v0_39) {
                                            v21_1 = v43_2;
                                            v27_0 = v2_24;
                                            v28_0 = 0;
                                            v34_0 = v8_0;
                                            v8_0 = v18_0;
                                            v7_0 = v20_0;
                                            v6_0 = v0_39;
                                            v1_7 = v13_13;
                                        }
                                    }
                                    try {
                                    } catch (Throwable v0_1) {
                                        v21_0 = v43_2;
                                        v27_0 = v2_24;
                                        v34_0 = v8_0;
                                        v43_1 = v13_13;
                                    } catch (Throwable v0_39) {
                                        v21_1 = v43_2;
                                        v27_0 = v2_24;
                                        v34_0 = v8_0;
                                        v8_0 = v18_0;
                                        v7_0 = v20_0;
                                        v28_0 = 0;
                                    }
                                } else {
                                    try {
                                        com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("test lastTime1:").append(v3_15).append(":").append(v9_1).toString());
                                        v8_0.updateWhatsAppMessageTime(p41, v9_1);
                                        v3_15 = v9_1;
                                    } catch (Throwable v0_36) {
                                        v21_0 = v43_2;
                                        v1_11 = v0_36;
                                        v27_0 = v2_24;
                                        v34_0 = v8_0;
                                        v43_1 = v12_8;
                                    } catch (Throwable v0_35) {
                                        v4_0 = v43_2;
                                        v6_0 = v0_35;
                                        v27_0 = v2_24;
                                        v2_1 = v8_0;
                                        v1_7 = v12_8;
                                    }
                                }
                            } catch (Throwable v0_1) {
                                v27_0 = v2_24;
                                v34_0 = v8_0;
                                v7_0 = v11_41;
                                v43_1 = v12_8;
                                v21_0 = v13_25;
                            } catch (Throwable v0_6) {
                                v27_0 = v2_24;
                                v34_0 = v8_0;
                                v7_0 = v11_41;
                                v8_0 = v18_0;
                                v28_0 = 0;
                                v6_0 = v0_6;
                                v1_7 = v12_8;
                                v4_0 = v13_25;
                                v5_0 = v19;
                            }
                        } catch (Throwable v0_1) {
                            v27_0 = v2_24;
                            v34_0 = v8_0;
                            v40 = v9_1;
                            v21_0 = v10_20;
                            v7_0 = v11_41;
                            v43_1 = v12_8;
                            v8_0 = v18_0;
                        } catch (Throwable v0_55) {
                            v27_0 = v2_24;
                            v34_0 = v8_0;
                            v7_0 = v11_41;
                            v8_0 = v18_0;
                            v28_0 = 0;
                            v6_0 = v0_55;
                            v5_0 = v9_1;
                            v4_0 = v10_20;
                            v1_7 = v12_8;
                        }
                    } catch (Throwable v0_1) {
                        v27_0 = v2_24;
                        v34_0 = v8_0;
                        v40 = v9_1;
                        v21_0 = v10_20;
                        v7_0 = v11_41;
                        v43_1 = v12_8;
                        v8_0 = v13_16;
                    } catch (Throwable v0_55) {
                        v27_0 = v2_24;
                        v34_0 = v8_0;
                        v7_0 = v11_41;
                        v8_0 = v13_16;
                    }
                } catch (Throwable v0_41) {
                    v27_0 = v2_24;
                    v34_0 = v8_0;
                    v40 = v9_1;
                    v21_0 = v10_20;
                    v7_0 = v11_41;
                    v43_1 = v12_8;
                    v8_0 = v13_16;
                } catch (Throwable v0_46) {
                    v27_0 = v2_24;
                    v34_0 = v8_0;
                    v7_0 = v11_41;
                    v8_0 = v13_16;
                    v6_0 = v0_46;
                    v5_0 = v9_1;
                    v4_0 = v10_20;
                    v1_7 = v12_8;
                }
            } catch (Throwable v0_30) {
                v2_1 = v8_0;
                v5_0 = v9_1;
                v4_0 = v10_20;
                v7_0 = v11_41;
                v1_7 = v12_8;
                v8_0 = v13_16;
                v27_0 = p44;
            } catch (Throwable v0_31) {
                v2_1 = v8_0;
                v5_0 = v9_1;
                v4_0 = v10_20;
                v7_0 = v11_41;
                v1_7 = v12_8;
                v27_0 = p44;
            } catch (Throwable v0_31) {
            }
        } catch (Throwable v0_34) {
            throw v0_34;
        }
    }

    private static com.yunke.whats4b.database.DBManager getmDBManager(android.content.Context p1)
    {
        if (com.yunke.whats4b.util.YunkeUtil.mDBManager == null) {
            com.yunke.whats4b.util.YunkeUtil.mDBManager = com.yunke.whats4b.database.DBManager.getInstance(p1);
        }
        return com.yunke.whats4b.util.YunkeUtil.mDBManager;
    }

    public static void handleAndroidDataVoiceList(java.util.List p3, String p4)
    {
        try {
            if ((p3 != null) && (p3.size() > 0)) {
                if (!android.text.TextUtils.isEmpty(p4)) {
                    java.util.Iterator v3_2 = p3.iterator();
                    while (v3_2.hasNext()) {
                        com.yunke.whats4b.bean.Voice_V1 v0_2 = ((com.yunke.whats4b.bean.Voice_V1) v3_2.next());
                        if ((!android.text.TextUtils.isEmpty(v0_2.getUrl())) && (p4.equals(v0_2.getUrl()))) {
                            v0_2.setUrl(p4.replace("/Android/data/com.tencent.mm/", "/yunke/"));
                        }
                    }
                } else {
                }
            }
        } catch (java.util.Iterator v3_1) {
            com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("handleAndroidDataVoiceList caught > ").append(v3_1.toString()).toString(), v3_1);
        }
        return;
    }

    public static boolean isListContainsString(java.util.List p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            if ((p4 != null) && (p4.size() > 0)) {
                java.util.Iterator v4_1 = p4.iterator();
                while (v4_1.hasNext()) {
                    boolean v2_2 = ((String) v4_1.next());
                    if ((!android.text.TextUtils.isEmpty(v2_2)) && (v2_2.equals(p5))) {
                        return 1;
                    }
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isMoto()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("motorola");
    }

    public static boolean isNetworkAvailable(android.content.Context p1)
    {
        int v1_5 = ((android.net.ConnectivityManager) p1.getSystemService("connectivity"));
        if (v1_5 != 0) {
            int v1_6 = v1_5.getActiveNetworkInfo();
            if ((v1_6 != 0) && ((v1_6.isConnected()) && (v1_6.getState() == android.net.NetworkInfo$State.CONNECTED))) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean isOpen(android.content.Context p7)
    {
        if (android.os.Build$VERSION.SDK_INT >= 19) {
            com.yunke.util.YunkeLog.e("Location", new StringBuilder().append("YunkeUtil.isOpen: testGPSOpen: ").append(((android.location.LocationManager) p7.getSystemService("location")).isProviderEnabled("gps")).toString());
            com.yunke.util.YunkeLog.e("Location", new StringBuilder().append("YunkeUtil.isOpen: restriction gps status: ").append(com.miui.enterprise.sdk.RestrictionsManager.getInstance().getControlStatus("gps_state")).toString());
            String v2_3 = 0;
            String v0_15 = android.provider.Settings$Secure.getInt(p7.getContentResolver(), "location_mode", 0);
            String v1_10 = 1;
            if (v0_15 == null) {
                v1_10 = 0;
            } else {
                if (v0_15 == 1) {
                    v2_3 = 1;
                    v1_10 = 0;
                } else {
                    if (v0_15 != 2) {
                        if (v0_15 == 3) {
                            v2_3 = 1;
                        } else {
                            com.yunke.util.YunkeLog.e("Location", new StringBuilder().append("YunkeUtil.isOpen: Invalid location mode: ").append(v0_15).toString());
                        }
                    }
                }
            }
            com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("YunkeUtil.isOpen: state=").append(v0_15).append(" gps=").append(v2_3).append(" network=").append(v1_10).toString());
        } else {
            com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("YunkeUtil.isOpen: isGPSOpen=").append(((android.location.LocationManager) p7.getSystemService("location")).isProviderEnabled("gps")).toString());
        }
        boolean v7_1 = com.yunke.whats4b.util.GpsManager.getManager().isGPSOpen(p7);
        com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("YunkeUtil.isOpen: use gps manager isGPSOpen=").append(v7_1).toString());
        return v7_1;
    }

    public static boolean isOppo()
    {
        if ((!android.os.Build.MANUFACTURER.equalsIgnoreCase("oppo")) && (!android.os.Build.MANUFACTURER.equalsIgnoreCase("realme"))) {
            int v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    public static boolean isRealme()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("realme");
    }

    public static boolean isUploadWhatsApp(android.content.Context p5)
    {
        if ((com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p5, "com.yunke.enterprisep.miui") == null) || (com.yunke.whats4b.util.YunkeUtil.getPackageVersionCode(p5, "com.yunke.enterprisep.miui") < 2000)) {
            if ((com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p5, "com.yunke.enterprisep.service") != null) && (com.yunke.whats4b.util.YunkeUtil.isUploadWhatsAppFromQYFW(p5))) {
                return 1;
            }
        } else {
            if (com.yunke.whats4b.util.YunkeUtil.isUploadWhatsAppFromQYFW(p5)) {
                return 1;
            }
        }
        int v5_1 = com.yunke.whats4b.util.YunkeUtil.getPhoneConfigInfo(p5);
        if (!android.text.TextUtils.isEmpty(v5_1)) {
            try {
                String v0_7 = new org.json.JSONObject(v5_1);
            } catch (int v5_5) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("isUploadWhatsApp caught > ").append(v5_5.toString()).toString(), v5_5);
                return 0;
            }
            if ((!v0_7.optString("code").equals("10000")) || (new org.json.JSONObject(v0_7.optString("data")).optInt("upload_WhatsAppBusiness", 0) != 1)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean isUploadWhatsAppDB(android.content.Context p5)
    {
        if ((com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p5, "com.yunke.enterprisep.miui") == null) || (com.yunke.whats4b.util.YunkeUtil.getPackageVersionCode(p5, "com.yunke.enterprisep.miui") < 2000)) {
            if ((com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p5, "com.yunke.enterprisep.service") != null) && (com.yunke.whats4b.util.YunkeUtil.isUploadWhatsAppDBFromQYFW(p5))) {
                return 1;
            }
        } else {
            if (com.yunke.whats4b.util.YunkeUtil.isUploadWhatsAppDBFromQYFW(p5)) {
                return 1;
            }
        }
        int v5_1 = com.yunke.whats4b.util.YunkeUtil.getPhoneConfigInfo(p5);
        if (!android.text.TextUtils.isEmpty(v5_1)) {
            try {
                String v0_7 = new org.json.JSONObject(v5_1);
            } catch (int v5_5) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("isUploadWhatsAppDB caught > ").append(v5_5.toString()).toString(), v5_5);
                return 0;
            }
            if ((!v0_7.optString("code").equals("10000")) || (new org.json.JSONObject(v0_7.optString("data")).optInt("WHATS_APP_SERVICE_VERSION", 0) < 1)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean isUploadWhatsAppDBFromQYFW(android.content.Context p3)
    {
        int v3_1 = com.yunke.whats4b.util.YunkeUtil.getPhoneConfigFromQyfw(p3);
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            try {
                int v0_10 = new org.json.JSONObject(v3_1);
            } catch (int v3_4) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("isUploadWhatsAppDBFromQYFW caught > ").append(v3_4.toString()).toString(), v3_4);
                return 0;
            }
            if ((!v0_10.optString("code").equals("10000")) || (new org.json.JSONObject(v0_10.optString("data")).optInt("WHATS_APP_SERVICE_VERSION", 0) < 1)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean isUploadWhatsAppFromQYFW(android.content.Context p3)
    {
        int v3_1 = com.yunke.whats4b.util.YunkeUtil.getPhoneConfigFromQyfw(p3);
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            try {
                int v0_10 = new org.json.JSONObject(v3_1);
            } catch (int v3_4) {
                com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("isUploadWhatsApp caught > ").append(v3_4.toString()).toString(), v3_4);
                return 0;
            }
            if ((!v0_10.optString("code").equals("10000")) || (new org.json.JSONObject(v0_10.optString("data")).optInt("upload_WhatsAppBusiness", 0) != 1)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean isVivo()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("vivo");
    }

    public static boolean isWifiEnabled(android.content.Context p1, String p2)
    {
        String v1_3 = ((android.net.wifi.WifiManager) p1.getSystemService("wifi"));
        int v0_1 = 1;
        if (v1_3 == null) {
            com.yunke.util.YunkeLog.e(p2, "YunkeUtil.isWifiEnabled: cannot get wifi manager.");
            return 1;
        } else {
            String v1_1 = v1_3.getWifiState();
            if ((v1_1 != 3) && (v1_1 != 2)) {
                v0_1 = 0;
            }
            return v0_1;
        }
    }

    public static boolean isXiaomi()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("xiaomi");
    }

    public static void openWifi(android.content.Context p2, boolean p3, String p4)
    {
        ((android.net.wifi.WifiManager) p2.getSystemService("wifi")).setWifiEnabled(p3);
        com.yunke.util.YunkeLog.v(p4, new StringBuilder().append("YunkeUtil.openWifi: set wifi ").append(p3).append(", res is ").append(com.yunke.whats4b.util.YunkeUtil.isWifiEnabled(p2, p4)).toString());
        return;
    }

    public static java.util.ArrayList parseVoiceResponseFromJson(String p8)
    {
        try {
            String v1_2 = new org.json.JSONArray(p8);
            int v8_3 = new java.util.ArrayList();
            int v2 = v1_2.length();
            int v3 = 0;
        } catch (int v8_4) {
            com.yunke.util.YunkeLog.e("YunkeUtil", "weixin upload YunkeUtil.parseVoiceResponseFromJson: caught exception -> ", v8_4);
            return 0;
        }
        while (v3 < v2) {
            String v4_1 = ((org.json.JSONObject) v1_2.get(v3));
            com.yunke.whats4b.bean.VoiceResponse v7_1 = new com.yunke.whats4b.bean.VoiceResponse(((String) v4_1.get("filename")), ((String) v4_1.get("owner")));
            com.yunke.util.YunkeLog.v("YunkeUtil", new StringBuilder().append("weixin upload YunkeUtil.parseVoiceResponseFromJson: parse res date vr=").append(v7_1.toString()).append(" jsonObject=").append(v4_1.toString()).append(" No.").append(v3).toString());
            v8_3.add(v7_1);
            v3++;
        }
        return v8_3;
    }

    public static boolean shouldUpload(android.content.Context p5)
    {
        try {
            if (android.os.Build$VERSION.SDK_INT >= 29) {
                int v5_1 = ((android.media.AudioManager) p5.getSystemService("audio")).getActiveRecordingConfigurations();
                if (!v5_1.isEmpty()) {
                    int v5_2 = v5_1.iterator();
                    while (v5_2.hasNext()) {
                        int v2_10 = ((android.media.AudioRecordingConfiguration) v5_2.next()).getAudioSource();
                        com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("shouldUpload: ").append(v2_10).toString());
                        if (v2_10 == 7) {
                            return 0;
                        }
                    }
                    return 1;
                }
            }
        } catch (int v5_3) {
            com.yunke.util.YunkeLog.e("YunkeUtil", new StringBuilder().append("shouldUpload cause error: ").append(v5_3.toString()).toString(), v5_3);
        }
        return 1;
    }

    public static java.util.List splitChatRoomList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitFMessageConversationList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitFMessageMsgInfoList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitFileSql1List(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitFileSqlList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitFriendList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitHeadList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitMessageList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitPictureSqlList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitStringSqlList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitVideoSqlList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitVoiceList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitWhatsAppFileList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitWhatsAppPictureList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitWhatsAppVideoList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static java.util.List splitWhatsAppVoiceList(java.util.List p6, int p7)
    {
        if ((p6 != 0) && ((p6.size() != 0) && (p7 >= 1))) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = p6.size();
            int v3_2 = (((v2 + p7) - 1) / p7);
            int v0_0 = 0;
            while (v0_0 < v3_2) {
                java.util.List v4_0 = (v0_0 * p7);
                v0_0++;
                int v5 = (v0_0 * p7);
                if (v5 > v2) {
                    v5 = v2;
                }
                v1_1.add(p6.subList(v4_0, v5));
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    public static void startUploadAction(android.os.Bundle p1, android.content.Context p2, String p3, String p4)
    {
        com.yunke.util.YunkeLog.v(p4, new StringBuilder().append("YunkeUtil.startUploadAction: action=").append(p3).append(" para=").append(p1).toString());
        android.content.Intent v2_5 = new android.content.Intent();
        v2_5.setAction(p3);
        v2_5.putExtra("mydb.upload.para", p1);
        com.yunke.whats4b.UploadService.getInstance().onStart(v2_5);
        return;
    }

    public static boolean vivoOldModel()
    {
        int v1 = 0;
        if ((com.yunke.whats4b.util.YunkeUtil.isVivo()) && ((android.os.Build.MODEL.equals("V2230A")) || ((android.os.Build.MODEL.equals("V2279A")) || (android.os.Build.MODEL.equals("V2271A"))))) {
            v1 = 1;
        }
        return v1;
    }
}
