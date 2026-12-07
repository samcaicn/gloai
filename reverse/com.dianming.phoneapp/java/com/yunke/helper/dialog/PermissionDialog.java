package com.yunke.helper.dialog;
public final class PermissionDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private com.yunke.helper.dialog.PermissionDialog$OnClickListener y;

    static PermissionDialog()
    {
        return;
    }

    public PermissionDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.PermissionDialog p0, android.widget.TextView p1, android.view.View p2)
    {
        com.yunke.helper.dialog.PermissionDialog.m0(p0, p1, p2);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.PermissionDialog p0, android.widget.TextView p1, java.util.List p2, boolean p3)
    {
        com.yunke.helper.dialog.PermissionDialog.n0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.PermissionDialog p0, android.widget.TextView p1, java.util.List p2, boolean p3)
    {
        com.yunke.helper.dialog.PermissionDialog.p0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void Z(com.yunke.helper.dialog.PermissionDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.PermissionDialog.l0(p0, p1);
        return;
    }

    public static synthetic void a0(android.view.View p0)
    {
        com.yunke.helper.dialog.PermissionDialog.k0(p0);
        return;
    }

    public static synthetic void b0(com.yunke.helper.dialog.PermissionDialog p0, android.widget.TextView p1, android.view.View p2)
    {
        com.yunke.helper.dialog.PermissionDialog.h0(p0, p1, p2);
        return;
    }

    public static synthetic void c0(com.yunke.helper.dialog.PermissionDialog p0, android.widget.TextView p1, android.view.View p2)
    {
        com.yunke.helper.dialog.PermissionDialog.o0(p0, p1, p2);
        return;
    }

    public static synthetic void d0(com.yunke.helper.dialog.PermissionDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.PermissionDialog.g0(p0, p1);
        return;
    }

    public static synthetic void e0(com.yunke.helper.dialog.PermissionDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.PermissionDialog.j0(p0, p1);
        return;
    }

    public static synthetic void f0(com.yunke.helper.dialog.PermissionDialog p0, android.widget.TextView p1, android.view.View p2)
    {
        com.yunke.helper.dialog.PermissionDialog.i0(p0, p1, p2);
        return;
    }

    private static final void g0(com.yunke.helper.dialog.PermissionDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void h0(com.yunke.helper.dialog.PermissionDialog p3, android.widget.TextView p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (!com.hjq.permissions.g0.j(p3.getContext(), new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))) {
            com.hjq.permissions.g0.a0(p3.getContext()).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.dialog.PermissionDialog$onCreate$2$1(p3, p4));
        }
        return;
    }

    private static final void i0(com.yunke.helper.dialog.PermissionDialog p2, android.widget.TextView p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (!com.hjq.permissions.g0.j(p2.getContext(), new String[] {"android.permission.SYSTEM_ALERT_WINDOW"}))) {
            com.hjq.permissions.g0.a0(p2.getContext()).q(new String[] {"android.permission.SYSTEM_ALERT_WINDOW"})).s(new com.yunke.helper.dialog.PermissionDialog$onCreate$3$1(p2, p3));
        }
        return;
    }

    private static final void j0(com.yunke.helper.dialog.PermissionDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.helper.accessibility.n.I0(p1.getActivity());
            p1.t();
            String v2_1 = p1.y;
            if (v2_1 != null) {
                v2_1.a();
            }
            String v1_2;
            if (p1.y != null) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
            String v2_3 = new StringBuilder();
            v2_3.append("权限获取成功返回0");
            v2_3.append(v1_2);
            com.yunke.util.j.a("", v2_3.toString());
        }
        return;
    }

    private static final void k0(android.view.View p0)
    {
        return;
    }

    private static final void l0(com.yunke.helper.dialog.PermissionDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.t();
        String v2_4 = p1.y;
        if (v2_4 != null) {
            v2_4.a();
        }
        String v1_3;
        if (p1.y != null) {
            v1_3 = 0;
        } else {
            v1_3 = 1;
        }
        String v2_2 = new StringBuilder();
        v2_2.append("权限获取成功返回0");
        v2_2.append(v1_3);
        com.yunke.util.j.a("", v2_2.toString());
        return;
    }

    private static final void m0(com.yunke.helper.dialog.PermissionDialog p2, android.widget.TextView p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (!com.hjq.permissions.g0.j(p2.getContext(), new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))) {
            com.hjq.permissions.g0.a0(p2.getContext()).q(new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"})).s(new com.yunke.helper.dialog.t2(p2, p3));
        }
        return;
    }

    private static final void n0(com.yunke.helper.dialog.PermissionDialog p0, android.widget.TextView p1, java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p1, "consumePowerOpen");
        p0.r0(p1, 1);
        return;
    }

    private static final void o0(com.yunke.helper.dialog.PermissionDialog p2, android.widget.TextView p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (!com.hjq.permissions.g0.j(p2.getContext(), new String[] {"android.permission.NOTIFICATION_SERVICE"}))) {
            com.hjq.permissions.g0.a0(p2.getContext()).q(new String[] {"android.permission.NOTIFICATION_SERVICE"})).s(new com.yunke.helper.dialog.s2(p2, p3));
        }
        return;
    }

    private static final void p0(com.yunke.helper.dialog.PermissionDialog p0, android.widget.TextView p1, java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p1, "notifySettingOpen");
        p0.r0(p1, 1);
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.ImageView) this.findViewById(2131363490)).setOnClickListener(new com.yunke.helper.dialog.k2(this));
        com.yunke.helper.dialog.p2 v1_3 = ((android.widget.TextView) this.findViewById(2131365834));
        android.widget.TextView v2_2 = ((android.widget.TextView) this.findViewById(2131366172));
        android.widget.TextView v3_2 = ((android.widget.TextView) this.findViewById(2131364959));
        android.widget.TextView v4_2 = ((android.widget.TextView) this.findViewById(2131365637));
        android.widget.TextView v5_2 = ((android.widget.TextView) this.findViewById(2131365824));
        android.widget.TextView v6_2 = ((android.widget.TextView) this.findViewById(2131365200));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "sdOpen");
        this.r0(v1_3, com.hjq.permissions.g0.j(this.getContext(), new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "windowOpen");
        this.r0(v2_2, com.hjq.permissions.g0.j(this.getContext(), new String[] {"android.permission.SYSTEM_ALERT_WINDOW"})));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "accOpen");
        this.r0(v3_2, com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "scOpen");
        this.r0(v5_2, com.yunke.rpa.capture.k.p(this.getContext()).j());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "consumePowerOpen");
        this.r0(v6_2, com.hjq.permissions.g0.j(this.getContext(), new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"})));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "notifySettingOpen");
        this.r0(v4_2, com.hjq.permissions.g0.j(this.getContext(), new String[] {"android.permission.NOTIFICATION_SERVICE"})));
        v1_3.setOnClickListener(new com.yunke.helper.dialog.l2(this, v1_3));
        v2_2.setOnClickListener(new com.yunke.helper.dialog.m2(this, v2_2));
        v3_2.setOnClickListener(new com.yunke.helper.dialog.n2(this));
        v5_2.setOnClickListener(new com.yunke.helper.dialog.o2());
        ((android.widget.ImageView) this.findViewById(2131363490)).setOnClickListener(new com.yunke.helper.dialog.p2(this));
        v6_2.setOnClickListener(new com.yunke.helper.dialog.q2(this, v6_2));
        v4_2.setOnClickListener(new com.yunke.helper.dialog.r2(this, v4_2));
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559126;
    }

    protected int getMaxWidth()
    {
        return -1;
    }

    protected int getPopupHeight()
    {
        return com.lxj.xpopup.util.h.A(this.getContext());
    }

    public final com.yunke.helper.dialog.PermissionDialog q0(com.yunke.helper.dialog.PermissionDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    public final void r0(android.widget.TextView p4, boolean p5)
    {
        String v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        String v1_1 = new StringBuilder();
        v1_1.append("boolean: ");
        v1_1.append(p5);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        p4.setSelected(p5);
        if (p5 == null) {
            v5_1 = "未开启";
        } else {
            v5_1 = "已开启";
        }
        p4.setText(v5_1);
        return;
    }
}
