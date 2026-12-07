package com.yunke.helper.ui.databinding;
public final class ActivityAddContactsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText editContent;
    public final android.widget.EditText editLabel;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView titleBar;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvAddBtn;
    public final android.widget.TextView tvContactsName;
    public final android.widget.TextView tvText1;
    public final android.widget.TextView tvText3;
    public final android.widget.TextView tvText4;

    private ActivityAddContactsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.EditText p3, android.widget.TextView p4, com.yunke.view.TitlebarUI p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.editContent = p2;
        this.editLabel = p3;
        this.titleBar = p4;
        this.titlebar = p5;
        this.tvAddBtn = p6;
        this.tvContactsName = p7;
        this.tvText1 = p8;
        this.tvText3 = p9;
        this.tvText4 = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAddContactsBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362968;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362968));
        if (v4_1 != null) {
            v0_0 = 2131362971;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362971));
            if (v5_0 != null) {
                v0_0 = 2131364887;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364887));
                if (v6_1 != null) {
                    v0_0 = 2131364893;
                    com.yunke.view.TitlebarUI v7_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364893));
                    if (v7_1 != null) {
                        v0_0 = 2131364971;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364971));
                        if (v8_1 != null) {
                            v0_0 = 2131365206;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365206));
                            if (v9_1 != null) {
                                v0_0 = 2131365998;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365998));
                                if (v10_1 != null) {
                                    v0_0 = 2131366000;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366000));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366001;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366001));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ActivityAddContactsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.helper.ui.databinding.ActivityAddContactsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAddContactsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAddContactsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAddContactsBinding v2_1 = p2.inflate(2131558452, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAddContactsBinding.bind(v2_1);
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
