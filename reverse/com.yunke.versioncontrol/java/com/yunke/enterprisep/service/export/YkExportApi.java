package com.yunke.enterprisep.service.export;
public class YkExportApi {
    public static final String TAG = "YkExportApi";
    private static String sEnterprisePackageName;
    private static android.net.Uri sEnterpriseUri;
    private static final com.yunke.enterprise.service.common.scheduler.YkHandlerThread sThread;
    private static final java.util.HashMap sWakeUpCache;

    static YkExportApi()
    {
        com.yunke.enterprisep.service.export.YkExportApi.sThread = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread("YkExportApi");
        com.yunke.enterprisep.service.export.YkExportApi.sWakeUpCache = new java.util.HashMap();
        return;
    }

    public YkExportApi()
    {
        return;
    }

    public static bridge synthetic void a(android.content.Context p0, String p1, boolean p2)
    {
        com.yunke.enterprisep.service.export.YkExportApi.wakeUpPackageInner(p0, p1, p2);
        return;
    }

    public static String getEnterprisePackageName(android.content.Context p2)
    {
        StringBuilder v0_0 = com.yunke.enterprisep.service.export.YkExportApi.sEnterprisePackageName;
        if (v0_0 == null) {
            try {
                String v2_4 = p2.getPackageManager().resolveContentProvider("com.yunke.enterprisep.service.provider.EnterpriseProvider", 0);
            } catch (String v2_5) {
                B2.a.C(v2_5, new StringBuilder("getEnterpriseUri cause exception: "), "YkExportApi");
                return com.yunke.enterprisep.service.export.YkExportApi.sEnterprisePackageName;
            }
            if (v2_4 == null) {
                return com.yunke.enterprisep.service.export.YkExportApi.sEnterprisePackageName;
            } else {
                com.yunke.enterprisep.service.export.YkExportApi.sEnterprisePackageName = v2_4.packageName;
                return com.yunke.enterprisep.service.export.YkExportApi.sEnterprisePackageName;
            }
        } else {
            return v0_0;
        }
    }

    public static android.net.Uri getEnterpriseUri(android.content.Context p2)
    {
        StringBuilder v0_0 = com.yunke.enterprisep.service.export.YkExportApi.sEnterpriseUri;
        if (v0_0 == null) {
            try {
                android.net.Uri v2_5 = p2.getPackageManager().resolveContentProvider("com.yunke.enterprisep.service.provider.EnterpriseProvider", 0);
            } catch (android.net.Uri v2_6) {
                B2.a.C(v2_6, new StringBuilder("getEnterpriseUri cause exception: "), "YkExportApi");
                return com.yunke.enterprisep.service.export.YkExportApi.sEnterpriseUri;
            }
            if (v2_5 == null) {
                return com.yunke.enterprisep.service.export.YkExportApi.sEnterpriseUri;
            } else {
                com.yunke.enterprisep.service.export.YkExportApi.sEnterpriseUri = com.yunke.enterprisep.service.export.YkExportApi.getURI(v2_5.packageName);
                return com.yunke.enterprisep.service.export.YkExportApi.sEnterpriseUri;
            }
        } else {
            return v0_0;
        }
    }

    public static com.yunke.enterprise.service.common.scheduler.YkHandlerThread getThread()
    {
        return com.yunke.enterprisep.service.export.YkExportApi.sThread;
    }

    private static android.net.Uri getURI(String p2)
    {
        StringBuilder v0_1 = new StringBuilder("content://");
        v0_1.append(p2);
        v0_1.append(".provider.export.authority.MAIN");
        return android.net.Uri.parse(v0_1.toString());
    }

    public static boolean isActivityInfoExists(android.content.Context p1, android.content.Intent p2)
    {
        try {
            if (p1.getPackageManager().resolveActivity(p2, 0) == null) {
                return 0;
            } else {
                return 1;
            }
        } catch (Throwable) {
            return 0;
        }
    }

    public static boolean isAppInstallEnabled(android.content.Context p1, String p2)
    {
        return com.yunke.enterprisep.service.export.YkExportApi.isAppInstallEnabled(p1, p2, 0);
    }

