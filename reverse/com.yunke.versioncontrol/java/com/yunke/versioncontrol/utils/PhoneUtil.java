package com.yunke.versioncontrol.utils;
public class PhoneUtil {
    private static final String TAG = "PhoneUtil";
    private static final int VO_SUBMIT_MAX_RETRY = 3;
    static long VO_SUBMIT_RETRY_WAIT_MS = 0;
    public static String imei = "";
    private static final java.util.concurrent.Executor installExecutor = None;
    public static boolean isOldSDK = False;

    static PhoneUtil()
    {
        try {
            if ((com.yunke.versioncontrol.utils.PhoneUtil.isXiaomi()) && (com.miui.enterprise.sdk.DeviceManager.getInstance().getAPIVersion().equals("MIUI-ENT-4.0"))) {
                com.yunke.versioncontrol.utils.PhoneUtil.isOldSDK = 1;
            }
        } catch (Error) {
        }
        com.yunke.versioncontrol.utils.PhoneUtil.VO_SUBMIT_RETRY_WAIT_MS = 30000;
        com.yunke.versioncontrol.utils.PhoneUtil.installExecutor = java.util.concurrent.Executors.newSingleThreadExecutor();
        return;
    }

    public PhoneUtil()
    {
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.model.DownloadInfo p0)
    {
        com.yunke.versioncontrol.utils.PhoneUtil.lambda$installPackageRoot$0(p0);
        return;
    }

    public static synthetic void b(String p0, com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        com.yunke.versioncontrol.utils.PhoneUtil.lambda$installPackageRoot$1(p0, p1);
        return;
    }

    public static synthetic void c(String p0, com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        com.yunke.versioncontrol.utils.PhoneUtil.lambda$installPackageRoot$2(p0, p1);
        return;
    }

    public static String checkMIUI()
    {
        String v0_0 = "";
        String v1_0 = android.os.Build.MANUFACTURER;
        try {
            if (!android.text.TextUtils.isEmpty(v1_0)) {
                v0_0 = com.yunke.versioncontrol.utils.PhoneUtil.getSystemProInfo("ro.build.version.incremental");
            }
        } catch (StringBuilder v3_4) {
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", v3_4.toString());
        }
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append(v1_0);
        v3_2.append(android.os.Build.MODEL);
        v3_2.append(" ");
        v3_2.append(v0_0);
        return v3_2.toString();
    }

    public static boolean checkNetwork(android.content.Context p2)
    {
        if (com.yunke.versioncontrol.utils.PhoneUtil.isNetworkAvailable(p2)) {
            return 1;
        } else {
            android.widget.Toast.makeText(p2, 2131755197, 1).show();
            return 0;
        }
    }

    public static boolean checkStoragePermission(android.content.Context p1, String p2)
    {
        if (p1.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", p2) != 0) {
            return 0;
        } else {
            com.elvishew.xlog.XLog$Log.d("PhoneUtil", "checkSelfPermission granted 2  true");
            return 1;
        }
    }

    public static void cleanStaleThirdDownLimitRecords(java.util.List p5, int p6)
    {
        if ((p5 != null) && (!p5.isEmpty())) {
            String v1_3 = new java.util.HashSet();
            java.util.Iterator v5_7 = p5.iterator();
            while (v5_7.hasNext()) {
                String v2_5 = ((com.yunke.versioncontrol.model.DownloadInfo) v5_7.next());
                if ((v2_5 != null) && (!android.text.TextUtils.isEmpty(v2_5.pkg))) {
                    v1_3.add(v2_5.pkg);
                }
            }
            java.util.Iterator v5_3 = com.yunke.versioncontrol.database.DBUtil.queryDownLimitPkgsByType(com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP, p6).iterator();
            while (v5_3.hasNext()) {
                String v2_3 = ((String) v5_3.next());
                if (!v1_3.contains(v2_3)) {
                    android.net.Uri v3_2 = new StringBuilder();
                    v3_2.append("clean stale down limit record, apkType:");
                    v3_2.append(p6);
                    v3_2.append(" pkg not in server list: ");
                    v3_2.append(v2_3);
                    com.elvishew.xlog.XLog$Log.d("PhoneUtil", v3_2.toString());
                    com.yunke.versioncontrol.database.DBUtil.delete(v2_3, com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP);
                }
            }
        }
        return;
    }

    public static void deletePackage(String p5)
    {
        try {
            String v0_3 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/");
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putString("packageName", p5);
            com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(v0_3, "delePackage", 0, v1_1);
            com.yunke.versioncontrol.utils.PhoneUtil.waitForUninstall(p5, 10000);
            return;
        } catch (String v5_1) {
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", v5_1.toString());
            return;
        }
    }

    public static void dumpThirdApps(java.util.List p4)
    {
        if ((p4 != null) && (p4.size() != 0)) {
            StringBuffer v1_2 = new StringBuffer("version control dump all pre-install 3rd apps: ");
            String v4_3 = p4.iterator();
            while (v4_3.hasNext()) {
                String v2_2 = ((com.yunke.versioncontrol.model.DownloadInfo) v4_3.next());
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append(v2_2.pkg);
                v3_1.append(",");
                v1_2.append(v3_1.toString());
            }
            com.elvishew.xlog.XLog$Log.v("PhoneUtil", v1_2.toString());
            return;
        } else {
            com.elvishew.xlog.XLog$Log.v("PhoneUtil", "version control dump all pre-install 3rd apps: empty.");
            return;
        }
    }

    public static void filterFailByUrlCount5(java.util.List p7, int p8)
    {
        if ((p7 != null) && (p7.size() != 0)) {
            java.util.Iterator v7_1 = p7.iterator();
            while (v7_1.hasNext()) {
                String v0_1 = ((com.yunke.versioncontrol.model.DownloadInfo) v7_1.next());
                if ((!android.text.TextUtils.isEmpty(v0_1.pkg)) && (!android.text.TextUtils.isEmpty(v0_1.url))) {
                    String v1_4 = com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP;
                    android.content.ContentValues v2_1 = com.yunke.versioncontrol.database.DBUtil.queryThirdApp(v1_4, v0_1.pkg);
                    if (v2_1 != null) {
                        if ((android.text.TextUtils.isEmpty(v2_1.downUrl)) || ((!v2_1.downUrl.equalsIgnoreCase(v0_1.url)) || ((v2_1.versionCode != v0_1.versionCode) || (v2_1.failDownCount < 5)))) {
                            if ((!v0_1.url.equalsIgnoreCase(v2_1.downUrl)) || (v0_1.versionCode != v2_1.versionCode)) {
                                android.content.ContentValues v2_4 = new android.content.ContentValues();
                                v2_4.put("pkg", v0_1.pkg);
                                v2_4.put("downUrl", v0_1.url);
                                v2_4.put("versionCode", Long.valueOf(v0_1.versionCode));
                                v2_4.put("failDownCount", Integer.valueOf(0));
                                v2_4.put("apkType", Integer.valueOf(p8));
                                com.yunke.versioncontrol.database.DBUtil.insertOrReplaceValue(v2_4, v1_4, v0_1.pkg);
                            }
                        } else {
                            v7_1.remove();
                            String v0_6 = new StringBuilder("预安装尝试下载次数超过5次，跳过本次下载（保留文件以便后续重试）：");
                            v0_6.append(v2_1.toString());
                            com.elvishew.xlog.XLog$Log.d("PhoneUtil", v0_6.toString());
                        }
                    }
                }
            }
        }
        return;
    }

