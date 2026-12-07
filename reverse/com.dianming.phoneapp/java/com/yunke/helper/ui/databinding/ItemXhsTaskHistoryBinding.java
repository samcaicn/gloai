package com.yunke.helper.ui.databinding;
public final class ItemXhsTaskHistoryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAiParent;
    public final com.yunke.helper.widget.RoundCornerImageView ivImage;
    public final android.widget.ImageView ivTop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slError;
    public final android.widget.TextView tvAiContent;
    public final android.widget.TextView tvAiMessage;
    public final android.widget.TextView tvAiTitle;
    public final android.widget.TextView tvAiTopic;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvName;

    private ItemXhsTaskHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.helper.widget.RoundCornerImageView p3, android.widget.ImageView p4, com.lihang.ShadowLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.clAiParent = p2;
        this.ivImage = p3;
        this.ivTop = p4;
        this.slError = p5;
        this.tvAiContent = p6;
        this.tvAiMessage = p7;
        this.tvAiTitle = p8;
        this.tvAiTopic = p9;
        this.tvDate = p10;
        this.tvName = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemXhsTaskHistoryBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362234;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362234));
        if (v4_1 != null) {
            v0_0 = 2131363584;
            com.yunke.helper.widget.RoundCornerImageView v5_0 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363584));
            if (v5_0 != null) {
                v0_0 = 2131363808;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363808));
                if (v6_1 != null) {
                    v0_0 = 2131364601;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364601));
                    if (v7_1 != null) {
                        v0_0 = 2131365014;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365014));
                        if (v8_1 != null) {
                            v0_0 = 2131365021;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365021));
                            if (v9_1 != null) {
                                v0_0 = 2131365030;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365030));
                                if (v10_1 != null) {
                                    v0_0 = 2131365031;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365031));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365267;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365267));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365595;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365595));
                                            if (v13_1 != null) {
                                                return new com.yunke.helper.ui.databinding.ItemXhsTaskHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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

    public static com.yunke.helper.ui.databinding.ItemXhsTaskHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemXhsTaskHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemXhsTaskHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemXhsTaskHistoryBinding v2_1 = p2.inflate(2131559754, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemXhsTaskHistoryBinding.bind(v2_1);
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
