package com.yunke.helper.ui.wxWindows;
public final class TaskPermissionUtil {
    public static final com.yunke.helper.ui.wxWindows.TaskPermissionUtil a;
    public static final int b;

    static TaskPermissionUtil()
    {
        com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a = new com.yunke.helper.ui.wxWindows.TaskPermissionUtil();
        return;
    }

    private TaskPermissionUtil()
    {
        return;
    }

    public static synthetic void a(android.app.Activity p0)
    {
        com.yunke.helper.ui.wxWindows.TaskPermissionUtil.l(p0);
        return;
    }

    public static synthetic void b(android.app.Activity p0)
    {
        com.yunke.helper.ui.wxWindows.TaskPermissionUtil.k(p0);
        return;
    }

    private final boolean g(android.app.Activity p5, boolean p6)
    {
        if ((com.hjq.permissions.g0.j(p5, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.SYSTEM_ALERT_WINDOW", "android.permission.NOTIFICATION_SERVICE"}))) && (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0()))) {
            if (!com.hjq.permissions.g0.j(p5, new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))) {
                if (p6 != null) {
                    if (com.yunke.helper.utils.k.d(p5)) {
                        com.yunke.util.WorkPhonePermissionsUtil.a.a(p5);
                    } else {
                        com.yunke.util.j.a("权限校验", "非工作手机需要校验");
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    static synthetic boolean h(com.yunke.helper.ui.wxWindows.TaskPermissionUtil p0, android.app.Activity p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        return p0.g(p1, p2);
    }

    private static final void k(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$activity");
        com.yunke.helper.dialog.PermissionDialog v1_2 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(p2).M(v1_2).N(v1_2).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p2)).P();
        return;
    }

    private static final void l(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$activity");
        com.yunke.helper.dialog.PermissionDialog v1_2 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(p2).M(v1_2).N(v1_2).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p2)).P();
        return;
    }

    public final boolean c(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        return (this.g(p2, 0) ^ 1);
    }

    public final boolean d(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        if ((!com.hjq.permissions.g0.j(p6, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.SYSTEM_ALERT_WINDOW", "android.permission.NOTIFICATION_SERVICE", "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))) || (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void e()
    {
        com.yunke.util.LogUtils v0_2 = kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[] {new kotlin.Pair("立即开始", "android.widget.Button"), new kotlin.Pair("允许", "android.widget.Button")})).iterator();
        while (v0_2.hasNext()) {
            com.yunke.util.LogUtils v1_4 = ((kotlin.Pair) v0_2.next());
            String v2_4 = ((String) v1_4.component1());
            com.yunke.util.LogUtils v1_9 = com.yunke.rpa.api.By.a.S0(v2_4).m(((String) v1_4.component2())).P(10);
            if (v1_9 != null) {
                StringBuilder v3_5 = new StringBuilder();
                v3_5.append("---点击了按钮: ");
                v3_5.append(v2_4);
                v3_5.append("---");
                com.yunke.util.LogUtils.a.c(v3_5.toString());
                v1_9.q0();
                return;
            }
        }
        com.yunke.util.LogUtils v0_3 = this.f();
        String v2_2 = new StringBuilder();
        v2_2.append("---clickVivoPermission--");
        v2_2.append(v0_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        return;
    }

    public final boolean f()
    {
        com.yunke.util.LogUtils.a.c("---111---222----333");
        int v0_2 = com.yunke.rpa.api.By.a;
        if (v0_2.S0("录制或共享屏幕吗").P(10) != null) {
            int v1_4 = v0_2.q("android.widget.Button").n0("取消").P(10);
            if (v1_4 != 0) {
                int v1_5 = v1_4.u0();
                if (v1_5 != 0) {
                    int v1_6 = v1_5.l();
                    v0_2.r0(v1_6.centerX(), (v1_6.top - (v1_6.height() / 2)));
                    return 1;
                }
            }
        }
        return 0;
    }

    public final boolean i(android.app.Activity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.h(this, p4, 0, 2, 0)) {
            return 1;
        } else {
            p4.runOnUiThread(new com.yunke.helper.ui.wxWindows.m(p4));
            return 0;
        }
    }

    public final boolean j(android.app.Activity p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.h(this, p4, 0, 2, 0)) {
            if (p5 == null) {
                if (!com.yunke.helper.util.g.H()) {
                    String v5_1;
                    if (p5 == null) {
                        v5_1 = "企业微信";
                    } else {
                        v5_1 = "微信";
                    }
                    StringBuilder v0_5 = new StringBuilder();
                    v0_5.append("未安装");
                    v0_5.append(v5_1);
                    com.yunke.common.util.a.b(p4, v0_5.toString());
                    return 0;
                }
            } else {
                if (!com.yunke.helper.util.g.I()) {
                }
            }
            return 1;
        } else {
            p4.runOnUiThread(new com.yunke.helper.ui.wxWindows.l(p4));
            return 0;
        }
    }
}
