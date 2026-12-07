package com.yunke.base.utils;
public final class WorkPhonePermissionsUtil {
    public static final com.yunke.base.utils.WorkPhonePermissionsUtil a;

    static WorkPhonePermissionsUtil()
    {
        com.yunke.base.utils.WorkPhonePermissionsUtil.a = new com.yunke.base.utils.WorkPhonePermissionsUtil();
        return;
    }

    private WorkPhonePermissionsUtil()
    {
        return;
    }

    public final void a(android.app.Activity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "activity");
        Object[] v4_5 = p5.getSystemService("power");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5, "null cannot be cast to non-null type android.os.PowerManager");
        if (!((android.os.PowerManager) v4_5).isIgnoringBatteryOptimizations(p5.getPackageName())) {
            try {
                timber.log.Timber$b v0_1 = new android.content.Intent();
                v0_1.setAction("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                String v1_1 = p5.getPackageName();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("package:");
                v2_1.append(v1_1);
                v0_1.setData(android.net.Uri.parse(v2_1.toString()));
                p5.startActivityForResult(v0_1, 0);
                return;
            } catch (Exception v5_1) {
                Object[] v4_4 = new Object[0];
                timber.log.Timber.a.v("BatteryOpt").t(v5_1, "Failed to launch settings", v4_4);
            }
        }
        return;
    }

    public final void b()
    {
        try {
            timber.log.Timber$a v4_0 = new android.os.Bundle;
            v4_0();
            String v1_3 = com.yunke.base.YKAppContext.Companion;
            v4_0.putString("packageName", v1_3.getContext().getPackageName());
            v4_0.putString("className", "com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService");
            v1_3.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "enableAccessibility", 0, v4_0);
            return;
        } catch (Exception) {
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.d("---enableAccessibility----无障碍授权异常", v0_4);
            return;
        }
    }

    public final void c(android.content.Context p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        try {
            timber.log.Timber.a.k("grantAllPermission:%s", new Object[] {p7}));
            android.content.Intent v2_0 = new android.content.Intent("com.yunke.enterprisep.grant.power");
        } catch (Exception) {
            String v0_2 = new Object[0];
            timber.log.Timber.a.d("---requestPermissions----授权异常", v0_2);
            if (!com.yunke.base.utils.DeviceBrandUtil.a.i()) {
                return;
            } else {
                this.d(p6);
                return;
            }
        }
        if (!com.android.lib.base.utils.a.i("com.yunke.enterprisep.miui")) {
            if (!com.android.lib.base.utils.a.i("com.yunke.enterprisep.service")) {
                return;
            } else {
                v2_0.setPackage("com.yunke.enterprisep.service");
            }
        } else {
            v2_0.setPackage("com.yunke.enterprisep.miui");
        }
        v2_0.putExtra("packageName", p6.getPackageName());
        v2_0.putExtra("classPath", p7);
        v2_0.setFlags(268435456);
        p6.sendBroadcast(v2_0);
    }

    public final void d(android.content.Context p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.base.utils.WorkPhonePermissionsUtil$grantAllPermissionOnMoto$1(p7, 0), 3, 0);
        return;
    }

    public final Object e(android.content.Context p12, java.util.List p13, kotlin.coroutines.c p14)
    {
        String v0_2;
        if (!(p14 instanceof com.yunke.base.utils.WorkPhonePermissionsUtil$grantPermissionOnMoto$1)) {
            v0_2 = new com.yunke.base.utils.WorkPhonePermissionsUtil$grantPermissionOnMoto$1(this, p14);
        } else {
            v0_2 = ((com.yunke.base.utils.WorkPhonePermissionsUtil$grantPermissionOnMoto$1) p14);
            java.util.Iterator v1_4 = ((com.yunke.base.utils.WorkPhonePermissionsUtil$grantPermissionOnMoto$1) p14).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.base.utils.WorkPhonePermissionsUtil$grantPermissionOnMoto$1) p14).label = (v1_4 - -2147483648);
            }
        }
        java.util.Iterator v1_2;
        int v11_5;
        String v4_0;
        int v13_3;
        int v11_1 = v0_2.result;
        StringBuilder v14_2 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v1_1 = v0_2.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(v11_1);
                v4_0 = p12.getPackageName();
                v1_2 = p13.iterator();
                v11_5 = 0;
                v13_3 = 0;
                while (v1_2.hasNext()) {
                    Object v5_7 = ((String) v1_2.next());
                    if (p12.checkSelfPermission(v5_7) != 0) {
                        timber.log.Timber$a v6_2 = Runtime.getRuntime();
                        String v9_1 = new StringBuilder();
                        v9_1.append("pm grant ");
                        v9_1.append(v4_0);
                        v9_1.append(" ");
                        v9_1.append(v5_7);
                        if (v6_2.exec(new String[] {"klogd", "-c", v9_1.toString()})).waitFor() != 0) {
                            v13_3++;
                            Object[] v7_6 = new StringBuilder();
                            v7_6.append("---grantPermissionOnMoto---失败授予权限:");
                            v7_6.append(v5_7);
                            Object[] v7_7 = new Object[0];
                            timber.log.Timber.a.a(v7_6.toString(), v7_7);
                        } else {
                            v11_5++;
                            Object[] v7_1 = new StringBuilder();
                            v7_1.append("---grantPermissionOnMoto---成功授予权限:");
                            v7_1.append(v5_7);
                            Object[] v7_2 = new Object[0];
                            timber.log.Timber.a.a(v7_1.toString(), v7_2);
                        }
                        v0_2.L$0 = p12;
                        v0_2.L$1 = v4_0;
                        v0_2.L$2 = v1_2;
                        v0_2.I$0 = v11_5;
                        v0_2.I$1 = v13_3;
                        v0_2.label = 1;
                        if (kotlinx.coroutines.DelayKt.b(80, v0_2) == v14_2) {
                            return v14_2;
                        }
                    } else {
                    }
                }
                StringBuilder v14_4 = new StringBuilder();
                v14_4.append("---grantPermissionOnMoto---成功授予权限: ");
                v14_4.append(v11_5);
                v14_4.append(", 失败: ");
                v14_4.append(v13_3);
                int v13_5 = new Object[0];
                timber.log.Timber.a.a(v14_4.toString(), v13_5);
            } else {
                if (v1_1 != 1) {
                    int v11_6 = new IllegalStateException;
                    v11_6("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_6;
                } else {
                    timber.log.Timber$a v12_3 = v0_2.I$1;
                    int v13_4 = v0_2.I$0;
                    v1_2 = ((java.util.Iterator) v0_2.L$2);
                    v4_0 = ((String) v0_2.L$1);
                    Object v5_4 = ((android.content.Context) v0_2.L$0);
                    kotlin.e.b(v11_1);
                    v11_5 = v13_4;
                    v13_3 = v12_3;
                    p12 = v5_4;
                }
            }
        } catch (int v11_2) {
            StringBuilder v14_1 = new Object[0];
            timber.log.Timber.a.t(v11_2, "---setGrantAllPermission异常", v14_1);
        }
        return kotlin.l.a;
    }

    public final void f(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        try {
            Object[] v2_2 = new Object[0];
            timber.log.Timber.a.k("updatePermissionCanModify", v2_2);
            try {
                timber.log.Timber$a v0_4 = new android.os.Bundle();
                v0_4.putString("packageName", p5.getPackageName());
                com.yunke.base.YKAppContext.Companion.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "setGrantPermissionCanModify", 0, v0_4);
                return;
            } catch (Exception v5_5) {
                Object[] v2_1 = new Object[0];
                timber.log.Timber.a.f(v5_5, "---setGrantPermissionCanModify", v2_1);
                return;
            }
        } catch (Exception v5_6) {
            Object[] v4_2 = new Object[0];
            timber.log.Timber.a.f(v5_6, "---setGrantPermissionCanModify异常", v4_2);
            return;
        }
        v0_4 = new android.os.Bundle();
        v0_4.putString("packageName", p5.getPackageName());
        com.yunke.base.YKAppContext.Companion.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "setGrantPermissionCanModify", 0, v0_4);
        return;
    }
}
