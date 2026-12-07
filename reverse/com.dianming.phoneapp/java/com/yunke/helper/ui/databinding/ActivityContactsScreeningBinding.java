package com.yunke.helper.ui.databinding;
public final class ActivityContactsScreeningBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.GridView gridView;
    public final android.widget.GridView gridView2;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView titleBar;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvPushScreening;
    public final android.widget.TextView tvText1;
    public final android.widget.TextView tvText2;
    public final android.widget.TextView tvText3;
    public final android.widget.TextView tvTime;
    public final android.view.View viewLine;

    private ActivityContactsScreeningBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.GridView p2, android.widget.GridView p3, android.widget.TextView p4, com.yunke.view.TitlebarUI p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.view.View p11)
    {
        this.rootView = p1;
        this.gridView = p2;
        this.gridView2 = p3;
        this.titleBar = p4;
        this.titlebar = p5;
        this.tvPushScreening = p6;
        this.tvText1 = p7;
        this.tvText2 = p8;
        this.tvText3 = p9;
        this.tvTime = p10;
        this.viewLine = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityContactsScreeningBinding bind(android.view.View p14)
    {
        int v0_0 = 2131363255;
        android.widget.GridView v4_1 = ((android.widget.GridView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363255));
        if (v4_1 != null) {
            v0_0 = 2131363256;
            android.widget.GridView v5_0 = ((android.widget.GridView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363256));
            if (v5_0 != null) {
                v0_0 = 2131364887;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364887));
                if (v6_1 != null) {
                    v0_0 = 2131364893;
                    com.yunke.view.TitlebarUI v7_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364893));
                    if (v7_1 != null) {
                        v0_0 = 2131365730;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365730));
                        if (v8_1 != null) {
                            v0_0 = 2131365998;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365998));
                            if (v9_1 != null) {
                                v0_0 = 2131365999;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365999));
                                if (v10_1 != null) {
                                    v0_0 = 2131366000;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366000));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366034;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366034));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366316;
                                            android.view.View v13 = androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366316);
                                            if (v13 != null) {
                                                return new com.yunke.helper.ui.databinding.ActivityContactsScreeningBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityContactsScreeningBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityContactsScreeningBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityContactsScreeningBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityContactsScreeningBinding v2_1 = p2.inflate(2131558542, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityContactsScreeningBinding.bind(v2_1);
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
