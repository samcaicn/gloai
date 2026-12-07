package com.yunke.helper.ui.databinding;
public final class ActivityGroupSettingNameBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText edit;
    public final android.widget.ImageView ivClear;
    public final android.widget.ImageView ivHead;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView titleBar;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvEnsureBtn;
    public final android.widget.TextView tvGroupName;
    public final android.widget.TextView tvNoteMessage;
    public final android.widget.TextView tvTitleMessage;
    public final android.view.View viewLine;

    private ActivityGroupSettingNameBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.view.View p11)
    {
        this.rootView = p1;
        this.edit = p2;
        this.ivClear = p3;
        this.ivHead = p4;
        this.titleBar = p5;
        this.titlebar = p6;
        this.tvEnsureBtn = p7;
        this.tvGroupName = p8;
        this.tvNoteMessage = p9;
        this.tvTitleMessage = p10;
        this.viewLine = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityGroupSettingNameBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362946;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362946));
        if (v4_1 != null) {
            v0_0 = 2131363489;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363489));
            if (v5_0 != null) {
                v0_0 = 2131363571;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363571));
                if (v6_1 != null) {
                    v0_0 = 2131364887;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364887));
                    if (v7_1 != null) {
                        v0_0 = 2131364893;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364893));
                        if (v8_1 != null) {
                            v0_0 = 2131365313;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365313));
                            if (v9_1 != null) {
                                v0_0 = 2131365383;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365383));
                                if (v10_1 != null) {
                                    v0_0 = 2131365627;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365627));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366053;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366053));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366316;
                                            android.view.View v13 = androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366316);
                                            if (v13 != null) {
                                                return new com.yunke.helper.ui.databinding.ActivityGroupSettingNameBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13);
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

    public static com.yunke.helper.ui.databinding.ActivityGroupSettingNameBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityGroupSettingNameBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityGroupSettingNameBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityGroupSettingNameBinding v2_1 = p2.inflate(2131558568, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityGroupSettingNameBinding.bind(v2_1);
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
