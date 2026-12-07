package com.yunke.helper.ui.databinding;
public final class ItemAiWxChatAutoFriendHistoryBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout ivFind;
    public final android.widget.ImageView ivPhoto;
    public final android.widget.LinearLayout newsGroup;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slItem;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNewsMsg;
    public final android.widget.TextView tvOpenName;
    public final android.widget.TextView tvTime;

    private ItemAiWxChatAutoFriendHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.ImageView p3, android.widget.LinearLayout p4, com.lihang.ShadowLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.ivFind = p2;
        this.ivPhoto = p3;
        this.newsGroup = p4;
        this.slItem = p5;
        this.tvName = p6;
        this.tvNewsMsg = p7;
        this.tvOpenName = p8;
        this.tvTime = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiWxChatAutoFriendHistoryBinding bind(android.view.View p12)
    {
        int v0_0 = 2131363551;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363551));
        if (v4_1 != null) {
            v0_0 = 2131363678;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363678));
            if (v5_0 != null) {
                v0_0 = 2131364175;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364175));
                if (v6_1 != null) {
                    v0_0 = 2131364611;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364611));
                    if (v7_1 != null) {
                        v0_0 = 2131365595;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365595));
                        if (v8_1 != null) {
                            v0_0 = 2131365605;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365605));
                            if (v9_1 != null) {
                                v0_0 = 2131365659;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365659));
                                if (v10_1 != null) {
                                    v0_0 = 2131366034;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131366034));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ItemAiWxChatAutoFriendHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.helper.ui.databinding.ItemAiWxChatAutoFriendHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiWxChatAutoFriendHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiWxChatAutoFriendHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiWxChatAutoFriendHistoryBinding v2_1 = p2.inflate(2131559550, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiWxChatAutoFriendHistoryBinding.bind(v2_1);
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
