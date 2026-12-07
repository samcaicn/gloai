package com.yunke.home.ui.settings;
public final class u {
    public static final com.yunke.home.ui.settings.u a;

    static u()
    {
        com.yunke.home.ui.settings.u.a = new com.yunke.home.ui.settings.u();
        return;
    }

    private u()
    {
        return;
    }

    public final android.content.Intent a(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        android.content.pm.PackageManager v3_1 = p3.getPackageManager();
        android.content.Intent v1 = v3_1.getLaunchIntentForPackage("com.android.shell");
        if (v1 == null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
            v1 = this.d(v3_1);
            if (v1 == null) {
                return 0;
            }
        }
        v1.setAction("org.lsposed.manager.action.MODULE_SCOPE");
        int v2_2 = v1.getCategories();
        if (v2_2 != 0) {
            v2_2.clear();
        }
        v1.addCategory("org.lsposed.manager.LAUNCH_MANAGER");
        v1.setPackage("com.android.shell");
        v1.addFlags(268435456);
        return v1;
    }

    public final boolean b(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if (com.yunke.base.utils.RootUtils.h()) {
            if (this.a(p3) == null) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final boolean c(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        int v3_4 = this.a(p4);
        if (v3_4 != 0) {
            int v3_8 = v3_4.getComponent();
            if (v3_8 != 0) {
                int v3_1 = v3_8.flattenToShortString();
                timber.log.Timber$a v0_2 = new StringBuilder();
                v0_2.append("am start -a org.lsposed.manager.action.MODULE_SCOPE -c org.lsposed.manager.LAUNCH_MANAGER -n ");
                v0_2.append(v3_1);
                try {
                    int v3_3 = com.yunke.base.utils.RootUtils.i(v0_2.toString());
                    String v1_2 = new StringBuilder();
                    v1_2.append("ModuleScope am start: ");
                    v1_2.append(v3_3);
                    Object[] v2_1 = new Object[0];
                    timber.log.Timber.a.a(v1_2.toString(), v2_1);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
                } catch (int v3_5) {
                    Object[] v2_3 = new Object[0];
                    timber.log.Timber.a.f(v3_5, "启动 ModuleScopeActivity 失败", v2_3);
                    return 0;
                }
                if ((kotlin.text.StringsKt__StringsKt.K(v3_3, "Error", 0, 2, 0)) || (kotlin.text.StringsKt__StringsKt.K(v3_3, "Exception", 0, 2, 0))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final android.content.Intent d(android.content.pm.PackageManager p7)
    {
        android.content.Intent v7_6 = p7.getPackageInfo("com.android.shell", 1).activities;
        if (v7_6 != null) {
            String v2_0 = 0;
            while (v2_0 < v7_6.length) {
                String v3_0 = v7_6[v2_0];
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0.processName, v3_0.packageName)) {
                    v2_0++;
                } else {
                }
                if (v3_0 == null) {
                    v3_0 = ((android.content.pm.ActivityInfo) kotlin.collections.i.E(v7_6));
                    if (v3_0 == null) {
                        return 0;
                    }
                }
                android.content.Intent v7_3 = new android.content.Intent("android.intent.action.MAIN");
                v7_3.setComponent(new android.content.ComponentName(v3_0.packageName, v3_0.name));
                v7_3.addFlags(268435456);
                return v7_3;
            }
            v3_0 = 0;
        } else {
            return 0;
        }
    }
}
