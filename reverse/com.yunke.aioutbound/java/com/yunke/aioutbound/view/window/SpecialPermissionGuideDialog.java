package com.yunke.aioutbound.view.window;
public final class SpecialPermissionGuideDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int d;
    public final kotlin.jvm.functions.Function0 a;
    public final java.util.ArrayList b;
    public final java.util.ArrayList c;

    public SpecialPermissionGuideDialog(android.content.Context p1, kotlin.jvm.functions.Function0 p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.a = p2;
        super.b = new java.util.ArrayList();
        super.c = new java.util.ArrayList();
        return;
    }

    public final boolean c()
    {
        int v4_1 = this.b;
        if ((v4_1 == 0) || (!v4_1.isEmpty())) {
            int v0_1 = v4_1.size();
            int v2 = 0;
            while (v2 < v0_1) {
                boolean v3_0 = v4_1.get(v2);
                v2++;
                if (!((Boolean) ((qc4) v3_0).c.invoke()).booleanValue()) {
                    return 0;
                }
            }
        }
        return 1;
    }

    public final void d(qc4 p2)
    {
        try {
            this.getContext().startActivity(((android.content.Intent) p2.d.invoke()));
            return;
        } catch (String v1_3) {
            ec4.w("跳转设置页失败: ", v1_3.getMessage(), "SpecialPermGuide");
            return;
        }
    }

    public final void e()
    {
        boolean v0 = this.c();
        android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding) this.getMViewBinding());
        if (v2_2 != null) {
            android.widget.TextView v2_3 = v2_2.btnFinish;
            if (v2_3 != null) {
                int v1;
                if (!v0) {
                    v1 = 1053609165;
                } else {
                    v1 = 1065353216;
                }
                v2_3.setAlpha(v1);
                v2_3.setEnabled(v0);
            }
        }
        return;
    }

    public final void f(rc4 p2, qc4 p3)
    {
        if (!((Boolean) p3.c.invoke()).booleanValue()) {
            android.widget.TextView v2_2 = p2.c;
            p2.b.setText("❌");
            v2_2.setText(this.getContext().getString(com.yunke.lib_common.R$string.special_perm_go_grant));
            v2_2.setAlpha(1065353216);
            v2_2.setEnabled(1);
            return;
        } else {
            android.widget.TextView v2_1 = p2.c;
            p2.b.setText("✅");
            v2_1.setText(this.getContext().getString(com.yunke.lib_common.R$string.special_perm_granted));
            v2_1.setAlpha(1056964608);
            v2_1.setEnabled(0);
            return;
        }
    }

    public final void initData()
    {
        int v1_0 = 0;
        this.setCanceledOnTouchOutside(0);
        this.setCancelable(0);
        t01 v2_2 = this.getContext();
        v2_2.getClass();
        java.util.ArrayList v5 = this.b;
        if ((android.os.Build$VERSION.SDK_INT >= 30) && (!c6.q())) {
            v5.add(new qc4(com.yunke.lib_common.R$string.special_perm_file_manage, com.yunke.lib_common.R$string.special_perm_file_manage_desc, new yo1(22), new i2(v2_2, 5), 0));
        }
        if (!android.provider.Settings.canDrawOverlays(v2_2)) {
            com.yunke.lib_common.util.LogUtil.w("SpecialPermGuide", "无悬浮窗权限，无法弹出悬浮球，引导去授权");
            v5.add(new qc4(com.yunke.lib_common.R$string.special_perm_overlay, com.yunke.lib_common.R$string.special_perm_overlay_desc, new i2(v2_2, 6), new i2(v2_2, 7), 0));
        }
        int v3_10;
        int v3_9 = v2_2.getSystemService("power");
        if (!(v3_9 instanceof android.os.PowerManager)) {
            v3_10 = 0;
        } else {
            v3_10 = ((android.os.PowerManager) v3_9);
        }
        int v3_11;
        if (v3_10 != 0) {
            v3_11 = v3_10.isIgnoringBatteryOptimizations(v2_2.getPackageName());
        } else {
            v3_11 = 1;
        }
        if (v3_11 == 0) {
            v5.add(new qc4(com.yunke.lib_common.R$string.special_perm_battery, com.yunke.lib_common.R$string.special_perm_battery_desc, new i2(this, v2_2), new i2(v2_2, 9), new i2(v2_2, this)));
        }
        t01 v2_4 = ((com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding) this.getMViewBinding());
        if (v2_4 != null) {
            t01 v2_5 = v2_4.permissionListContainer;
            if (v2_5 != null) {
                v2_5.removeAllViews();
                int v3_14 = this.c;
                v3_14.clear();
                android.view.LayoutInflater v6_8 = android.view.LayoutInflater.from(this.getContext());
                int v7_3 = v5.size();
                int v8_3 = 0;
                while (v8_3 < v7_3) {
                    int v9_12 = v5.get(v8_3);
                    v8_3++;
                    int v9_13 = ((qc4) v9_12);
                    android.view.View v12 = v6_8.inflate(ap3.item_special_permission, v2_5, v1_0);
                    v12.getClass();
                    int v10_16 = v12.findViewById(jo3.tvStatus);
                    v10_16.getClass();
                    int v13_1 = ((android.widget.TextView) v10_16);
                    int v10_1 = v12.findViewById(jo3.tvPermissionName);
                    v10_1.getClass();
                    android.widget.TextView v14_1 = ((android.widget.TextView) v10_1);
                    int v10_3 = v12.findViewById(jo3.tvPermissionDesc);
                    v10_3.getClass();
                    android.widget.TextView v15_1 = ((android.widget.TextView) v10_3);
                    int v10_5 = v12.findViewById(jo3.btnAction);
                    v10_5.getClass();
                    android.widget.TextView v16_1 = ((android.widget.TextView) v10_5);
                    rc4 v11_0 = new rc4(v12, v13_1, v14_1, v15_1, v16_1);
                    int v10_6 = v16_1;
                    v14_1.setText(this.getContext().getString(v9_13.a));
                    v15_1.setText(this.getContext().getString(v9_13.b));
                    this.f(v11_0, v9_13);
                    v10_6.setOnClickListener(new dt1(15, v9_13, this));
                    v2_5.addView(v12);
                    if (v5.indexOf(v9_13) < (v5.size() - 1)) {
                        int v1_9 = new android.view.View(this.getContext());
                        v1_9.setLayoutParams(new android.widget.LinearLayout$LayoutParams(-1, 1));
                        v1_9.setBackgroundColor(-1513240);
                        v2_5.addView(v1_9);
                    }
                    v3_14.add(v11_0);
                    v1_0 = 0;
                }
            }
        }
        this.e();
        int v1_11 = ((com.yunke.aioutbound.databinding.DialogSpecialPermissionGuideBinding) this.getMViewBinding());
        if (v1_11 != 0) {
            int v1_12 = v1_11.btnFinish;
            if (v1_12 != 0) {
                v1_12.setOnClickListener(new t01(this, 24));
            }
        }
        return;
    }
}