    public static boolean isAppInstallEnabled(android.content.Context p3, String p4, com.yunke.enterprisep.service.export.InstallCallback p5)
    {
        String v0_1 = new com.yunke.enterprisep.service.export.YkExportApi$1(p5);
        try {
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putParcelable("extra_key_messenger", v0_1.getContentObserver());
            int v3_2 = p3.getContentResolver().call(com.yunke.enterprisep.service.export.YkExportApi.getURI(p4), "method_install_enabled", 0, v1_1);
        } catch (int v3_3) {
            B2.a.C(v3_3, new StringBuilder("call cause exception: "), "YkExportApi");
            return 1;
        }
        if ((v3_2 == 0) || (!v3_2.getBoolean("extra_boolean"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isPackageInfoExists(android.content.Context p1, String p2)
    {
        try {
            if (p1.getPackageManager().getPackageInfo(p2, 0) == null) {
                return 0;
            } else {
                return 1;
            }
        } catch (Throwable) {
            return 0;
        }
    }

    public static boolean isServiceInfoExists(android.content.Context p1, android.content.Intent p2)
    {
        try {
            if (p1.getPackageManager().resolveService(p2, 0) == null) {
                return 0;
            } else {
                return 1;
            }
        } catch (Throwable) {
            return 0;
        }
    }

    public static boolean registerCompObserver(android.content.Context p0, com.yunke.enterprisep.service.export.YkCompObserver$InnerCompObserver p1)
    {
        return com.yunke.enterprisep.service.export.usage.CompRegister.registerCompObserver(p0, p1);
    }

    public static boolean registerPackageNameObserver(android.content.Context p0, com.yunke.enterprisep.service.export.YkCompObserver$InnerPackageObserver p1)
    {
        return com.yunke.enterprisep.service.export.usage.PackageRegister.registerPackageNameObserver(p0, p1);
    }

    public static boolean startActivity(android.content.Context p0, android.content.Intent p1)
    {
        try {
            p0.startActivity(p1);
        } catch (Throwable) {
        }
        return 0;
    }

    public static void unregisterCompObserver(android.content.Context p0, com.yunke.enterprisep.service.export.YkCompObserver$InnerCompObserver p1)
    {
        com.yunke.enterprisep.service.export.usage.CompRegister.unregisterCompObserver(p0, p1);
        return;
    }

    public static void unregisterPackageNameObserver(android.content.Context p0, com.yunke.enterprisep.service.export.YkCompObserver$InnerPackageObserver p1)
    {
        com.yunke.enterprisep.service.export.usage.PackageRegister.unregisterPackageNameObserver(p0, p1);
        return;
    }

    public static void wakeUpPackage(android.content.Context p2, String p3)
    {
        com.yunke.enterprisep.service.export.YkExportApi.sThread.post(new com.yunke.enterprisep.service.export.YkExportApi$2(p2, p3));
        return;
    }

    public static void wakeUpPackage(android.content.Context p2, String p3, boolean p4)
    {
        com.yunke.enterprisep.service.export.YkExportApi.sThread.post(new com.yunke.enterprisep.service.export.YkExportApi$3(p2, p3, p4));
        return;
    }

    private static void wakeUpPackageInner(android.content.Context p11, String p12, boolean p13)
    {
        java.util.HashMap v3_3 = new StringBuilder("wakeUpPackageInner: ");
        v3_3.append(p12);
        com.elvishew.xlog.XLog$Log.i("YkExportApi", v3_3.toString());
        java.util.HashMap v3_0 = 0;
        try {
            if (com.yunke.enterprise.service.common.AppUtils.isAppInstalled(p11, p12)) {
                if (p11.getContentResolver().call(com.yunke.enterprisep.service.export.YkExportApi.getURI(p12), "method_alive_status", 0, new android.os.Bundle()) == null) {
                    String v6_7 = new StringBuilder("wakeUpPackageInner: ");
                    v6_7.append(p12);
                    v6_7.append(" alive: ");
                    v6_7.append(v3_0);
                    com.elvishew.xlog.XLog$Log.i("YkExportApi", v6_7.toString());
                    if (v3_0 == null) {
                        java.util.HashMap v3_2 = com.yunke.enterprisep.service.export.YkExportApi.sWakeUpCache;
                        int v4_4 = ((Boolean) v3_2.get(p12));
                        if ((v4_4 == 0) || ((!v4_4.booleanValue()) || (p13 == null))) {
                            try {
                                int v4_7 = new StringBuilder();
                                v4_7.append(p12);
                                v4_7.append(".export.action.WAKEUP");
                                android.content.Intent v13_6 = new android.content.Intent(v4_7.toString());
                                v13_6.addCategory("android.intent.category.DEFAULT");
                                v13_6.setFlags(268435456);
                                v13_6.setPackage(p12);
                            } catch (String v11_4) {
                                try {
                                    android.content.Intent v13_2 = new StringBuilder("wakeup cause exception: ");
                                    v13_2.append(v11_4.getMessage());
                                    com.elvishew.xlog.XLog$Log.e("YkExportApi", v13_2.toString());
                                    com.yunke.enterprisep.service.export.YkExportApi.sWakeUpCache.put(p12, Boolean.TRUE);
                                } catch (String v11_8) {
                                    com.yunke.enterprisep.service.export.YkExportApi.sWakeUpCache.put(p12, Boolean.TRUE);
                                    throw v11_8;
                                }
                            }
                            if (!com.yunke.enterprisep.service.export.YkExportApi.isActivityInfoExists(p11, v13_6)) {
                                if (android.text.TextUtils.equals(p12, "com.yunke.phonebridge")) {
                                    android.content.Intent v13_10 = com.yunke.enterprisep.service.export.YkExportApi.isPackageInfoExists(p11, "com.yunke.callrecord");
                                    String v6_11 = com.yunke.enterprisep.service.export.YkExportApi.isPackageInfoExists(p11, "com.yunke.aioutbound");
                                    String v7_6 = com.yunke.enterprisep.service.export.YkExportApi.isServiceInfoExists(p11, new android.content.Intent("com.yunke.module_auxiliary.service.CallingService"));
                                    StringBuilder v8_4 = new StringBuilder("callrecordInstalled: ");
                                    v8_4.append(v13_10);
                                    v8_4.append(" aioutboundInstalled: ");
                                    v8_4.append(v6_11);
                                    v8_4.append(" serviceEnabled: ");
                                    v8_4.append(v7_6);
                                    com.elvishew.xlog.XLog$Log.i("YkExportApi", v8_4.toString());
                                    if ((v13_10 != null) || ((v6_11 != null) || (v7_6 != null))) {
                                        android.content.Intent v13_12 = new android.content.Intent();
                                        v13_12.setComponent(new android.content.ComponentName(com.yunke.enterprisep.service.export.YkExportApi.getEnterprisePackageName(p11), "com.yunke.enterprisep.service.activity.TransparentActivity1"));
                                        v13_12.setFlags(268435456);
                                        if (com.yunke.enterprisep.service.export.YkExportApi.isActivityInfoExists(p11, v13_12)) {
                                            com.yunke.enterprisep.service.export.YkExportApi.startActivity(p11, v13_12);
                                            String v11_2 = new StringBuilder("wakeUpPackageInner finish: ");
                                            v11_2.append(p12);
                                            com.elvishew.xlog.XLog$Log.i("YkExportApi", v11_2.toString());
                                        }
                                    }
                                }
                                v3_2.put(p12, Boolean.TRUE);
                            } else {
                                com.yunke.enterprisep.service.export.YkExportApi.startActivity(p11, v13_6);
                                v3_2.put(p12, Boolean.TRUE);
                                return;
                            }
                        }
                    }
                } else {
                    v3_0 = 1;
                }
            } else {
            }
        } catch (String v6_5) {
            B2.a.C(v6_5, new StringBuilder("call cause exception: "), "YkExportApi");
        }
        return;
    }
}
