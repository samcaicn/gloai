package com.yunke.mqtt.utils;
public final class BatteryOptimizationUtils {
    public static final com.yunke.mqtt.utils.BatteryOptimizationUtils a = None;
    private static final String b = "BatteryOptimizationUtils";

    static BatteryOptimizationUtils()
    {
        com.yunke.mqtt.utils.BatteryOptimizationUtils.a = new com.yunke.mqtt.utils.BatteryOptimizationUtils();
        return;
    }

    private BatteryOptimizationUtils()
    {
        return;
    }

    private final boolean b(android.content.Context p1)
    {
        return 1;
    }

    private final boolean c(android.content.Context p1)
    {
        return 1;
    }

    private final boolean d(android.content.Context p1)
    {
        return 1;
    }

    private final boolean e(android.content.Context p1)
    {
        return 1;
    }

    public final boolean a(android.content.Context p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        try {
            boolean v1_1 = android.os.Build.MANUFACTURER;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "MANUFACTURER");
            boolean v1_2 = v1_1.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        } catch (Exception) {
            return 1;
        }
        if (!kotlin.text.StringsKt.contains$default(v1_2, "xiaomi", 0, 2, 0)) {
            if (!kotlin.text.StringsKt.contains$default(v1_2, "huawei", 0, 2, 0)) {
                if (!kotlin.text.StringsKt.contains$default(v1_2, "oppo", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(v1_2, "vivo", 0, 2, 0)) {
                        return 1;
                    } else {
                        return this.e(p7);
                    }
                } else {
                    return this.d(p7);
                }
            } else {
                return this.b(p7);
            }
        } else {
            return this.c(p7);
        }
    }

    public final String f(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        if (!this.g(p2)) {
            return "未加入电池优化白名单，建议添加以提高后台保活能力";
        } else {
            return "已加入电池优化白名单";
        }
    }

    public final boolean g(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        android.os.PowerManager v0_2 = p3.getSystemService("power");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type android.os.PowerManager");
        return ((android.os.PowerManager) v0_2).isIgnoringBatteryOptimizations(p3.getPackageName());
    }

    public final void h(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        try {
            android.content.Intent v0_2 = new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            int v1_4 = p5.getPackageName();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("package:");
            v2_1.append(v1_4);
            v0_2.setData(android.net.Uri.parse(v2_1.toString()));
            v0_2.setFlags(268435456);
            p5.startActivity(v0_2);
        } catch (Exception) {
        }
        return;
    }

    public final void i(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            android.content.Intent v0_2 = new android.content.Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
            v0_2.setFlags(268435456);
            p3.startActivity(v0_2);
        } catch (Exception) {
        }
        return;
    }

    public final boolean j(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        try {
            if (this.g(p6)) {
                return 0;
            } else {
                android.content.Intent v1_0 = new android.content.Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                int v2_1 = p6.getPackageName();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("package:");
                v3_1.append(v2_1);
                v1_0.setData(android.net.Uri.parse(v3_1.toString()));
                v1_0.setFlags(268435456);
                p6.startActivity(v1_0);
                return 1;
            }
        } catch (Exception) {
            this.i(p6);
            return 0;
        }
    }
}
