package com.yunke.versioncontrol.utils;
public class AppLogUpdateUtils {
    private static final String TAG = "com.yunke.versioncontrol.utils.AppLogUpdateUtils";
    public static String YUNKE_LOG = "/.yunke_log/";
    public static int netReq = 0;
    public static String sdPath = "/storage/emulated/0";

    public AppLogUpdateUtils()
    {
        return;
    }

    public static synthetic void access$000()
    {
        com.yunke.versioncontrol.utils.AppLogUpdateUtils.compressTheFolderAndUpload();
        return;
    }

    public static synthetic String access$100()
    {
        return com.yunke.versioncontrol.utils.AppLogUpdateUtils.TAG;
    }

    private static void compressTheFolderAndUpload()
    {
        com.yunke.versioncontrol.utils.AppLogUpdateUtils.updatelogWithFile();
        return;
    }

    private static String getLastSegmentToZip(String p2)
    {
        String v2_3 = p2.replaceAll("/+$", "");
        String v2_4 = v2_3.substring((v2_3.lastIndexOf(47) + 1));
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append(java.io.File.separator);
        v0_2.append(v2_4);
        v0_2.append(".zip");
        return v0_2.toString();
    }

    public static void qidongLogUpdate()
    {
        com.yunke.versioncontrol.utils.AppLogUpdateUtils.startAdbLogMIUIService(com.yunke.versioncontrol.utils.UIUtils.getContext());
        com.yunke.versioncontrol.utils.AppLogUpdateUtils.startPowerService(com.yunke.versioncontrol.utils.UIUtils.getContext());
        return;
    }

    private static boolean shouldSkipUpload(String p1)
    {
        if ((!android.text.TextUtils.isEmpty(p1)) && (!p1.contains(".nomedia"))) {
            return 0;
        } else {
            return 1;
        }
    }

