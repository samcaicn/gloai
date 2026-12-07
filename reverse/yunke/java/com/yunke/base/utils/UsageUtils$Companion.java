package com.yunke.base.utils;
public final class UsageUtils$Companion {

    private UsageUtils$Companion()
    {
        return;
    }

    public synthetic UsageUtils$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    private final String getEventTypeDescription(int p2)
    {
        switch (p2) {
            case 0:
                return "NONE";
            case 1:
                return "MOVE_TO_FOREGROUND";
            case 2:
                return "MOVE_TO_BACKGROUND";
            case 3:
                return "END_OF_DAY";
            case 4:
                return "CONTINUE_PREVIOUS_DAY";
            case 5:
                return "CONFIGURATION_CHANGE";
            case 6:
                return "SYSTEM_INTERACTION";
            case 7:
                return "USER_INTERACTION";
            case 8:
                return "SHORTCUT_INVOCATION";
            case 9:
                return "CHOOSER_ACTION";
            case 10:
                return "NOTIFICATION_SEEN";
            case 11:
                return "STANDBY_BUCKET_CHANGED";
            case 12:
                return "NOTIFICATION_INTERRUPTION";
            case 13:
                return "SLICE_PINNED_PRIV";
            case 14:
                return "SLICE_PINNED";
            case 15:
                return "SCREEN_INTERACTIVE";
            case 16:
                return "SCREEN_NON_INTERACTIVE";
            case 17:
                return "KEYGUARD_SHOWN";
            case 18:
                return "KEYGUARD_HIDDEN";
            case 19:
                return "FOREGROUND_SERVICE_START";
            case 20:
                return "FOREGROUND_SERVICE_STOP";
            case 21:
            case 22:
            case 25:
            default:
                String v1_24 = new StringBuilder;
                v1_24();
                v1_24.append("UNKNOWN(");
                v1_24.append(p2);
                v1_24.append(")");
                return v1_24.toString();
            case 23:
                return "ACTIVITY_STOPPED";
            case 24:
                return "ACTIVITY_DESTROYED";
            case 26:
                return "DEVICE_SHUTDOWN";
            case 27:
                return "DEVICE_STARTUP";
            case 28:
                return "USER_UNLOCKED";
        }
    }

