package com.yunke.helper.ui.databinding;
public final class ItemAutoReplyHistoryBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.widget.RoundCornerImageView ivHead;
    public final android.widget.LinearLayout llGroup;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slOpen;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvCreateTime;
    public final android.widget.TextView tvOpenName;
    public final android.widget.TextView tvRemark;

    private ItemAutoReplyHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.helper.widget.RoundCornerImageView p2, android.widget.LinearLayout p3, com.lihang.ShadowLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ivHead = p2;
        this.llGroup = p3;
        this.slOpen = p4;
        this.tvContent = p5;
        this.tvCreateTime = p6;
        this.tvOpenName = p7;
        this.tvRemark = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAutoReplyHistoryBinding bind(android.view.View p11)
    {
        int v0_0 = 2131363571;
        com.yunke.helper.widget.RoundCornerImageView v4_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363571));
        if (v4_1 != null) {
            v0_0 = 2131363967;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363967));
            if (v5_0 != null) {
                v0_0 = 2131364626;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364626));
                if (v6_1 != null) {
                    v0_0 = 2131365207;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365207));
                    if (v7_1 != null) {
                        v0_0 = 2131365247;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365247));
                        if (v8_1 != null) {
                            v0_0 = 2131365659;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365659));
                            if (v9_1 != null) {
                                v0_0 = 2131365770;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365770));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemAutoReplyHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAutoReplyHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAutoReplyHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAutoReplyHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAutoReplyHistoryBinding v2_1 = p2.inflate(2131559560, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAutoReplyHistoryBinding.bind(v2_1);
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