    private static void startAdbLogMIUIService(android.content.Context p4)
    {
        try {
            String v0_3 = new android.content.ComponentName("com.yunke.versioncontrol", "com.yunke.versioncontrol.log.MiuiLogService");
            android.content.Intent v1_2 = new android.content.Intent();
            v1_2.putExtra("from", "yunke_enterprisep");
            v1_2.setComponent(v0_3);
            v1_2.setFlags(268435456);
            p4.startService(v1_2);
            return;
        } catch (String v4_1) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.AppLogUpdateUtils.TAG, v4_1.toString());
            return;
        }
    }

    private static void startPowerService(android.content.Context p3)
    {
        try {
            String v0_2 = new android.content.ComponentName("com.android.settings", "com.android.settings.fuelgauge.MyPowerService");
            android.content.Intent v1_2 = new android.content.Intent();
            v1_2.setFlags(268435456);
            v1_2.setComponent(v0_2);
            p3.startService(v1_2);
            return;
        } catch (String v3_1) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.AppLogUpdateUtils.TAG, v3_1.toString());
            return;
        }
    }

    private static void updateFilePath(String p3)
    {
        String v0_4 = org.bouncycastle.asn1.cmc.a.e(com.yunke.versioncontrol.utils.AppLogUpdateUtils.sdPath, p3, new StringBuilder());
        StringBuilder v1_5 = new StringBuilder();
        v1_5.append(com.yunke.versioncontrol.utils.AppLogUpdateUtils.sdPath);
        v1_5.append(com.yunke.versioncontrol.utils.AppLogUpdateUtils.getLastSegmentToZip(p3));
        StringBuilder v1_0 = v1_5.toString();
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (new java.io.File(v0_4).exists()) {
                if (p3.contains("/")) {
                    com.yunke.versioncontrol.utils.AppLogUpdateUtils.zipFileScre(v0_4, v1_0);
                }
                return;
            } else {
                StringBuilder v1_3 = new StringBuilder("打印目录");
                v1_3.append(v0_4);
                v1_3.append("不存在");
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.AppLogUpdateUtils.TAG, v1_3.toString());
                return;
            }
        } else {
            com.yunke.versioncontrol.utils.AppLogUpdateUtils.zipFileScre(v0_4, v1_0);
            return;
        }
    }

    public static void updateLog(String p18, String p19, String p20, String p21)
    {
        if (!com.yunke.versioncontrol.utils.AppLogUpdateUtils.shouldSkipUpload(p21)) {
            java.util.Map v6 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccount(com.yunke.versioncontrol.utils.UIUtils.getContext());
            String v5_1 = ((String) v6.get("imei"));
            java.util.HashMap v7_0 = com.yunke.versioncontrol.utils.PhoneUtil.getVersion();
            java.util.HashMap v8_0 = com.yunke.versioncontrol.utils.PhoneUtil.checkMIUI();
            int v9_0 = com.yunke.versioncontrol.utils.PhoneUtil.getSysTemDevice();
            com.yunke.versioncontrol.utils.AppLogUpdateUtils$2 v11_1 = ((String) v6.get("userId"));
            String v12_2 = ((String) v6.get("company"));
            java.util.HashMap v13_1 = new java.util.HashMap();
            v13_1.put("type", p18);
            v13_1.put("function", p19);
            v13_1.put("level", p20);
            v13_1.put("imei", v5_1);
            v13_1.put("sysVersion", v7_0);
            v13_1.put("platVersion", v8_0);
            v13_1.put("baseVersion", v9_0);
            v13_1.put("linuxVersion", "");
            java.util.HashMap v8_2 = new java.util.HashMap();
            String v4_7 = new java.io.File(p21);
            if (v4_7.length() > 0) {
                if (v4_7.length() <= 314572800) {
                    v8_2.put("systemFile", v4_7);
                } else {
                    com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.AppLogUpdateUtils.TAG, "文件大于300MB 禁止上传");
                    return;
                }
            }
            v13_1.put("userId", v11_1);
            if (android.text.TextUtils.isEmpty(v12_2)) {
                v13_1.put("companyCode", "yunkecn");
            } else {
                v13_1.put("companyCode", v12_2);
            }
            com.yunke.versioncontrol.net.OkHttpHelper.postByOkhttpUtils("https://ykphone.yunkecn.com/yunkeCellPhone/capture_log/sendLog", v6, v13_1, v8_2, 0, 600, new com.yunke.versioncontrol.utils.AppLogUpdateUtils$2(p18, p19, p20, p21));
            return;
        } else {
            return;
        }
    }

    private static void updatelogWithFile()
    {
        com.yunke.versioncontrol.utils.AppLogUpdateUtils.zipUploadFolder(com.yunke.versioncontrol.utils.AppLogUpdateUtils.YUNKE_LOG);
        return;
    }

    public static void zipAndUpdate()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.utils.AppLogUpdateUtils$1());
        return;
    }

    public static void zipFileScre(String p9, String p10)
    {
        com.yunke.versioncontrol.utils.AppLogUpdateUtils$3 v1_1 = new com.yunke.versioncontrol.utils.AppLogUpdateUtils$3(p10, p9);
        if ((o2.g.A(p9)) && (o2.g.A(p10))) {
            int v0_1 = new u2.i();
            v0_1.a = 8;
            v0_1.c = 0;
            v0_1.d = -1;
            v0_1.e = -1;
            v0_1.f = java.util.TimeZone.getDefault();
            v0_1.a = 8;
            v0_1.b = 5;
            B1.c v4_3 = new java.io.File(p10);
            java.util.Timer v3_3 = new q2.a();
            v3_3.a = v4_3.getPath();
            v3_3.b = 2;
            v2.a v10_4 = new v2.a();
            v10_4.a = 0;
            v10_4.b = 0;
            v10_4.c = 0;
            v10_4.d = 0;
            v3_3.d = v10_4;
            v3_3.e = 1;
            B1.c v4_7 = new java.io.File(p9);
            if (!v4_7.isDirectory()) {
                v3_3.a(v4_7, v0_1);
            } else {
                v3_3.b(v4_7, v0_1);
            }
            B1.d.a.obtainMessage(100, v1_1).sendToTarget();
            java.util.Timer v3_5 = new java.util.Timer();
            v3_5.schedule(new B1.c(v10_4, v1_1, v3_5), 0, 300);
            return;
        } else {
            v1_1.onFinish(0);
            return;
        }
    }

    private static void zipUploadFolder(String p8)
    {
        String v8_2 = org.bouncycastle.asn1.cmc.a.e(com.yunke.versioncontrol.utils.AppLogUpdateUtils.sdPath, p8, new StringBuilder());
        String v0_7 = new java.io.File(v8_2);
        if (v0_7.exists()) {
            String v0_2 = v0_7.list();
            if (v0_2.length != 0) {
                int v1_1 = v0_2.length;
                int v2_0 = 0;
                while (v2_0 < v1_1) {
                    String v3_0 = v0_2[v2_0];
                    if (!com.yunke.versioncontrol.utils.AppLogUpdateUtils.shouldSkipUpload(v3_0)) {
                        String v4_1 = B2.a.m(v8_2, v3_0);
                        String v5_1 = new StringBuilder();
                        v5_1.append(com.yunke.versioncontrol.utils.AppLogUpdateUtils.sdPath);
                        v5_1.append(com.yunke.versioncontrol.utils.AppLogUpdateUtils.getLastSegmentToZip(v3_0));
                        String v3_2 = v5_1.toString();
                        String v6_2 = new StringBuilder("zipUploadFolder: src=");
                        v6_2.append(v4_1);
                        v6_2.append(" zip=");
                        v6_2.append(v3_2);
                        com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.utils.AppLogUpdateUtils.TAG, v6_2.toString());
                        com.yunke.versioncontrol.utils.AppLogUpdateUtils.zipFileScre(v4_1, v3_2);
                    }
                    v2_0++;
                }
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.AppLogUpdateUtils.TAG, "日志提交成功。。。 success ");
                return;
            } else {
                int v1_4 = new StringBuilder("zipUploadFolder: no folder in ");
                v1_4.append(v8_2);
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.AppLogUpdateUtils.TAG, v1_4.toString());
                return;
            }
        } else {
            int v1_6 = new StringBuilder("zipUploadFolder: no file in ");
            v1_6.append(v8_2);
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.AppLogUpdateUtils.TAG, v1_6.toString());
            return;
        }
    }
}
