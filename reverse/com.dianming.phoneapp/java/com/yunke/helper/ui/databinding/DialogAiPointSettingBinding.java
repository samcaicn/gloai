package com.yunke.helper.ui.databinding;
public final class DialogAiPointSettingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivTop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slLeft;
    public final com.lihang.ShadowLayout slRight;
    public final android.widget.TextView tvLeft;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvRight;
    public final android.widget.TextView tvTitle;

    private DialogAiPointSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.lihang.ShadowLayout p3, com.lihang.ShadowLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ivTop = p2;
        this.slLeft = p3;
        this.slRight = p4;
        this.tvLeft = p5;
        this.tvMessage = p6;
        this.tvRight = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogAiPointSettingBinding bind(android.view.View p11)
    {
        int v0_0 = 2131363808;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363808));
        if (v4_1 != null) {
            v0_0 = 2131364613;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364613));
            if (v5_0 != null) {
                v0_0 = 2131364635;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364635));
                if (v6_1 != null) {
                    v0_0 = 2131365468;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365468));
                    if (v7_1 != null) {
                        v0_0 = 2131365517;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365517));
                        if (v8_1 != null) {
                            v0_0 = 2131365801;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365801));
                            if (v9_1 != null) {
                                v0_0 = 2131366050;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.DialogAiPointSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogAiPointSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogAiPointSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogAiPointSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogAiPointSettingBinding v2_1 = p2.inflate(2131559082, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogAiPointSettingBinding.bind(v2_1);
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
