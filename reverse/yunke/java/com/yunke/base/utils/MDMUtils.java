package com.yunke.base.utils;
public final class MDMUtils {
    public static final com.yunke.base.utils.MDMUtils a;
    public static final kotlin.c b;

    static MDMUtils()
    {
        com.yunke.base.utils.MDMUtils.a = new com.yunke.base.utils.MDMUtils();
        com.yunke.base.utils.MDMUtils.b = kotlin.d.a(com.yunke.base.utils.MDMUtils$PROVIDER_URI$2.INSTANCE);
        return;
    }

    private MDMUtils()
    {
        return;
    }

    public final android.net.Uri a()
    {
        android.net.Uri v1_1 = com.yunke.base.utils.MDMUtils.b.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getValue(...)");
        return ((android.net.Uri) v1_1);
    }

    public final void b(android.content.Context p6, android.content.ComponentName p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "componentName");
        boolean v0_5 = p7.getPackageName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "getPackageName(...)");
        if (!kotlin.text.t.F(v0_5, "com.yunke.enterprisep.service", 0, 2, 0)) {
            if (!com.yunke.base.utils.DeviceBrandUtil.a.k()) {
                this.c(p6, p7, p8);
                return;
            } else {
                this.d(p6, p7, p8);
                return;
            }
        } else {
            return;
        }
    }

    public final void c(android.content.Context p4, android.content.ComponentName p5, boolean p6)
    {
        try {
            android.os.Bundle v0_1 = new android.os.Bundle();
            v0_1.putString("packageName", p5.getPackageName());
            v0_1.putString("className", p5.getClassName());
            v0_1.putBoolean("disabled", p6);
            p4.getContentResolver().call(this.a(), "setComponentSettingsDisable", 0, v0_1);
            return;
        } catch (Throwable v3_2) {
            Object[] v5_5 = new Object[0];
            timber.log.Timber.a.v("MDM").t(v3_2, "setComponentSettingsDisableOnOther", v5_5);
            return;
        }
    }

    public final void d(android.content.Context p2, android.content.ComponentName p3, boolean p4)
    {
        if (com.yunke.base.utils.DeviceBrandUtil.a.k()) {
            try {
                if (p2.checkSelfPermission("android.permission.CHANGE_COMPONENT_ENABLED_STATE") != 0) {
                    android.content.pm.PackageManager v1_2 = com.yunke.base.YKAppContext.Companion.getContext().getPackageName();
                    int v2_2 = new StringBuilder();
                    v2_2.append("pm grant ");
                    v2_2.append(v1_2);
                    v2_2.append(" android.permission.CHANGE_COMPONENT_ENABLED_STATE");
                    com.yunke.base.utils.RootUtils.i(v2_2.toString());
                }
            } catch (android.content.pm.PackageManager v1_9) {
                timber.log.Timber.a.s(v1_9);
            }
            int v4_1;
            android.content.pm.PackageManager v1_8 = com.yunke.base.YKAppContext.Companion.getContext().getPackageManager();
            int v2_3 = v1_8.getComponentEnabledSetting(p3);
            if (p4 != 0) {
                v4_1 = 2;
            } else {
                v4_1 = 1;
            }
            if (v2_3 != v4_1) {
                v1_8.setComponentEnabledSetting(p3, v4_1, 1);
                return;
            } else {
            }
        }
        return;
    }
}
