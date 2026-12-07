package com.yunke.helper.ui.databinding;
public final class ActivityWithdrawalBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnWithdrawal;
    public final androidx.constraintlayout.widget.ConstraintLayout clAccount;
    public final android.widget.EditText etMoney;
    public final com.yunke.common.widget.CircleImageView ivHeader;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvAccount;
    public final android.widget.TextView tvAccountName;
    public final android.widget.TextView tvAllWithdrawal;
    public final android.widget.TextView tvHintMessage;
    public final android.widget.TextView tvMoney;
    public final android.widget.TextView tvMoney1;
    public final android.widget.TextView tvWithdrawalLimit;
    public final android.view.View vLine;
    public final android.view.View vLine2;

    private ActivityWithdrawalBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, com.yunke.common.widget.CircleImageView p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.view.View p14, android.view.View p15)
    {
        this.rootView = p1;
        this.btnWithdrawal = p2;
        this.clAccount = p3;
        this.etMoney = p4;
        this.ivHeader = p5;
        this.titlebar = p6;
        this.tvAccount = p7;
        this.tvAccountName = p8;
        this.tvAllWithdrawal = p9;
        this.tvHintMessage = p10;
        this.tvMoney = p11;
        this.tvMoney1 = p12;
        this.tvWithdrawalLimit = p13;
        this.vLine = p14;
        this.vLine2 = p15;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityWithdrawalBinding bind(android.view.View p19)
    {
        int v1_0 = 2131362024;
        android.widget.Button v5_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362024));
        if (v5_1 != null) {
            v1_0 = 2131362201;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362201));
            if (v6_1 != null) {
                v1_0 = 2131363091;
                android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363091));
                if (v7_1 != null) {
                    v1_0 = 2131363575;
                    com.yunke.common.widget.CircleImageView v8_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363575));
                    if (v8_1 != null) {
                        v1_0 = 2131364893;
                        com.yunke.view.TitlebarUI v9_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364893));
                        if (v9_1 != null) {
                            v1_0 = 2131364961;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364961));
                            if (v10_1 != null) {
                                v1_0 = 2131364963;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364963));
                                if (v11_1 != null) {
                                    v1_0 = 2131365041;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365041));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365401;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365401));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365550;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365550));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365549;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365549));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366174;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366174));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131366258;
                                                        android.view.View v17 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366258);
                                                        if (v17 != null) {
                                                            v1_0 = 2131366259;
                                                            android.view.View v18 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366259);
                                                            if (v18 != null) {
                                                                return new com.yunke.helper.ui.databinding.ActivityWithdrawalBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17, v18);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityWithdrawalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityWithdrawalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityWithdrawalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityWithdrawalBinding v2_1 = p2.inflate(2131558712, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityWithdrawalBinding.bind(v2_1);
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
