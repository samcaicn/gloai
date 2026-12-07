package com.yunke.helper.ui.databinding;
public final class ActivityApplyObtainCashBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnApply;
    public final android.widget.EditText etMoney;
    public final com.yunke.common.widget.CircleImageView ivWechatHeader;
    public final android.widget.LinearLayout llApplyWechatAccount;
    private final android.widget.LinearLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvApplyAll;
    public final android.widget.TextView tvMoneyHint;
    public final android.widget.TextView tvWechatNickName;

    private ActivityApplyObtainCashBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.EditText p3, com.yunke.common.widget.CircleImageView p4, android.widget.LinearLayout p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.btnApply = p2;
        this.etMoney = p3;
        this.ivWechatHeader = p4;
        this.llApplyWechatAccount = p5;
        this.titlebar = p6;
        this.tvApplyAll = p7;
        this.tvMoneyHint = p8;
        this.tvWechatNickName = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityApplyObtainCashBinding bind(android.view.View p12)
    {
        int v0_0 = 2131361972;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131361972));
        if (v4_1 != null) {
            v0_0 = 2131363091;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363091));
            if (v5_0 != null) {
                v0_0 = 2131363833;
                com.yunke.common.widget.CircleImageView v6_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363833));
                if (v6_1 != null) {
                    v0_0 = 2131363934;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363934));
                    if (v7_1 != null) {
                        v0_0 = 2131364893;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364893));
                        if (v8_1 != null) {
                            v0_0 = 2131365052;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365052));
                            if (v9_1 != null) {
                                v0_0 = 2131365553;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365553));
                                if (v10_1 != null) {
                                    v0_0 = 2131366151;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131366151));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ActivityApplyObtainCashBinding(((android.widget.LinearLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.helper.ui.databinding.ActivityApplyObtainCashBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityApplyObtainCashBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityApplyObtainCashBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityApplyObtainCashBinding v2_1 = p2.inflate(2131558504, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityApplyObtainCashBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
