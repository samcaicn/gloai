package com.yunke.helper.ui.databinding;
public final class ItemAiHomeHistoryExtensionSayAutomaticallyBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTopAllView;
    public final com.lihang.ShadowLayout ivFind;
    public final android.widget.ImageView ivLeftLineBg;
    public final android.widget.ImageView ivPhoto;
    public final android.widget.LinearLayout newsGroup;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slItem;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNewsMsg;
    public final android.widget.TextView tvOpenName;
    public final android.widget.TextView tvSendTitle;
    public final com.yunke.view.YunkeNumberTextView tvTimeLeftHour;

    private ItemAiHomeHistoryExtensionSayAutomaticallyBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.lihang.ShadowLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.LinearLayout p6, com.lihang.ShadowLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, com.yunke.view.YunkeNumberTextView p12)
    {
        this.rootView = p1;
        this.clTopAllView = p2;
        this.ivFind = p3;
        this.ivLeftLineBg = p4;
        this.ivPhoto = p5;
        this.newsGroup = p6;
        this.slItem = p7;
        this.tvName = p8;
        this.tvNewsMsg = p9;
        this.tvOpenName = p10;
        this.tvSendTitle = p11;
        this.tvTimeLeftHour = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionSayAutomaticallyBinding bind(android.view.View p15)
    {
        int v0_0 = 2131362718;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362718));
        if (v4_1 != null) {
            v0_0 = 2131363551;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363551));
            if (v5_0 != null) {
                v0_0 = 2131363614;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363614));
                if (v6_1 != null) {
                    v0_0 = 2131363678;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363678));
                    if (v7_1 != null) {
                        v0_0 = 2131364175;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364175));
                        if (v8_1 != null) {
                            v0_0 = 2131364611;
                            com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364611));
                            if (v9_1 != null) {
                                v0_0 = 2131365595;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365595));
                                if (v10_1 != null) {
                                    v0_0 = 2131365605;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365605));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365659;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365659));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365856;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365856));
                                            if (v13_1 != null) {
                                                v0_0 = 2131366038;
                                                com.yunke.view.YunkeNumberTextView v14_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131366038));
                                                if (v14_1 != null) {
                                                    return new com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionSayAutomaticallyBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionSayAutomaticallyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionSayAutomaticallyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionSayAutomaticallyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionSayAutomaticallyBinding v2_1 = p2.inflate(2131559527, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionSayAutomaticallyBinding.bind(v2_1);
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
