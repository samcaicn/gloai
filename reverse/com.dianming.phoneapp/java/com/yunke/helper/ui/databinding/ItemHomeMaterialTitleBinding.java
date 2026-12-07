package com.yunke.helper.ui.databinding;
public final class ItemHomeMaterialTitleBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout clMore;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitleRight;
    public final com.yunke.helper.widget.RoundCornerImageView ivImage;
    public final android.widget.ImageView ivLabel;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slLabel;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvLabelText;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvTopic;
    public final android.widget.TextView tvXhsTitle;

    private ItemHomeMaterialTitleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, com.yunke.helper.widget.RoundCornerImageView p5, android.widget.ImageView p6, com.lihang.ShadowLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.clLabel = p2;
        this.clMore = p3;
        this.clTitleRight = p4;
        this.ivImage = p5;
        this.ivLabel = p6;
        this.slLabel = p7;
        this.tvCount = p8;
        this.tvLabelText = p9;
        this.tvName = p10;
        this.tvRemark = p11;
        this.tvTopic = p12;
        this.tvXhsTitle = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeMaterialTitleBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362451;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362451));
        if (v5_1 != null) {
            v1_0 = 2131362500;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362500));
            if (v6_1 != null) {
                v1_0 = 2131362707;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362707));
                if (v7_1 != null) {
                    v1_0 = 2131363584;
                    com.yunke.helper.widget.RoundCornerImageView v8_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363584));
                    if (v8_1 != null) {
                        v1_0 = 2131363605;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363605));
                        if (v9_1 != null) {
                            v1_0 = 2131364612;
                            com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364612));
                            if (v10_1 != null) {
                                v1_0 = 2131365225;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365225));
                                if (v11_1 != null) {
                                    v1_0 = 2131365455;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365455));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365595;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365595));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365770;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365770));
                                            if (v14_1 != null) {
                                                v1_0 = 2131366086;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366086));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366208;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366208));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.ItemHomeMaterialTitleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeMaterialTitleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeMaterialTitleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeMaterialTitleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeMaterialTitleBinding v2_1 = p2.inflate(2131559611, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeMaterialTitleBinding.bind(v2_1);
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