    public static synthetic java.util.List getForegroundAppSwitchEvents$default(com.yunke.base.utils.UsageUtils$Companion p0, android.content.Context p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = com.android.lib.base.utils.b.a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p1, "getAppContext(...)");
        }
        return p0.getForegroundAppSwitchEvents(p1);
    }

    public static synthetic java.util.List getUsageEventsInLast5Minutes$default(com.yunke.base.utils.UsageUtils$Companion p0, android.content.Context p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = com.android.lib.base.utils.b.a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p1, "getAppContext(...)");
        }
        return p0.getUsageEventsInLast5Minutes(p1);
    }

    public static synthetic java.util.List getUsageEventsInTimeRange$default(com.yunke.base.utils.UsageUtils$Companion p6, android.content.Context p7, long p8, long p10, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = com.android.lib.base.utils.b.a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p7, "getAppContext(...)");
        }
        return p6.getUsageEventsInTimeRange(p7, p8, p10);
    }

    public static synthetic java.util.List getUserInteractionEvents$default(com.yunke.base.utils.UsageUtils$Companion p0, android.content.Context p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = com.android.lib.base.utils.b.a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p1, "getAppContext(...)");
        }
        return p0.getUserInteractionEvents(p1);
    }

    public static synthetic boolean hasUsageStatsPermission$default(com.yunke.base.utils.UsageUtils$Companion p0, android.content.Context p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = com.android.lib.base.utils.b.a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p1, "getAppContext(...)");
        }
        return p0.hasUsageStatsPermission(p1);
    }

    private final java.util.List parseUsageEvents(android.app.usage.UsageEvents p10)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        while (p10.hasNextEvent()) {
            int v1_1 = new android.app.usage.UsageEvents$Event();
            p10.getNextEvent(v1_1);
            String v3 = v1_1.getPackageName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "getPackageName(...)");
            String v4_1 = v1_1.getClassName();
            if (v4_1 == null) {
                v4_1 = "";
            }
            v0_1.add(new com.yunke.base.utils.UsageUtils$a(v3, v4_1, v1_1.getEventType(), v1_1.getTimeStamp(), this.getEventTypeDescription(v1_1.getEventType())));
        }
        java.util.List v9_1 = new com.yunke.base.utils.UsageUtils$Companion$a;
        v9_1();
        return kotlin.collections.CollectionsKt___CollectionsKt.y0(v0_1, v9_1);
    }

    public final String formatTimestamp(long p8)
    {
        String v7_0 = java.util.Calendar.getInstance();
        v7_0.setTimeInMillis(p8);
        Integer v0 = Integer.valueOf(v7_0.get(1));
        Integer.valueOf((v7_0.get(2) + 1));
        Integer.valueOf(v7_0.get(5));
        Integer.valueOf(v7_0.get(11));
        Integer.valueOf(v7_0.get(12));
        Integer.valueOf(v7_0.get(13));
        String v7_4 = String.format("%04d-%02d-%02d %02d:%02d:%02d.%03d", java.util.Arrays.copyOf(new Object[] {v0, Integer.valueOf(v7_0.get(14))}), 7));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "format(...)");
        return v7_4;
    }

    public final java.util.List getForegroundAppSwitchEvents(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        java.util.Iterator v4_1 = this.getUsageEventsInLast5Minutes(p5);
        java.util.ArrayList v5_2 = new java.util.ArrayList();
        java.util.Iterator v4_2 = v4_1.iterator();
        while (v4_2.hasNext()) {
            Object v0_1 = v4_2.next();
            int v1_1 = ((com.yunke.base.utils.UsageUtils$a) v0_1);
            if ((v1_1.b() == 1) || (v1_1.b() == 2)) {
                v5_2.add(v0_1);
            }
        }
        return v5_2;
    }

    public final java.util.List getUsageEventsInLast5Minutes(android.content.Context p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        if (this.hasUsageStatsPermission(p10)) {
            String v10_2;
            String v10_1 = p10.getSystemService("usagestats");
            if (!(v10_1 instanceof android.app.usage.UsageStatsManager)) {
                v10_2 = 0;
            } else {
                v10_2 = ((android.app.usage.UsageStatsManager) v10_1);
            }
            if (v10_2 != null) {
                timber.log.Timber$b v4_0 = System.currentTimeMillis();
                try {
                    String v10_3 = v10_2.queryEvents((v4_0 - ((long) 180000)), v4_0);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_3);
                    java.util.List v9_1 = this.parseUsageEvents(v10_3);
                    String v10_4 = v9_1.iterator();
                } catch (Exception) {
                    Object[] v0_1 = new Object[0];
                    timber.log.Timber.a.v("UsageUtils").r("查询UsageEvents失败", v0_1);
                    return kotlin.collections.o.j();
                }
                while (v10_4.hasNext()) {
                    String v1_6 = ((com.yunke.base.utils.UsageUtils$a) v10_4.next());
                    timber.log.Timber$b v4_2 = timber.log.Timber.a.v("UsageUtils");
                    Object[] v5_1 = com.yunke.base.utils.UsageUtils.Companion.formatTimestamp(v1_6.f());
                    String v6_3 = v1_6.e();
                    String v7 = v1_6.a();
                    String v1_7 = v1_6.c();
                    StringBuilder v8_1 = new StringBuilder();
                    v8_1.append(v5_1);
                    v8_1.append(" : ");
                    v8_1.append(v6_3);
                    v8_1.append(",");
                    v8_1.append(v7);
                    v8_1.append(",");
                    v8_1.append(v1_7);
                    Object[] v5_3 = new Object[0];
                    v4_2.a(v8_1.toString(), v5_3);
                }
                return v9_1;
            } else {
                Object[] v0_2 = new Object[0];
                timber.log.Timber.a.v("UsageUtils").r("无法获取UsageStatsManager", v0_2);
                return kotlin.collections.o.j();
            }
        } else {
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.v("UsageUtils").r("没有USAGE_STATS权限，无法查询UsageEvents", v0_3);
            return kotlin.collections.o.j();
        }
    }

    public final java.util.List getUsageEventsInTimeRange(android.content.Context p4, long p5, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        if (this.hasUsageStatsPermission(p4)) {
            String v4_1;
            String v4_6 = p4.getSystemService("usagestats");
            if (!(v4_6 instanceof android.app.usage.UsageStatsManager)) {
                v4_1 = 0;
            } else {
                v4_1 = ((android.app.usage.UsageStatsManager) v4_6);
            }
            if (v4_1 != null) {
                try {
                    String v4_2 = v4_1.queryEvents(p5, p7);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
                    return this.parseUsageEvents(v4_2);
                } catch (Exception) {
                    Object[] v5_1 = new Object[0];
                    timber.log.Timber.a.v("UsageUtils").r("查询UsageEvents失败", v5_1);
                    return kotlin.collections.o.j();
                }
            } else {
                Object[] v5_2 = new Object[0];
                timber.log.Timber.a.v("UsageUtils").r("无法获取UsageStatsManager", v5_2);
                return kotlin.collections.o.j();
            }
        } else {
            Object[] v5_3 = new Object[0];
            timber.log.Timber.a.v("UsageUtils").r("没有USAGE_STATS权限，无法查询UsageEvents", v5_3);
            return kotlin.collections.o.j();
        }
    }

    public final java.util.List getUserInteractionEvents(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        java.util.Iterator v3_1 = this.getUsageEventsInLast5Minutes(p4);
        java.util.ArrayList v4_2 = new java.util.ArrayList();
        java.util.Iterator v3_2 = v3_1.iterator();
        while (v3_2.hasNext()) {
            Object v0_1 = v3_2.next();
            if (((com.yunke.base.utils.UsageUtils$a) v0_1).b() == 7) {
                v4_2.add(v0_1);
            }
        }
        return v4_2;
    }

    public final boolean hasUsageStatsPermission(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        int v3_1 = 0;
        try {
            String v0_4 = p4.getPackageManager().getApplicationInfo(p4.getPackageName(), 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "getApplicationInfo(...)");
            timber.log.Timber$b v4_1 = p4.getSystemService("appops");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1, "null cannot be cast to non-null type android.app.AppOpsManager");
        } catch (Exception) {
            Object[] v1_3 = new Object[0];
            timber.log.Timber.a.v("UsageUtils").r("检查USAGE_STATS权限失败", v1_3);
            return 0;
        }
        if (((android.app.AppOpsManager) v4_1).checkOpNoThrow("android:get_usage_stats", v0_4.uid, v0_4.packageName) == 0) {
            v3_1 = 1;
        }
        return v3_1;
    }
}
