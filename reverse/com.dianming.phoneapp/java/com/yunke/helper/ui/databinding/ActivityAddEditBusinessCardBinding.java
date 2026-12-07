package com.yunke.helper.ui.databinding;
public final class ActivityAddEditBusinessCardBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etCompanyName;
    public final android.widget.EditText etWechatName;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.core.widget.NestedScrollView scrollView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvCompanyNameLabel;
    public final android.widget.TextView tvRequiredStar1;
    public final android.widget.TextView tvRequiredStar2;
    public final android.widget.TextView tvSave;
    public final android.widget.TextView tvWechatNameLabel;

    private ActivityAddEditBusinessCardBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.EditText p3, androidx.core.widget.NestedScrollView p4, com.hjq.bar.TitleBar p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.etCompanyName = p2;
        this.etWechatName = p3;
        this.scrollView = p4;
        this.titleBar = p5;
        this.tvCompanyNameLabel = p6;
        this.tvRequiredStar1 = p7;
        this.tvRequiredStar2 = p8;
        this.tvSave = p9;
        this.tvWechatNameLabel = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAddEditBusinessCardBinding bind(android.view.View p13)
    {
        int v0_0 = 2131363053;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363053));
        if (v4_1 != null) {
            v0_0 = 2131363122;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363122));
            if (v5_0 != null) {
                v0_0 = 2131364510;
                androidx.core.widget.NestedScrollView v6_1 = ((androidx.core.widget.NestedScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364510));
                if (v6_1 != null) {
                    v0_0 = 2131364887;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364887));
                    if (v7_1 != null) {
                        v0_0 = 2131365192;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365192));
                        if (v8_1 != null) {
                            v0_0 = 2131365785;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365785));
                            if (v9_1 != null) {
                                v0_0 = 2131365786;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365786));
                                if (v10_1 != null) {
                                    v0_0 = 2131365816;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365816));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366150;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366150));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ActivityAddEditBusinessCardBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAddEditBusinessCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAddEditBusinessCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAddEditBusinessCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAddEditBusinessCardBinding v2_1 = p2.inflate(2131558453, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAddEditBusinessCardBinding.bind(v2_1);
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
