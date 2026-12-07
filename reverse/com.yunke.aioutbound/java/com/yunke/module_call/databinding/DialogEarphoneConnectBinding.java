package com.yunke.module_call.databinding;
public final class DialogEarphoneConnectBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.lib_call.earphone.BatteryIconView batLeft;
    public final com.yunke.lib_call.earphone.BatteryIconView batRight;
    public final android.widget.ImageView ivClose;
    public final android.widget.ImageView ivDevice;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.LinearLayout rowBattery;
    public final android.widget.TextView tvLeftValue;
    public final android.widget.TextView tvRightValue;
    public final android.widget.TextView tvSubtitle;
    public final android.widget.TextView tvTitle;

    private DialogEarphoneConnectBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.lib_call.earphone.BatteryIconView p2, com.yunke.lib_call.earphone.BatteryIconView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.LinearLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.batLeft = p2;
        this.batRight = p3;
        this.ivClose = p4;
        this.ivDevice = p5;
        this.rowBattery = p6;
        this.tvLeftValue = p7;
        this.tvRightValue = p8;
        this.tvSubtitle = p9;
        this.tvTitle = p10;
        return;
    }

    public static com.yunke.module_call.databinding.DialogEarphoneConnectBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.module_call.R$id.batLeft;
        com.yunke.lib_call.earphone.BatteryIconView v4_1 = ((com.yunke.lib_call.earphone.BatteryIconView) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.batRight;
            com.yunke.lib_call.earphone.BatteryIconView v5_0 = ((com.yunke.lib_call.earphone.BatteryIconView) ww4.a(v0_0, p13));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.ivClose;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p13));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.ivDevice;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v0_0, p13));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.rowBattery;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p13));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_call.R$id.tvLeftValue;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.module_call.R$id.tvRightValue;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.module_call.R$id.tvSubtitle;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.module_call.R$id.tvTitle;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                        if (v12_1 != null) {
                                            return new com.yunke.module_call.databinding.DialogEarphoneConnectBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.DialogEarphoneConnectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.DialogEarphoneConnectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.DialogEarphoneConnectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.DialogEarphoneConnectBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.dialog_earphone_connect, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.DialogEarphoneConnectBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
