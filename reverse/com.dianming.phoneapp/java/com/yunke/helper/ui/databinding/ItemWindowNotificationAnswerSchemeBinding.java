package com.yunke.helper.ui.databinding;
public final class ItemWindowNotificationAnswerSchemeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView iv;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slDate;
    public final com.lihang.ShadowLayout slStatus;
    public final com.yunke.view.switchButton.SwitchButton swBtn;
    public final com.yunke.view.YunkeNumberTextView tvCount;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvStatus;
    public final android.view.View viewLine;

    private ItemWindowNotificationAnswerSchemeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.lihang.ShadowLayout p3, com.lihang.ShadowLayout p4, com.yunke.view.switchButton.SwitchButton p5, com.yunke.view.YunkeNumberTextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.view.View p11)
    {
        this.rootView = p1;
        this.iv = p2;
        this.slDate = p3;
        this.slStatus = p4;
        this.swBtn = p5;
        this.tvCount = p6;
        this.tvDate = p7;
        this.tvHint = p8;
        this.tvName = p9;
        this.tvStatus = p10;
        this.viewLine = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemWindowNotificationAnswerSchemeBinding bind(android.view.View p14)
    {
        int v0_0 = 2131363392;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363392));
        if (v4_1 != null) {
            v0_0 = 2131364593;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364593));
            if (v5_0 != null) {
                v0_0 = 2131364645;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364645));
                if (v6_1 != null) {
                    v0_0 = 2131364732;
                    com.yunke.view.switchButton.SwitchButton v7_1 = ((com.yunke.view.switchButton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364732));
                    if (v7_1 != null) {
                        v0_0 = 2131365225;
                        com.yunke.view.YunkeNumberTextView v8_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365225));
                        if (v8_1 != null) {
                            v0_0 = 2131365267;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365267));
                            if (v9_1 != null) {
                                v0_0 = 2131365400;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365400));
                                if (v10_1 != null) {
                                    v0_0 = 2131365595;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365595));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365944;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365944));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366316;
                                            android.view.View v13 = androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366316);
                                            if (v13 != null) {
                                                return new com.yunke.helper.ui.databinding.ItemWindowNotificationAnswerSchemeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13);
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

    public static com.yunke.helper.ui.databinding.ItemWindowNotificationAnswerSchemeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemWindowNotificationAnswerSchemeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemWindowNotificationAnswerSchemeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemWindowNotificationAnswerSchemeBinding v2_1 = p2.inflate(2131559744, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemWindowNotificationAnswerSchemeBinding.bind(v2_1);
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