    public static void filterThirdAppByVersion(java.util.List p7)
    {
        if ((p7 != null) && (p7.size() != 0)) {
            java.util.Iterator v7_1 = p7.iterator();
            while (v7_1.hasNext()) {
                String v0_1 = ((com.yunke.versioncontrol.model.DownloadInfo) v7_1.next());
                if (!android.text.TextUtils.isEmpty(v0_1.pkg)) {
                    long v1_3 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), v0_1.pkg);
                    String v3_1 = new StringBuilder("localVersionCode:");
                    v3_1.append(v1_3);
                    com.elvishew.xlog.XLog$Log.v("PhoneUtil", v3_1.toString());
                    if (v1_3 >= v0_1.versionCode) {
                        com.elvishew.xlog.XLog$Log.v("PhoneUtil", "localVersionCode >= DownloadInfo.versionCode remove");
                        v7_1.remove();
                    }
                }
            }
        }
        return;
    }

    public static android.graphics.drawable.Drawable getAppIcon(android.content.Context p2, String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (p2 != null) {
                try {
                    return p2.getPackageManager().getApplicationIcon(p3);
                } catch (Exception v2_1) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getAppIcon: caugth exception. ", v2_1);
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static String getAppName(android.content.Context p3, String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            if (p3 != null) {
                try {
                    Exception v3_6 = p3.getPackageManager();
                    return v3_6.getApplicationLabel(v3_6.getPackageInfo(p4, 0).applicationInfo).toString();
                } catch (Exception v3_3) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getAppVersionCode: caugth exception. ", v3_3);
                    return "";
                }
            } else {
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getAppVersionCode: invalid context.");
                return "";
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getAppVersionCode: invalid pkg name.");
            return "";
        }
    }

    public static String getAppVersion(android.content.Context p3, String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            if (p3 != null) {
                try {
                    return p3.getPackageManager().getPackageInfo(p4, 0).versionName;
                } catch (Exception v3_3) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getAppVersionCode: caugth exception. ", v3_3);
                    return "";
                }
            } else {
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getAppVersionCode: invalid context.");
                return "";
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getAppVersionCode: invalid pkg name.");
            return "";
        }
    }

    public static java.util.List getBlackList(android.content.Context p13)
    {
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        int v12 = 0;
        try {
            org.json.JSONArray v13_3;
            int v6_0 = p13.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/phoneConfig/query"), new String[] {"config"}), "configType=?", new String[] {"appInstallConfig"}), 0);
            try {
                if (v6_0 == 0) {
                    v13_3 = 0;
                    if (v13_3 != null) {
                        if (!android.text.TextUtils.isEmpty(v13_3)) {
                            String v7_6 = new org.json.JSONObject(v13_3);
                            if ((!v7_6.isNull("forbidApplication")) && (v7_6.optString("forbidApplication") != null)) {
                                org.json.JSONArray v13_8 = new org.json.JSONArray(v7_6.optString("forbidApplication"));
                                int v1_2 = v13_8.length();
                                String v7_8 = new StringBuilder("version control getBlackList: black list size=");
                                v7_8.append(v1_2);
                                com.elvishew.xlog.XLog$Log.v("PhoneUtil", v7_8.toString());
                                int v4_2 = 0;
                                while (v4_2 < v1_2) {
                                    String v7_10 = new org.json.JSONObject(v13_8.get(v4_2).toString());
                                    if (!android.text.TextUtils.isEmpty(v7_10.optString("packageName"))) {
                                        v5_1.add(v7_10.optString("packageName"));
                                    }
                                    v4_2++;
                                }
                            }
                            if (v6_0 == 0) {
                            } else {
                                v6_0.close();
                                return v5_1;
                            }
                        } else {
                        }
                    }
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: invalid white black list config. ");
                    if (v6_0 != 0) {
                        v6_0.close();
                    }
                } else {
                    if (v6_0.getCount() != 0) {
                        if (!v6_0.moveToNext()) {
                        } else {
                            v13_3 = v6_0.getString(v6_0.getColumnIndex("config"));
                        }
                    } else {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: white black list config is empty. ");
                        v6_0.close();
                        return v5_1;
                    }
                }
            } catch (Exception v0_3) {
                org.json.JSONArray v13_2 = v0_3;
                v12 = v6_0;
                if (v12 != 0) {
                    try {
                        v12.close();
                    } catch (Exception v0_4) {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: close cs caught exception. ", v0_4);
                    }
                }
                throw v13_2;
            } catch (Exception v0_1) {
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: close cs caught exception. ", v0_1);
            }
            return v5_1;
        } catch (Exception) {
            v6_0 = 0;
            if (v6_0 != 0) {
                try {
                    v6_0.close();
                } catch (Exception v0_5) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: close cs caught exception. ", v0_5);
                }
            }
            return 0;
        } catch (Exception v0_2) {
            v13_2 = v0_2;
        } catch (Exception) {
        }
    }

    public static java.util.List getBlackListWork(android.content.Context p14)
    {
        java.util.ArrayList v6_1 = new java.util.ArrayList();
        int v13 = 0;
        try {
            int v14_7;
            int v7_0 = p14.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.miui.config/config"), new String[] {"JSON"}), 0, 0, 0);
            try {
                if (v7_0 == 0) {
                    v14_7 = 0;
                    if (v14_7 != 0) {
                        if (!android.text.TextUtils.isEmpty(v14_7)) {
                            boolean v8_6 = new org.json.JSONObject(v14_7);
                            if (v8_6.optString("code").equals("10000")) {
                                if (!v8_6.isNull("data")) {
                                    if (v8_6.optString("data") != null) {
                                        int v14_15 = new org.json.JSONObject(v8_6.optString("data"));
                                        if ((v14_15.isNull("forbidApplication")) || (v14_15.optString("forbidApplication") == null)) {
                                            if (v7_0 == 0) {
                                            } else {
                                                v7_0.close();
                                                return v6_1;
                                            }
                                        } else {
                                            org.json.JSONArray v2_5 = new org.json.JSONArray(v14_15.optString("forbidApplication"));
                                            int v14_17 = v2_5.length();
                                            int v1_2 = new StringBuilder("version control getBlackList: black list size=");
                                            v1_2.append(v14_17);
                                            com.elvishew.xlog.XLog$Log.v("PhoneUtil", v1_2.toString());
                                            int v1_4 = 0;
                                            while (v1_4 < v14_17) {
                                                String v5_2 = new org.json.JSONObject(v2_5.get(v1_4).toString());
                                                if (!android.text.TextUtils.isEmpty(v5_2.optString("packageName"))) {
                                                    v6_1.add(v5_2.optString("packageName"));
                                                }
                                                v1_4++;
                                            }
                                        }
                                    } else {
                                    }
                                }
                                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: white black list config data invalid. ");
                                if (v7_0 == 0) {
                                } else {
                                    v7_0.close();
                                    return v6_1;
                                }
                                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: invalid white black list config. ");
                                if (v7_0 != 0) {
                                    v7_0.close();
                                }
                            }
                        } else {
                        }
                    }
                } else {
                    if (v7_0.getCount() != 0) {
                        if (!v7_0.moveToNext()) {
                        } else {
                            v14_7 = v7_0.getString(v7_0.getColumnIndex("JSON"));
                        }
                    } else {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: white black list config is empty. ");
                        v7_0.close();
                        return v6_1;
                    }
                }
            } catch (Exception v0_1) {
                int v14_4 = v0_1;
                v13 = v7_0;
                if (v13 != 0) {
                    try {
                        v13.close();
                    } catch (Exception v0_2) {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: close cs caught exception. ", v0_2);
                    }
                }
                throw v14_4;
            } catch (Exception v0_4) {
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: close cs caught exception. ", v0_4);
            }
            return v6_1;
        } catch (Exception) {
            v7_0 = 0;
            if (v7_0 != 0) {
                try {
                    v7_0.close();
                } catch (Exception v0_3) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackList: close cs caught exception. ", v0_3);
                }
            }
            return 0;
        } catch (Exception v0_5) {
            v14_4 = v0_5;
        } catch (Exception) {
        }
    }

    public static int getBlackWhiteListType(android.content.Context p11)
    {
        String v10 = 0;
        try {
            android.database.Cursor v3_0 = p11.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/phoneConfig/query"), new String[] {"config"}), "configType=?", new String[] {"appInstallConfig"}), 0);
            try {
                if (v3_0 != null) {
                    if (v3_0.getCount() != 0) {
                        if (v3_0.moveToNext()) {
                            v10 = v3_0.getString(v3_0.getColumnIndex("config"));
                        }
                    } else {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: black white config is empty.");
                        try {
                            v3_0.close();
                            return -1;
                        } catch (Exception v0_13) {
                            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_13);
                            return -1;
                        }
                    }
                }
            } catch (Exception v0_8) {
                Exception v11_1 = v0_8;
                v10 = v3_0;
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: caugth exception.", v11_1);
                if (v10 != null) {
                    try {
                        v10.close();
                    } catch (Exception v0_12) {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_12);
                    }
                }
                return -1;
            } catch (Exception v0_7) {
                Exception v11_11 = v0_7;
                v10 = v3_0;
                if (v10 != null) {
                    try {
                        v10.close();
                    } catch (Exception v0_11) {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_11);
                    }
                }
                throw v11_11;
            }
            if (v10 != null) {
                if (!android.text.TextUtils.isEmpty(v10)) {
                    Exception v11_7 = new org.json.JSONObject(v10).optInt("type", -1);
                    if (v3_0 != null) {
                        try {
                            v3_0.close();
                            return v11_7;
                        } catch (Exception v0_5) {
                            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_5);
                        }
                    }
                    return v11_7;
                } else {
                }
            }
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: black white config is invalid.");
            if (v3_0 != null) {
                try {
                    v3_0.close();
                    return -1;
                } catch (Exception v0_6) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_6);
                }
            }
            return -1;
        } catch (Exception v0_1) {
            v11_1 = v0_1;
        } catch (Exception v0_10) {
            v11_11 = v0_10;
        }
    }

    public static int getBlackWhiteListTypeWork(android.content.Context p12)
    {
        String v11 = 0;
        try {
            android.database.Cursor v4_0 = p12.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.miui.config/config"), new String[] {"JSON"}), 0, 0, 0);
            try {
                if (v4_0 != null) {
                    if (v4_0.getCount() != 0) {
                        if (v4_0.moveToNext()) {
                            v11 = v4_0.getString(v4_0.getColumnIndex("JSON"));
                        }
                    } else {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: black white config is empty.");
                        try {
                            v4_0.close();
                            return -1;
                        } catch (Exception v0_5) {
                            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_5);
                            return -1;
                        }
                    }
                }
            } catch (Exception v0_12) {
                Exception v12_4 = v0_12;
                v11 = v4_0;
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: caugth exception.", v12_4);
                if (v11 != null) {
                    try {
                        v11.close();
                    } catch (Exception v0_4) {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_4);
                    }
                }
                return -1;
            } catch (Exception v0_11) {
                Exception v12_1 = v0_11;
                v11 = v4_0;
                if (v11 != null) {
                    try {
                        v11.close();
                    } catch (Exception v0_3) {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_3);
                    }
                }
                throw v12_1;
            }
            if (v11 != null) {
                if (!android.text.TextUtils.isEmpty(v11)) {
                    Exception v12_8 = new org.json.JSONObject(v11);
                    String v5_5 = v12_8.optString("code");
                    if (!v5_5.equals("10000")) {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: black white config res code err. ".concat(v5_5));
                        if (v4_0 != null) {
                            try {
                                v4_0.close();
                                return -1;
                            } catch (Exception v0_7) {
                                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_7);
                            }
                        }
                        return -1;
                    } else {
                        if (!v12_8.isNull("data")) {
                            if (v12_8.optString("data") != null) {
                                Exception v12_14 = new org.json.JSONObject(v12_8.optString("data")).optInt("type", -1);
                                if (v4_0 != null) {
                                    try {
                                        v4_0.close();
                                        return v12_14;
                                    } catch (Exception v0_8) {
                                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_8);
                                    }
                                }
                                return v12_14;
                            } else {
                            }
                        }
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: black white config data is invalid.");
                        if (v4_0 != null) {
                            try {
                                v4_0.close();
                                return -1;
                            } catch (Exception v0_9) {
                                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_9);
                            }
                        }
                        return -1;
                    }
                } else {
                }
            }
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: black white config is invalid.");
            if (v4_0 != null) {
                try {
                    v4_0.close();
                    return -1;
                } catch (Exception v0_10) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_10);
                }
            }
            return -1;
        } catch (Exception v0_6) {
            v12_4 = v0_6;
        } catch (Exception v0_2) {
            v12_1 = v0_2;
        }
    }

    public static int getConfigIntValue(String p1, android.content.Context p2, int p3)
    {
        try {
            return Integer.parseInt(com.yunke.versioncontrol.utils.PhoneUtil.getConfigStringValue(p1, p2, String.valueOf(p3)));
        } catch (String v1_5) {
            String v2_1 = new StringBuilder("parse int error: ");
            v2_1.append(v1_5.getMessage());
            com.elvishew.xlog.XLog$Log.d("PhoneUtil", v2_1.toString());
            return p3;
        }
    }

    public static String getConfigStringValue(String p4, android.content.Context p5, String p6)
    {
        StringBuilder v5_1 = com.yunke.versioncontrol.utils.PhoneUtil.getPhoneConfigInfoFromQyfw(p5);
        if (!android.text.TextUtils.isEmpty(v5_1)) {
            try {
                String v0_7 = new org.json.JSONObject(v5_1);
            } catch (StringBuilder v5_7) {
                Exception v6_1 = v5_7;
                StringBuilder v5_6 = p6;
                B2.a.v(v6_1, new StringBuilder("version control PhoneUtil.getConfigStringValue caught > "), "PhoneUtil", v6_1);
                p6 = v5_6;
                StringBuilder v5_9 = new StringBuilder("getConfigStringValue :");
                v5_9.append(p4);
                v5_9.append(" value:");
                v5_9.append(p6);
                com.elvishew.xlog.XLog$Log.d("PhoneUtil", v5_9.toString());
                return p6;
            }
            if (!v0_7.optString("code").equals("10000")) {
                p6 = v0_7.optString(p4);
                v5_9 = new StringBuilder("getConfigStringValue :");
                v5_9.append(p4);
                v5_9.append(" value:");
                v5_9.append(p6);
                com.elvishew.xlog.XLog$Log.d("PhoneUtil", v5_9.toString());
                return p6;
            } else {
                v5_6 = new org.json.JSONObject(v0_7.optString("data")).optString(p4);
                try {
                    if (!android.text.TextUtils.isEmpty(v5_6)) {
                    } else {
                        v5_9 = new StringBuilder("getConfigStringValue :");
                        v5_9.append(p4);
                        v5_9.append(" value:");
                        v5_9.append(p6);
                        com.elvishew.xlog.XLog$Log.d("PhoneUtil", v5_9.toString());
                        return p6;
                    }
                } catch (Exception v6_1) {
                }
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control PhoneUtil.getConfigStringValue invalid phone config.");
            return p6;
        }
    }

    public static String getDeviceName()
    {
        return android.os.Build.MANUFACTURER;
    }

    public static String getDomainFromEnterprise(android.content.Context p5)
    {
        if (p5 != null) {
            try {
                String v5_1 = p5.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "domain", 0, 0);
            } catch (String v5_3) {
                String v1_5 = new StringBuilder("getDomainFromEnterprise exception: ");
                v1_5.append(v5_3);
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", v1_5.toString(), v5_3);
                return 0;
            }
            if (v5_1 != null) {
                String v5_2 = v5_1.getString("domain");
                String v1_2 = new StringBuilder("getDomainFromEnterprise domain=");
                v1_2.append(v5_2);
                com.elvishew.xlog.XLog$Log.d("PhoneUtil", v1_2.toString());
                if (!android.text.TextUtils.isEmpty(v5_2)) {
                    return v5_2;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static String getForceAppJsonWork(android.content.Context p12)
    {
        String v10 = 0;
        try {
            int v4_0 = p12.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.miui.config/config"), new String[] {"JSON"}), 0, 0, 0);
        } catch (Exception v0_0) {
            Exception v12_1 = v0_0;
            int v4_1 = 0;
            Exception v0_6 = new StringBuilder("getForceAppJson caught > ");
            v0_6.append(v12_1.toString());
            com.elvishew.xlog.XLog$Log.e("VersionControl", v0_6.toString(), v12_1);
            v12_1.printStackTrace();
            if (v10 != null) {
                try {
                    v10.close();
                } catch (Exception v0_10) {
                    com.elvishew.xlog.XLog$Log.e("VersionControl", "getForceAppJson close cs caught exception. ", v0_10);
                }
            }
            v10 = v4_1;
            return v10;
        } catch (Exception v0_8) {
            Exception v12_7 = v0_8;
            if (v10 != null) {
                try {
                    v10.close();
                } catch (Exception v0_9) {
                    com.elvishew.xlog.XLog$Log.e("VersionControl", "getForceAppJson close cs caught exception. ", v0_9);
                }
            }
            throw v12_7;
        }
        if (v4_0 != 0) {
            try {
                if (v4_0.getCount() != 0) {
                    if (v4_0.moveToNext()) {
                        v10 = v4_0.getString(v4_0.getColumnIndex("JSON"));
                        Exception v12_4 = new StringBuilder("white list json =");
                        v12_4.append(v10);
                        com.elvishew.xlog.XLog$Log.v("VersionControl", v12_4.toString());
                    }
                } else {
                    v4_0.close();
                    try {
                        v4_0.close();
                        return 0;
                    } catch (Exception v0_11) {
                        com.elvishew.xlog.XLog$Log.e("VersionControl", "getForceAppJson close cs caught exception. ", v0_11);
                        return 0;
                    }
                }
            } catch (Exception v0_4) {
                v12_1 = v0_4;
                int v11 = v10;
                v10 = v4_0;
                v4_1 = v11;
            } catch (Exception v0_3) {
                v12_7 = v0_3;
                v10 = v4_0;
            }
        }
        if (v4_0 == 0) {
            return v10;
        } else {
            try {
                v4_0.close();
            } catch (Exception v0_2) {
                com.elvishew.xlog.XLog$Log.e("VersionControl", "getForceAppJson close cs caught exception. ", v0_2);
            }
            return v10;
        }
    }

    public static String getIMEI()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.versioncontrol.utils.PhoneUtil.imei)) {
            String v0_2 = com.yunke.versioncontrol.utils.PhoneUtil.getIMEIFromDevice();
            com.yunke.versioncontrol.utils.PhoneUtil.imei = v0_2;
            return v0_2;
        } else {
            return com.yunke.versioncontrol.utils.PhoneUtil.imei;
        }
    }

    public static String getIMEIBySlot(int p7)
    {
        String v5_0 = com.miui.enterprise.sdk.PhoneManager.getInstance().getIMEI(p7);
        StringBuilder v6_0 = new StringBuilder("getIMEIBySlot0 slot:");
        v6_0.append(p7);
        v6_0.append(", imei:");
        v6_0.append(v5_0);
        com.elvishew.xlog.XLog$Log.v("PhoneUtil", v6_0.toString());
        if ((p7 == null) && (android.text.TextUtils.isEmpty(v5_0))) {
            v5_0 = com.miui.enterprise.sdk.DeviceManager.getInstance().getPsno();
            StringBuilder v4_4 = new StringBuilder("getIMEIBySlot1 slot:");
            v4_4.append(p7);
            v4_4.append(", imei:");
            v4_4.append(v5_0);
            com.elvishew.xlog.XLog$Log.v("PhoneUtil", v4_4.toString());
        }
        String v3_3 = new StringBuilder("getIMEIBySlot slot:");
        v3_3.append(p7);
        v3_3.append(", imei:");
        v3_3.append(v5_0);
        com.elvishew.xlog.XLog$Log.v("PhoneUtil", v3_3.toString());
        return v5_0;
    }

    public static String getIMEIFromDevice()
    {
        boolean v0_0 = "PhoneUtil retImei1 1=";
        if (com.yunke.versioncontrol.utils.PhoneUtil.isTablet(com.yunke.versioncontrol.utils.UIUtils.getContext())) {
            android.os.Bundle v5_1 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "getIMEI", 0, 0);
            if (v5_1 != null) {
                android.os.Bundle v5_2 = v5_1.getString("imei", "");
                com.yunke.versioncontrol.utils.PhoneUtil.imei = v5_2;
                if (!android.text.TextUtils.isEmpty(v5_2)) {
                    v0_0 = com.yunke.versioncontrol.utils.PhoneUtil.imei;
                    return v0_0;
                }
            }
            android.os.Bundle v5_5 = new StringBuilder("PhoneUtil imei =");
            v5_5.append(com.yunke.versioncontrol.utils.PhoneUtil.imei);
            com.elvishew.xlog.XLog.d(v5_5.toString());
        }
        if ((!com.yunke.versioncontrol.utils.PhoneUtil.isMoto()) && (!com.yunke.versioncontrol.utils.PhoneUtil.isMeizu())) {
            if ((!com.yunke.versioncontrol.utils.PhoneUtil.isXiaomi()) || (!new java.io.File("/storage/emulated/0/.yunke_log/imei.json").exists())) {
                long v4_14 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/");
                android.os.Bundle v5_11 = new android.os.Bundle();
                StringBuilder v7_2 = new android.os.Bundle();
                v5_11.putInt("slot_id", 0);
                v7_2.putInt("slot_id", 1);
                try {
                    String v3_0;
                    String v2_0;
                    android.os.Bundle v5_12 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(v4_14, "getIMEI", 0, v5_11);
                    long v4_15 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(v4_14, "getIMEI", 0, v7_2);
                    StringBuilder v7_4 = new StringBuilder("PhoneUtil retImei0=");
                    v7_4.append(v5_12);
                    com.elvishew.xlog.XLog.d(v7_4.toString());
                    String v3_4 = new StringBuilder("PhoneUtil retImei1=");
                    v3_4.append(v4_15);
                    com.elvishew.xlog.XLog.d(v3_4.toString());
                } catch (boolean v0_1) {
                    v2_0 = 0;
                    v3_0 = 0;
                    StringBuilder v1_5 = new StringBuilder("contentProvider error:");
                    v1_5.append(v0_1);
                    com.elvishew.xlog.XLog.d(v1_5.toString());
                    if (android.text.TextUtils.isEmpty(v2_0)) {
                        v2_0 = com.yunke.versioncontrol.utils.PhoneUtil.getIMEIBySlot(0);
                    }
                    if (android.text.TextUtils.isEmpty(v3_0)) {
                        v3_0 = com.yunke.versioncontrol.utils.PhoneUtil.getIMEIBySlot(1);
                    }
                    try {
                        if ((!com.yunke.versioncontrol.utils.PhoneUtil.isHONOR()) && (!com.yunke.versioncontrol.utils.PhoneUtil.isHUAWEI())) {
                            if ((android.text.TextUtils.isEmpty(v2_0)) || (android.text.TextUtils.isEmpty(v3_0))) {
                                if (android.text.TextUtils.isEmpty(v2_0)) {
                                    if (android.text.TextUtils.isEmpty(v3_0)) {
                                        return 0;
                                    }
                                } else {
                                }
                            } else {
                                if (Long.parseLong(v2_0) <= Long.parseLong(v3_0)) {
                                }
                            }
                            return v3_0;
                        }
                    } catch (Exception) {
                    }
                    return v2_0;
                }
                if (v5_12 == null) {
                    v2_0 = 0;
                } else {
                    v2_0 = v5_12.getString("imei", "");
                }
                if (v4_15 == 0) {
                    v3_0 = 0;
                } else {
                    try {
                        v3_0 = v4_15.getString("imei", "");
                    } catch (boolean v0_1) {
                        v3_0 = 0;
                    }
                    long v4_1 = new StringBuilder("PhoneUtil retImei0 0=");
                    v4_1.append(v2_0);
                    com.elvishew.xlog.XLog.d(v4_1.toString());
                    StringBuilder v1_3 = new StringBuilder(v0_0);
                    v1_3.append(v3_0);
                    com.elvishew.xlog.XLog.d(v1_3.toString());
                }
                try {
                } catch (boolean v0_1) {
                }
            } else {
                return com.yunke.versioncontrol.utils.PhoneUtil.getMotoImei();
            }
        } else {
            return com.yunke.versioncontrol.utils.PhoneUtil.getMotoImei();
        }
    }

    public static String getInstallWhiteBlackConfig(android.content.Context p10)
    {
        String v9 = 0;
        try {
            int v3_0 = p10.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/phoneConfig/query"), new String[] {"config"}), "configType=?", new String[] {"appInstallConfig"}), 0);
        } catch (Exception v0_2) {
            Exception v10_2 = v0_2;
            v3_0 = 0;
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: caugth exception.", v10_2);
            if (v3_0 == 0) {
                return v9;
            } else {
                v3_0.close();
                return v9;
            }
            if (v3_0 == 0) {
                return v9;
            } else {
                v3_0.close();
                return v9;
            }
        } catch (Exception v0_1) {
            Exception v10_1 = v0_1;
            if (v9 != null) {
                try {
                    v9.close();
                } catch (Exception v0_9) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_9);
                }
            }
            throw v10_1;
        } catch (Exception v0_10) {
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: close cs caught exception.", v0_10);
            return v9;
        }
        if (v3_0 != 0) {
            if (v3_0.getCount() == 0) {
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getBlackWhiteListType: black white config is empty.");
            }
            if (v3_0.moveToNext()) {
                v9 = v3_0.getString(v3_0.getColumnIndex("config"));
            }
        }
    }

    public static String getModel()
    {
        return android.os.Build.MODEL;
    }

    public static String getMotoImei()
    {
        try {
            StringBuilder v2_5 = com.yunke.versioncontrol.utils.FileUtils.readContentFromFile(new java.io.File("/storage/emulated/0/.yunke_log/imei.json"));
        } catch (Exception v0_1) {
            B2.a.v(v0_1, new StringBuilder("getMotoImei caught > "), "PhoneUtil", v0_1);
            return "";
        }
        if (!android.text.TextUtils.isEmpty(v2_5)) {
            StringBuilder v2_0 = new org.json.JSONObject(v2_5).optString("imei", "");
            if (android.text.TextUtils.isEmpty(v2_0)) {
                return v2_0;
            } else {
                com.yunke.versioncontrol.VersionApp.mSharedPrefUtil.putString("imei", v2_0);
                return v2_0;
            }
        } else {
            return "";
        }
    }

    public static java.util.List getOverseasThirdApp(String p8)
    {
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        Exception v8_1 = new org.json.JSONArray(new org.json.JSONObject(p8).optString("forceOverseasApplication"));
        String v3_0 = v8_1.length();
        if (v3_0 > null) {
            String v4_1 = new StringBuilder("version control getOverseasThirdApp: size=");
            v4_1.append(v3_0);
            com.elvishew.xlog.XLog$Log.v("VersionControl", v4_1.toString());
            int v1_2 = 0;
            while (v1_2 < v3_0) {
                String v4_3 = new org.json.JSONObject(v8_1.get(v1_2).toString());
                String v5_3 = new com.yunke.versioncontrol.model.DownloadInfo();
                v5_3.pkg = v4_3.optString("packageName");
                v5_3.title = v4_3.optString("applicationName");
                v5_3.url = v4_3.optString("fileUrl");
                v5_3.version = v4_3.optString("version");
                v5_3.versionCode = ((long) v4_3.optInt("versionCode"));
                v5_3.md5 = v4_3.optString("md5");
                if (android.text.TextUtils.isEmpty(v5_3.pkg)) {
                    String v4_15 = new StringBuilder();
                    v4_15.append("version control getOverseasThirdApp: invalid app ");
                    v4_15.append(v5_3.pkg);
                    com.elvishew.xlog.XLog$Log.e("VersionControl", v4_15.toString());
                } else {
                    if (!android.text.TextUtils.isEmpty(v5_3.url)) {
                        v5_3.apkType = 2;
                        String v4_11 = new StringBuilder();
                        v4_11.append("version control getOverseasThirdApp: add app ");
                        v4_11.append(v5_3.toString());
                        com.elvishew.xlog.XLog$Log.v("VersionControl", v4_11.toString());
                        v2_1.add(v5_3);
                    } else {
                    }
                }
                v1_2++;
            }
            return v2_1;
        } else {
            return v2_1;
        }
    }

    public static long getPackageVersionCode(android.content.Context p3, String p4)
    {
        try {
            long v3_6 = p3.getPackageManager().getPackageInfo(p4, 4096);
        } catch (long v3_4) {
            int v4_2 = new StringBuilder("getPackageVersionCode caught > ");
            v4_2.append(v3_4.toString());
            com.elvishew.xlog.XLog$Log.d("PhoneUtil", v4_2.toString(), v3_4);
            return -1;
        }
        if (v3_6 != 0) {
            if (android.os.Build$VERSION.SDK_INT < 28) {
                return ((long) v3_6.versionCode);
            } else {
                return F.a.b(v3_6);
            }
        } else {
            return -1;
        }
    }

    public static String getPhoneConfigInfoFromQyfw(android.content.Context p4)
    {
        try {
            Exception v0_1 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "getPhoneConfig", 0, 0);
        } catch (Exception v0_2) {
            B2.a.v(v0_2, new StringBuilder("getPhoneConfigInfoFromQyfw caught > "), "PhoneUtil", v0_2);
            return "";
        }
        if (v0_1 != null) {
            return v0_1.getString("config", "");
        } else {
            return 0;
        }
    }

    public static String getProcessName()
    {
        if (android.os.Build$VERSION.SDK_INT < 28) {
            return com.yunke.versioncontrol.utils.PhoneUtil.getProcessNameOld();
        } else {
            return com.bumptech.glide.load.resource.a.l();
        }
    }

    private static String getProcessNameOld()
    {
        try {
            String v1_1 = Class.forName("android.app.ActivityThread", 0, android.app.Application.getClassLoader()).getDeclaredMethod("currentProcessName", 0);
            v1_1.setAccessible(1);
            String v1_2 = v1_1.invoke(0, 0);
        } catch (Throwable) {
            return 0;
        }
        if (!(v1_2 instanceof String)) {
            return 0;
        } else {
            return ((String) v1_2);
        }
    }

    public static String getSysTemDevice()
    {
        String v0_2 = com.yunke.versioncontrol.utils.PhoneUtil.getSystemProInfo("ro.product.marketname");
        if (android.text.TextUtils.isEmpty(v0_2)) {
            v0_2 = com.yunke.versioncontrol.utils.PhoneUtil.getSystemProInfo("ro.vivo.market.name");
        }
        if (android.text.TextUtils.isEmpty(v0_2)) {
            v0_2 = com.yunke.versioncontrol.utils.PhoneUtil.getSystemProInfo("ro.oppo.market.name");
        }
        if (android.text.TextUtils.isEmpty(v0_2)) {
            v0_2 = com.yunke.versioncontrol.utils.PhoneUtil.getSystemProInfo("ro.oppo.market.enname");
        }
        if (android.text.TextUtils.isEmpty(v0_2)) {
            String v0_5 = new StringBuilder();
            v0_5.append(com.yunke.versioncontrol.utils.PhoneUtil.getDeviceName());
            v0_5.append(" ");
            v0_5.append(com.yunke.versioncontrol.utils.PhoneUtil.getTemDevice());
            v0_2 = v0_5.toString();
        }
        return v0_2;
    }

    public static String getSystemProInfo(String p3)
    {
        try {
            String v0_2 = Class.forName("android.os.SystemProperties");
            return ((String) v0_2.getMethod("get", new Class[] {String})).invoke(v0_2, new Object[] {p3})));
        } catch (String v3_4) {
            com.elvishew.xlog.XLog$Log.e("getSystemProInfo", v3_4.toString());
            return "";
        }
    }

    public static String getTemDevice()
    {
        return com.yunke.versioncontrol.utils.PhoneUtil.getSystemProInfo("ro.product.model");
    }

    public static java.util.List getThirdApp(String p11)
    {
        java.util.ArrayList v1_2 = new StringBuilder("version control getThirdApp: ");
        v1_2.append(p11);
        com.elvishew.xlog.XLog$Log.v("VersionControl", v1_2.toString());
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        Exception v11_2 = new org.json.JSONArray(new org.json.JSONObject(p11).optString("forceApplication"));
        String v3_3 = v11_2.length();
        if (v3_3 > null) {
            String v4_2 = new StringBuilder("version control getThirdApp: size=");
            v4_2.append(v3_3);
            com.elvishew.xlog.XLog$Log.v("VersionControl", v4_2.toString());
            int v0_2 = 0;
            while (v0_2 < v3_3) {
                String v4_4 = new org.json.JSONObject(v11_2.get(v0_2).toString());
                String v5_3 = v4_4.optString("packageName");
                String v6_1 = v4_4.optString("applicationName");
                String v7_1 = v4_4.optString("url");
                String v8_1 = v4_4.optString("versionName");
                if (!android.text.TextUtils.isEmpty(v7_1)) {
                    int v9_2 = v4_4.optInt("versionCode");
                    String v4_5 = v4_4.optString("md5");
                    com.yunke.versioncontrol.model.DownloadInfo v10_2 = new com.yunke.versioncontrol.model.DownloadInfo();
                    v10_2.pkg = v5_3;
                    v10_2.title = v6_1;
                    v10_2.url = v7_1;
                    v10_2.versionCode = ((long) v9_2);
                    v10_2.version = v8_1;
                    v10_2.md5 = v4_5;
                    v10_2.apkType = 1;
                    String v4_8 = new StringBuilder();
                    v4_8.append("version control getThirdApp: add app ");
                    v4_8.append(v10_2.toString());
                    com.elvishew.xlog.XLog$Log.v("VersionControl", v4_8.toString());
                    v1_1.add(v10_2);
                } else {
                    String v4_11 = new StringBuilder();
                    v4_11.append("version control getThirdApp: invalid url. app ");
                    v4_11.append(v5_3);
                    com.elvishew.xlog.XLog$Log.e("VersionControl", v4_11.toString());
                }
                v0_2++;
            }
            return v1_1;
        } else {
            return v1_1;
        }
    }

    public static String getVersion()
    {
        return android.os.Build$VERSION.RELEASE;
    }

    public static java.util.List getWhiteList(android.content.Context p14)
    {
        java.util.ArrayList v6_1 = new java.util.ArrayList();
        int v13 = 0;
        try {
            org.json.JSONArray v14_7;
            int v7_0 = p14.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/phoneConfig/query"), new String[] {"config"}), "configType=?", new String[] {"appInstallConfig"}), 0);
            try {
                if (v7_0 == 0) {
                    v14_7 = 0;
                    if (v14_7 != null) {
                        if (!android.text.TextUtils.isEmpty(v14_7)) {
                            org.json.JSONObject v8_6 = new org.json.JSONObject(v14_7);
                            int v9_1 = 0;
                            if ((!v8_6.isNull("allowApplication")) && (v8_6.optString("allowApplication") != null)) {
                                org.json.JSONArray v14_12 = new org.json.JSONArray(v8_6.optString("allowApplication"));
                                boolean v2_8 = v14_12.length();
                                boolean v11_10 = new StringBuilder("version control getWhiteList: allow application size=");
                                v11_10.append(v2_8);
                                com.elvishew.xlog.XLog$Log.v("PhoneUtil", v11_10.toString());
                                String v5_3 = 0;
                                while (v5_3 < v2_8) {
                                    boolean v11_5 = new org.json.JSONObject(v14_12.get(v5_3).toString());
                                    if (!android.text.TextUtils.isEmpty(v11_5.optString("packageName"))) {
                                        v6_1.add(v11_5.optString("packageName"));
                                    }
                                    v5_3++;
                                }
                            }
                            if ((!v8_6.isNull("forceApplication")) && (v8_6.optString("forceApplication") != null)) {
                                org.json.JSONArray v14_16 = new org.json.JSONArray(v8_6.optString("forceApplication"));
                                String v1_8 = v14_16.length();
                                boolean v2_10 = new StringBuilder();
                                v2_10.append("version control getWhiteList: force application size=");
                                v2_10.append(v1_8);
                                com.elvishew.xlog.XLog$Log.v("PhoneUtil", v2_10.toString());
                                boolean v2_5 = 0;
                                while (v2_5 < v1_8) {
                                    String v5_1 = new org.json.JSONObject(v14_16.get(v2_5).toString());
                                    if (!android.text.TextUtils.isEmpty(v5_1.optString("packageName"))) {
                                        v6_1.add(v5_1.optString("packageName"));
                                    }
                                    v2_5++;
                                }
                            }
                            if ((!v8_6.isNull("componentApplication")) && (v8_6.optString("componentApplication") != null)) {
                                org.json.JSONArray v14_20 = new org.json.JSONArray(v8_6.optString("componentApplication"));
                                int v0_1 = v14_20.length();
                                String v1_2 = new StringBuilder();
                                v1_2.append("version control getWhiteList: component application size=");
                                v1_2.append(v0_1);
                                com.elvishew.xlog.XLog$Log.v("PhoneUtil", v1_2.toString());
                                while (v9_1 < v0_1) {
                                    String v1_5 = new org.json.JSONObject(v14_20.get(v9_1).toString());
                                    if (!android.text.TextUtils.isEmpty(v1_5.optString("packageName"))) {
                                        v6_1.add(v1_5.optString("packageName"));
                                    }
                                    v9_1++;
                                }
                            }
                            if (v7_0 == 0) {
                            } else {
                                v7_0.close();
                                return v6_1;
                            }
                        } else {
                        }
                    }
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: invalid white black list config. ");
                    if (v7_0 != 0) {
                        v7_0.close();
                    }
                } else {
                    if (v7_0.getCount() != 0) {
                        if (!v7_0.moveToNext()) {
                        } else {
                            v14_7 = v7_0.getString(v7_0.getColumnIndex("config"));
                        }
                    } else {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: white black list config is empty. ");
                        v7_0.close();
                        return v6_1;
                    }
                }
            } catch (int v0_2) {
                org.json.JSONArray v14_4 = v0_2;
                v13 = v7_0;
                if (v13 != 0) {
                    try {
                        v13.close();
                    } catch (int v0_3) {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: close cs caught exception. ", v0_3);
                    }
                }
                throw v14_4;
            } catch (int v0_5) {
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: close cs caught exception. ", v0_5);
            }
            return v6_1;
        } catch (Exception) {
            v7_0 = 0;
            if (v7_0 != 0) {
                try {
                    v7_0.close();
                } catch (int v0_4) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: close cs caught exception. ", v0_4);
                }
            }
            return 0;
        } catch (int v0_6) {
            v14_4 = v0_6;
        } catch (Exception) {
        }
    }

    public static java.util.List getWhiteListWork(android.content.Context p15)
    {
        java.util.ArrayList v7_1 = new java.util.ArrayList();
        int v14 = 0;
        try {
            int v15_10;
            int v8_1 = p15.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.miui.config/config"), new String[] {"JSON"}), 0, 0, 0);
            try {
                if (v8_1 == 0) {
                    v15_10 = 0;
                    if (v15_10 != 0) {
                        if (!android.text.TextUtils.isEmpty(v15_10)) {
                            int v9_7 = new org.json.JSONObject(v15_10);
                            if (v9_7.optString("code").equals("10000")) {
                                if (!v9_7.isNull("data")) {
                                    if (v9_7.optString("data") != null) {
                                        int v15_18 = new org.json.JSONObject(v9_7.optString("data"));
                                        int v9_0 = 0;
                                        if ((!v15_18.isNull("allowApplication")) && (v15_18.optString("allowApplication") != null)) {
                                            int v3_7 = new org.json.JSONArray(v15_18.optString("allowApplication"));
                                            boolean v2_7 = v3_7.length();
                                            boolean v11_9 = new StringBuilder("version control getWhiteList: allow application size=");
                                            v11_9.append(v2_7);
                                            com.elvishew.xlog.XLog$Log.v("PhoneUtil", v11_9.toString());
                                            String v6_3 = 0;
                                            while (v6_3 < v2_7) {
                                                boolean v11_5 = new org.json.JSONObject(v3_7.get(v6_3).toString());
                                                if (!android.text.TextUtils.isEmpty(v11_5.optString("packageName"))) {
                                                    v7_1.add(v11_5.optString("packageName"));
                                                }
                                                v6_3++;
                                            }
                                        }
                                        if ((!v15_18.isNull("forceApplication")) && (v15_18.optString("forceApplication") != null)) {
                                            boolean v2_11 = new org.json.JSONArray(v15_18.optString("forceApplication"));
                                            org.json.JSONArray v1_6 = v2_11.length();
                                            int v3_9 = new StringBuilder();
                                            v3_9.append("version control getWhiteList: force application size=");
                                            v3_9.append(v1_6);
                                            com.elvishew.xlog.XLog$Log.v("PhoneUtil", v3_9.toString());
                                            int v3_1 = 0;
                                            while (v3_1 < v1_6) {
                                                String v6_1 = new org.json.JSONObject(v2_11.get(v3_1).toString());
                                                if (!android.text.TextUtils.isEmpty(v6_1.optString("packageName"))) {
                                                    v7_1.add(v6_1.optString("packageName"));
                                                }
                                                v3_1++;
                                            }
                                        }
                                        if ((v15_18.isNull("componentApplication")) || (v15_18.optString("componentApplication") == null)) {
                                            if (v8_1 == 0) {
                                            } else {
                                                v8_1.close();
                                                return v7_1;
                                            }
                                        } else {
                                            org.json.JSONArray v1_4 = new org.json.JSONArray(v15_18.optString("componentApplication"));
                                            int v15_3 = v1_4.length();
                                            String v0_2 = new StringBuilder();
                                            v0_2.append("version control getWhiteList: component application size=");
                                            v0_2.append(v15_3);
                                            com.elvishew.xlog.XLog$Log.v("PhoneUtil", v0_2.toString());
                                            while (v9_0 < v15_3) {
                                                String v0_5 = new org.json.JSONObject(v1_4.get(v9_0).toString());
                                                if (!android.text.TextUtils.isEmpty(v0_5.optString("packageName"))) {
                                                    v7_1.add(v0_5.optString("packageName"));
                                                }
                                                v9_0++;
                                            }
                                        }
                                    } else {
                                    }
                                }
                                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: white black list config data invalid. ");
                                if (v8_1 == 0) {
                                } else {
                                    v8_1.close();
                                    return v7_1;
                                }
                                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: invalid white black list config. ");
                                if (v8_1 != 0) {
                                    v8_1.close();
                                }
                            }
                        } else {
                        }
                    }
                } else {
                    if (v8_1.getCount() != 0) {
                        if (!v8_1.moveToNext()) {
                        } else {
                            v15_10 = v8_1.getString(v8_1.getColumnIndex("JSON"));
                        }
                    } else {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: white black list config is empty. ");
                        v8_1.close();
                        return v7_1;
                    }
                }
            } catch (String v0_7) {
                int v15_7 = v0_7;
                v14 = v8_1;
                if (v14 != 0) {
                    try {
                        v14.close();
                    } catch (String v0_8) {
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: close cs caught exception. ", v0_8);
                    }
                }
                throw v15_7;
            } catch (String v0_10) {
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: close cs caught exception. ", v0_10);
            }
            return v7_1;
        } catch (Exception) {
            v8_1 = 0;
            if (v8_1 != 0) {
                try {
                    v8_1.close();
                } catch (String v0_9) {
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "version control getWhiteList: close cs caught exception. ", v0_9);
                }
            }
            return 0;
        } catch (String v0_11) {
            v15_7 = v0_11;
        } catch (Exception) {
        }
    }

    public static void grantYunkeHelperAccessibility(android.content.Context p3)
    {
        try {
            com.miui.enterprise.sdk.ApplicationManager.getInstance().enableAccessibilityService(new android.content.ComponentName("com.yunke.helper", "com.yunke.helper.accessibility.MainService"), 1);
            return;
        } catch (String v0_4) {
            B2.a.v(v0_4, new StringBuilder("version control set yunke helper accessibility caught > "), "VersionControl", v0_4);
            return;
        } catch (String v0_1) {
            StringBuilder v1_1 = new StringBuilder("version control set yunke helper accessibility error caught > ");
            v1_1.append(v0_1.toString());
            com.elvishew.xlog.XLog$Log.e("VersionControl", v1_1.toString());
            return;
        }
    }

    public static void installApkByPath(android.content.Context p9, String p10)
    {
        if (p9 != null) {
            if (!android.text.TextUtils.isEmpty(p10)) {
                String v7_1 = new StringBuilder("installApkByPath: 开始安装，文件路径: ");
                v7_1.append(p10);
                com.elvishew.xlog.XLog$Log.d("PhoneUtil", v7_1.toString());
                java.io.File v5_2 = new java.io.File(p10);
                if (v5_2.exists()) {
                    if (v5_2.canRead()) {
                        long v3_0 = v5_2.length();
                        if (v3_0 >= 1024) {
                            android.content.ComponentName v10_15 = new StringBuilder("installApkByPath: 文件大小: ");
                            v10_15.append(v3_0);
                            v10_15.append(" bytes");
                            com.elvishew.xlog.XLog$Log.d("PhoneUtil", v10_15.toString());
                            android.content.ComponentName v10_18 = new StringBuilder();
                            v10_18.append(p9.getApplicationContext().getPackageName());
                            v10_18.append(".fileprovider");
                            android.content.ComponentName v10_20 = androidx.core.content.FileProvider.getUriForFile(p9, v10_18.toString(), v5_2);
                            if (v10_20 != null) {
                                String v1_5 = new StringBuilder("installApkByPath: FileProvider URI: ");
                                v1_5.append(v10_20);
                                com.elvishew.xlog.XLog$Log.d("PhoneUtil", v1_5.toString());
                                android.content.Intent v0_11 = new android.content.Intent("android.intent.action.VIEW");
                                v0_11.setDataAndType(v10_20, "application/vnd.android.package-archive");
                                v0_11.setFlags(268435457);
                                if (v0_11.resolveActivity(p9.getPackageManager()) != null) {
                                    p9.startActivity(v0_11);
                                    com.elvishew.xlog.XLog$Log.d("PhoneUtil", "installApkByPath: 已启动系统安装界面");
                                    return;
                                } else {
                                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", "installApkByPath: 没有应用可以处理安装 Intent");
                                    return;
                                }
                            } else {
                                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "installApkByPath: FileProvider.getUriForFile 返回 null，请检查 AndroidManifest.xml 中的 FileProvider 配置");
                                return;
                            }
                        } else {
                            String v9_11 = new StringBuilder("installApkByPath: APK 文件大小异常（太小）: ");
                            v9_11.append(v3_0);
                            v9_11.append(" bytes");
                            com.elvishew.xlog.XLog$Log.e("PhoneUtil", v9_11.toString());
                            return;
                        }
                    } else {
                        String v9_14 = new StringBuilder("installApkByPath: APK 文件不可读: ");
                        v9_14.append(p10);
                        com.elvishew.xlog.XLog$Log.e("PhoneUtil", v9_14.toString());
                        return;
                    }
                } else {
                    String v9_17 = new StringBuilder("installApkByPath: APK 文件不存在: ");
                    v9_17.append(p10);
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", v9_17.toString());
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.e("PhoneUtil", "installApkByPath: filePath is empty");
                return;
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", "installApkByPath: context is null");
            return;
        }
    }

    public static void installPackageRoot(android.content.Context p2, com.yunke.versioncontrol.model.DownloadInfo p3, String p4)
    {
        com.yunke.versioncontrol.utils.PhoneUtil.installExecutor.execute(new com.yunke.versioncontrol.utils.a(p4, p3, 1));
        return;
    }

    public static void installPackageVO(com.yunke.versioncontrol.model.DownloadInfo p9, String p10)
    {
        if ((p9 != null) && (!android.text.TextUtils.isEmpty(p9.pkg))) {
            Thread v9_6 = 1;
            long v1_11 = 0;
            while (v9_6 <= 3) {
                try {
                    long v1_1 = new StringBuilder();
                    v1_1.append("installPackageVO apkPath:");
                    v1_1.append(p10);
                    v1_1.append(", submit attempt:");
                    v1_1.append(v9_6);
                    com.elvishew.xlog.XLog$Log.v("PhoneUtil", v1_1.toString());
                    long v1_4 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/");
                    String v4_3 = new android.os.Bundle();
                    v4_3.putString("apk_path", p10);
                    com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(v1_4, "installPackage", 0, v4_3);
                } catch (long v1_5) {
                    String v4_4 = v1_5.toString();
                    long v5_4 = new StringBuilder("installPackageVO submit err(attempt ");
                    v5_4.append(v9_6);
                    v5_4.append("/3): ");
                    v5_4.append(v1_5);
                    com.elvishew.xlog.XLog$Log.e("PhoneUtil", v5_4.toString());
                    if (v9_6 < 3) {
                        com.yunke.versioncontrol.utils.PhoneUtil.startEnterpriseService();
                        long v1_8 = new StringBuilder("installPackageVO wake enterprise service, wait ");
                        v1_8.append((com.yunke.versioncontrol.utils.PhoneUtil.VO_SUBMIT_RETRY_WAIT_MS / 1000));
                        v1_8.append("s ...");
                        com.elvishew.xlog.XLog$Log.v("PhoneUtil", v1_8.toString());
                        try {
                            Thread.sleep(com.yunke.versioncontrol.utils.PhoneUtil.VO_SUBMIT_RETRY_WAIT_MS);
                        } catch (InterruptedException) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    v9_6++;
                    v1_11 = v4_4;
                }
            }
            Thread v9_3 = new StringBuilder("installPackageVO submit failed after 3 attempts: ");
            v9_3.append(v1_11);
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", v9_3.toString());
        }
        return;
    }

    public static boolean isHONOR()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("HONOR");
    }

    public static boolean isHUAWEI()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("HUAWEI");
    }

    public static boolean isIgnoringBatteryOptimizations(android.content.Context p1, String p2)
    {
        return ((android.os.PowerManager) p1.getSystemService("power")).isIgnoringBatteryOptimizations(p2);
    }

    public static boolean isMeizu()
    {
        if (!android.os.Build.MANUFACTURER.equalsIgnoreCase("meizu")) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isMobile()
    {
        int v0_5 = ((android.net.ConnectivityManager) com.yunke.versioncontrol.VersionApp.getContext().getSystemService("connectivity")).getActiveNetworkInfo();
        if (v0_5 != 0) {
            if (v0_5.getType() != 0) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean isMoto()
    {
        int v0_0 = android.os.Build.MANUFACTURER;
        if ((!v0_0.equalsIgnoreCase("motorola")) && (!v0_0.equalsIgnoreCase("Lenovo"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isNetworkAvailable(android.content.Context p3)
    {
        try {
            int v3_7 = ((android.net.ConnectivityManager) p3.getApplicationContext().getSystemService("connectivity"));
        } catch (int v3_1) {
            String v1_1 = new StringBuilder("isNetworkAvailable cause error: ");
            v1_1.append(v3_1);
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", v1_1.toString());
            return 0;
        }
        if (v3_7 == 0) {
            return 0;
        } else {
            int v3_8 = v3_7.getActiveNetworkInfo();
            if ((v3_8 == 0) || (!v3_8.isAvailable())) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public static boolean isNewXiaoMiEnterpriseService(android.content.Context p7)
    {
        if (com.yunke.versioncontrol.utils.PhoneUtil.isXiaomi()) {
            if (com.yunke.versioncontrol.utils.PhoneUtil.isRoot()) {
                if (com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(p7, "com.yunke.enterprisep.service") < 2100) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                if (com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(p7, "com.yunke.enterprisep.miui") < 2100) {
                    return 0;
                } else {
                    return 1;
                }
            }
        }
        return 0;
    }

    public static boolean isOppo()
    {
        int v0_0 = android.os.Build.MANUFACTURER;
        boolean v1_1 = v0_0.equalsIgnoreCase("oppo");
        boolean v2_1 = v0_0.equalsIgnoreCase("realme");
        boolean v3_1 = v0_0.equalsIgnoreCase("oneplus");
        String v4_1 = new StringBuilder("Build.MANUFACTURER:");
        v4_1.append(v0_0);
        com.elvishew.xlog.XLog$Log.d("PhoneUtil", v4_1.toString());
        if ((!v1_1) && ((!v2_1) && (!v3_1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isPDA()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("S357");
    }

    public static boolean isPackageInstalled(android.content.Context p1, String p2)
    {
        try {
            if (p1.getPackageManager().getPackageInfo(p2, 4096) == null) {
                return 0;
            } else {
                return 1;
            }
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    public static final boolean isPkgInstalled(android.content.Context p2, String p3)
    {
        try {
            if (p2.getPackageManager().getPackageInfo(p3, 4096) != null) {
                return 1;
            } else {
                return 0;
            }
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    public static boolean isRoot()
    {
        return new java.io.File("/storage/emulated/0/.yunke_log/imei.json").exists();
    }

    public static boolean isTablet(android.content.Context p4)
    {
        int v0_1;
        if ((p4.getResources().getConfiguration().screenLayout & 15) != 4) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        int v4_5;
        if ((p4.getResources().getConfiguration().screenLayout & 15) != 3) {
            v4_5 = 0;
        } else {
            v4_5 = 1;
        }
        if ((v0_1 == 0) && (v4_5 == 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isVivo()
    {
        if (!android.os.Build.MANUFACTURER.equalsIgnoreCase("vivo")) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isXiaomi()
    {
        if (!"xiaomi".equalsIgnoreCase(android.os.Build.MANUFACTURER)) {
            return 0;
        } else {
            return 1;
        }
    }

    private static synthetic void lambda$installPackageRoot$0(com.yunke.versioncontrol.model.DownloadInfo p2)
    {
        com.elvishew.xlog.XLog$Log.v("PhoneUtil", "installPackageRoot success");
        if ((p2 != null) && ((p2.path != null) && (p2.name != null))) {
            p2.currentState = 103;
            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().notifyInstallResult(p2);
        }
        return;
    }

    private static synthetic void lambda$installPackageRoot$1(String p3, com.yunke.versioncontrol.model.DownloadInfo p4)
    {
        com.elvishew.xlog.XLog$Log.e("PhoneUtil", "installPackageRoot failed: pm install 命令执行失败");
        StringBuilder v0_2 = new StringBuilder("installPackageRoot: 失败的 APK 路径: ");
        v0_2.append(p3);
        com.elvishew.xlog.XLog$Log.e("PhoneUtil", v0_2.toString());
        if ((p4 != null) && ((p4.path != null) && (p4.name != null))) {
            p4.currentState = 104;
            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().notifyInstallResult(p4);
            com.yunke.versioncontrol.download.DownUtil.increaseFailCount(p4);
        }
        return;
    }

    private static synthetic void lambda$installPackageRoot$2(String p6, com.yunke.versioncontrol.model.DownloadInfo p7)
    {
        String v0_1 = new java.io.File(p6);
        if (v0_1.exists()) {
            String v1_3 = new StringBuilder("installPackageRoot: 准备安装的APK路径: ");
            v1_3.append(p6);
            com.elvishew.xlog.XLog$Log.d("PhoneUtil", v1_3.toString());
            String v0_2 = v0_1.length();
            D.a v3_1 = new StringBuilder("installPackageRoot: APK文件大小: ");
            v3_1.append(v0_2);
            v3_1.append(" bytes");
            com.elvishew.xlog.XLog$Log.d("PhoneUtil", v3_1.toString());
            D.a v3_4 = new D.a(p7, 9);
            com.yunke.versioncontrol.utils.a v4_4 = new com.yunke.versioncontrol.utils.a(p6, p7, 0);
            com.yunke.versioncontrol.utils.RootUtils.execRootCommand("settings put global verifier_verify_adb_installs 0\n");
            String v7_3 = new StringBuilder(" cat ");
            v7_3.append(p6);
            v7_3.append(" | pm install --user 0 -S ");
            v7_3.append(v0_2);
            String v6_2 = v7_3.toString();
            String v7_5 = new StringBuilder("installPackageRoot: 执行命令: ");
            v7_5.append(v6_2);
            com.elvishew.xlog.XLog$Log.d("PhoneUtil", v7_5.toString());
            com.yunke.versioncontrol.utils.RootUtils.execRootCommand(v6_2, v3_4, v4_4);
            return;
        } else {
            String v7_8 = new StringBuilder("installPackageRoot: APK 文件不存在: ");
            v7_8.append(p6);
            com.elvishew.xlog.XLog$Log.e("PhoneUtil", v7_8.toString());
            return;
        }
    }

    public static void startEnterpriseService()
    {
        com.yunke.versioncontrol.utils.PhoneUtil.startService(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep.service", "com.service.PhoneService", 268435456);
        return;
    }

    public static void startMiuiEnterpriseService()
    {
        com.yunke.versioncontrol.utils.PhoneUtil.startService(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep.miui", "com.service.PhoneService", 268435456);
        return;
    }

    public static void startService(android.content.Context p1, String p2, String p3, int p4)
    {
        try {
            android.content.ComponentName v0_1 = new android.content.ComponentName(p2, p3);
            StringBuilder v2_3 = new android.content.Intent();
            v2_3.setComponent(v0_1);
            v2_3.setFlags(p4);
            p1.startForegroundService(v2_3);
            return;
        } catch (Exception v1_1) {
            B2.a.v(v1_1, new StringBuilder("startService caught > "), "VersionControl", v1_1);
            return;
        }
    }

    public static void startYunkeHelperService(android.content.Context p3)
    {
        try {
            StringBuilder v0_3 = new android.content.ComponentName("com.wxz.service", "com.wxz.service.service.ForegroundService");
            String v1_4 = new android.content.Intent();
            v1_4.setComponent(v0_3);
            v1_4.setFlags(268435456);
            p3.startService(v1_4);
            return;
        } catch (Exception v3_1) {
            B2.a.v(v3_1, new StringBuilder("startYunkeHelperService caught > "), "VersionControl", v3_1);
            return;
        }
    }

    public static void startYunkeHelperServiceNew(android.content.Context p3)
    {
        try {
            StringBuilder v0_3 = new android.content.ComponentName("com.nirenr.talkman", "com.little.easy.helper.service.ForegroundService");
            String v1_4 = new android.content.Intent();
            v1_4.setComponent(v0_3);
            v1_4.setFlags(268435456);
            p3.startService(v1_4);
            return;
        } catch (Exception v3_1) {
            B2.a.v(v3_1, new StringBuilder("startYunkeHelperService caught > "), "VersionControl", v3_1);
            return;
        }
    }

    public static void startYunkeHelperServiceNew2(android.content.Context p3)
    {
        try {
            StringBuilder v0_3 = new android.content.ComponentName("com.nirenr.talkman", "com.nirenr.talkman.service.ForegroundService");
            String v1_4 = new android.content.Intent();
            v1_4.setComponent(v0_3);
            v1_4.setFlags(268435456);
            p3.startService(v1_4);
            return;
        } catch (Exception v3_1) {
            B2.a.v(v3_1, new StringBuilder("startYunkeHelperService caught > "), "VersionControl", v3_1);
            return;
        }
    }

    private static void waitForUninstall(String p2, long p3)
    {
        long v0_1 = (System.currentTimeMillis() + p3);
        while (System.currentTimeMillis() < v0_1) {
            if (com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), p2)) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException) {
                    Thread.currentThread().interrupt();
                    return;
                }
            } else {
                return;
            }
        }
        long v3_8 = new StringBuilder("waitForUninstall timeout for pkg: ");
        v3_8.append(p2);
        com.elvishew.xlog.XLog$Log.w("PhoneUtil", v3_8.toString());
        return;
    }
}
