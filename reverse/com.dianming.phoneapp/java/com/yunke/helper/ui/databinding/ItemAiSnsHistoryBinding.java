package com.yunke.helper.ui.databinding;
public final class ItemAiSnsHistoryBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.widget.RoundCornerImageView ivHead;
    public final android.widget.ImageView ivLive;
    public final androidx.constraintlayout.widget.Group liveGroup;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvComment;
    public final android.widget.TextView tvCreateTime;
    public final android.widget.TextView tvLive;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvSnsContent;
    public final android.widget.TextView tvTime;
    public final android.view.View viewLine;

    private ItemAiSnsHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.helper.widget.RoundCornerImageView p2, android.widget.ImageView p3, androidx.constraintlayout.widget.Group p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.view.View p11)
    {
        this.rootView = p1;
        this.ivHead = p2;
        this.ivLive = p3;
        this.liveGroup = p4;
        this.tvComment = p5;
        this.tvCreateTime = p6;
        this.tvLive = p7;
        this.tvName = p8;
        this.tvSnsContent = p9;
        this.tvTime = p10;
        this.viewLine = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiSnsHistoryBinding bind(android.view.View p14)
    {
        int v0_0 = 2131363571;
        com.yunke.helper.widget.RoundCornerImageView v4_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363571));
        if (v4_1 != null) {
            v0_0 = 2131363620;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363620));
            if (v5_0 != null) {
                v0_0 = 2131363924;
                androidx.constraintlayout.widget.Group v6_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363924));
                if (v6_1 != null) {
                    v0_0 = 2131365148;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365148));
                    if (v7_1 != null) {
                        v0_0 = 2131365247;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365247));
                        if (v8_1 != null) {
                            v0_0 = 2131365482;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365482));
                            if (v9_1 != null) {
                                v0_0 = 2131365595;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365595));
                                if (v10_1 != null) {
                                    v0_0 = 2131365914;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365914));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366034;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366034));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366316;
                                            android.view.View v13 = androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366316);
                                            if (v13 != null) {
                                                return new com.yunke.helper.ui.databinding.ItemAiSnsHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13);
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

    public static com.yunke.helper.ui.databinding.ItemAiSnsHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiSnsHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiSnsHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiSnsHistoryBinding v2_1 = p2.inflate(2131559543, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiSnsHistoryBinding.bind(v2_1);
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
