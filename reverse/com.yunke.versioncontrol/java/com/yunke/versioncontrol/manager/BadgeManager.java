package com.yunke.versioncontrol.manager;
public class BadgeManager {
    private static final String TAG = "BadgeManagerVers";
    private static volatile String sCachedLaunchClassName;

    public BadgeManager()
    {
        return;
    }

    private static String getLaunchClassNameCached(android.content.Context p1)
    {
        android.content.ComponentName v0_0 = com.yunke.versioncontrol.manager.BadgeManager.sCachedLaunchClassName;
        if (v0_0 == null) {
            try {
                String v1_6 = p1.getPackageManager().getLaunchIntentForPackage(p1.getPackageName());
            } catch (String v1_1) {
                v1_1.printStackTrace();
                return 0;
            }
            if ((v1_6 == null) || (v1_6.getComponent() == null)) {
                return 0;
            } else {
                String v1_4 = v1_6.getComponent().getClassName();
                com.yunke.versioncontrol.manager.BadgeManager.sCachedLaunchClassName = v1_4;
                return v1_4;
            }
        } else {
            return v0_0;
        }
    }

    public static void resetBadgeCount(android.content.Context p1, int p2)
    {
        com.yunke.versioncontrol.manager.BadgeManager.setBadgeCount(p1, 0, p2);
        return;
    }

    public static void setBadgeCount(android.content.Context p2, int p3, int p4)
    {
        int v0 = 0;
        if (p3 > null) {
            v0 = Math.max(0, Math.min(p3, 99));
        }
        String v3_7 = android.os.Build.MANUFACTURER;
        if (!v3_7.equalsIgnoreCase("xiaomi")) {
            if (!v3_7.toLowerCase().contains("OPPO")) {
                if (!v3_7.toLowerCase().contains("vivo")) {
                    if (!v3_7.toLowerCase().contains("huawei")) {
                        String v3_3 = android.os.Build.BRAND;
                        if ((!v3_3.equals("Huawei")) && (!v3_3.equals("HONOR"))) {
                            com.elvishew.xlog.XLog$Log.d("BadgeManagerVers", "dont know device");
                            return;
                        }
                    }
                    com.yunke.versioncontrol.manager.BadgeManager.setHuaweiBadge(p2, v0);
                    return;
                } else {
                    com.yunke.versioncontrol.manager.BadgeManager.setBadgeOfVIVO(p2, v0);
                    return;
                }
            } else {
                com.yunke.versioncontrol.manager.BadgeManager.setBadgeOfOPPO(p2, v0);
                return;
            }
        } else {
            com.yunke.versioncontrol.manager.BadgeManager.setBadgeOfMIUI(p2, v0, p4);
            return;
        }
    }

    private static void setBadgeOfMIUI(android.content.Context p9, int p10, int p11)
    {
        String v0_6 = new android.app.NotificationChannel("com.yunke.versioncontrol.notification_channel.id", "com.yunke.versioncontrol.notification_channel.name", 2);
        android.app.NotificationManager v2_3 = ((android.app.NotificationManager) p9.getSystemService("notification"));
        String v3_0 = p9.getString(2131755042);
        String v4_1 = p9.getString(2131755201);
        Object v5_1 = new D.q(p9, v0_6.getId());
        v5_1.e = D.q.b(v3_0);
        v5_1.f = D.q.b(v4_1);
        v5_1.l.icon = p11;
        String v0_5 = v5_1.a();
        try {
            Object v5_4 = v0_5.getClass().getDeclaredField("extraNotification").get(v0_5);
            v5_4.getClass().getDeclaredMethod("setMessageCount", new Class[] {Integer.TYPE})).invoke(v5_4, new Object[] {Integer.valueOf(p10)}));
        } catch (String v0_7) {
            v0_7.printStackTrace();
            v0_5 = new android.app.Notification$Builder(p9, "com.yunke.versioncontrol.notification_channel.id").setSmallIcon(p11).setContentTitle(v3_0).setContentText(v4_1).setNumber(p10).build();
        }
        if (p10 <= null) {
            v2_3.cancel(210);
        } else {
            v2_3.notify(210, v0_5);
        }
        return;
    }

    public static void setBadgeOfMadMode(android.content.Context p2, int p3, String p4, String p5)
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.BADGE_COUNT_UPDATE");
        v0_1.putExtra("badge_count", p3);
        v0_1.putExtra("badge_count_package_name", p4);
        v0_1.putExtra("badge_count_class_name", p5);
        p2.sendBroadcast(v0_1);
        return;
    }

    private static void setBadgeOfOPPO(android.content.Context p3, int p4)
    {
        try {
            android.os.Bundle v0_1 = new android.os.Bundle();
            v0_1.putInt("app_badge_count", p4);
            p3.getContentResolver().call(android.net.Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", String.valueOf(p4), v0_1);
            return;
        } catch (Exception v3_1) {
            v3_1.printStackTrace();
            return;
        }
    }

    private static void setBadgeOfVIVO(android.content.Context p3, int p4)
    {
        try {
            android.content.Intent v0_1 = new android.content.Intent("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
            v0_1.putExtra("packageName", p3.getPackageName());
            String v1_3 = com.yunke.versioncontrol.manager.BadgeManager.getLaunchClassNameCached(p3);
        } catch (Exception v3_1) {
            v3_1.printStackTrace();
            return;
        }
        if (v1_3 != null) {
            v0_1.putExtra("className", v1_3);
            v0_1.putExtra("notificationNum", p4);
            p3.sendBroadcast(v0_1);
            return;
        } else {
            return;
        }
    }

    public static void setHuaweiBadge(android.content.Context p3, int p4)
    {
        try {
            android.os.Bundle v0_1 = new android.os.Bundle();
            v0_1.putString("package", p3.getPackageName());
            String v1_3 = com.yunke.versioncontrol.manager.BadgeManager.getLaunchClassNameCached(p3);
        } catch (android.content.ContentResolver v3_2) {
            v3_2.printStackTrace();
            return;
        }
        if (v1_3 != null) {
            v0_1.putString("class", v1_3);
            v0_1.putInt("badgenumber", p4);
            p3.getContentResolver().call(android.net.Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", 0, v0_1);
            return;
        } else {
            return;
        }
    }
}
