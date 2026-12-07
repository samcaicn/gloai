package com.yunke.helper.ui.databinding;
public final class ActivityAddressBookLabeModifylBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCurrent;
    public final android.widget.LinearLayout ll;
    public final android.widget.RadioButton rbCoverToWx;
    public final android.widget.RadioButton rbSyncToWx;
    public final android.widget.RadioGroup rgLabel;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView scrollView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvBtn;

    private ActivityAddressBookLabeModifylBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, android.widget.RadioButton p4, android.widget.RadioButton p5, android.widget.RadioGroup p6, android.widget.ScrollView p7, com.yunke.view.TitlebarUI p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clCurrent = p2;
        this.ll = p3;
        this.rbCoverToWx = p4;
        this.rbSyncToWx = p5;
        this.rgLabel = p6;
        this.scrollView = p7;
        this.titleBar = p8;
        this.tvBtn = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362339;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362339));
        if (v4_1 != null) {
            v0_0 = 2131363925;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363925));
            if (v5_0 != null) {
                v0_0 = 2131364305;
                android.widget.RadioButton v6_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364305));
                if (v6_1 != null) {
                    v0_0 = 2131364316;
                    android.widget.RadioButton v7_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364316));
                    if (v7_1 != null) {
                        v0_0 = 2131364334;
                        android.widget.RadioGroup v8_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364334));
                        if (v8_1 != null) {
                            v0_0 = 2131364510;
                            android.widget.ScrollView v9_1 = ((android.widget.ScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364510));
                            if (v9_1 != null) {
                                v0_0 = 2131364887;
                                com.yunke.view.TitlebarUI v10_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364887));
                                if (v10_1 != null) {
                                    v0_0 = 2131365102;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365102));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding v2_1 = p2.inflate(2131558463, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAddressBookLabeModifylBinding.bind(v2_1);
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
