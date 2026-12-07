package com.yunke.helper.ui.databinding;
public final class ItemTaskXhsAiPhotoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAiDetails;
    public final androidx.constraintlayout.widget.ConstraintLayout clAiNot;
    public final androidx.constraintlayout.widget.ConstraintLayout clAiParent;
    public final androidx.constraintlayout.widget.ConstraintLayout clRetry;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivBg;
    public final android.widget.ImageView ivTop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAiContent;
    public final android.widget.TextView tvAiMessage;
    public final android.widget.TextView tvAiTitle;
    public final android.widget.TextView tvAiTopic;
    public final android.widget.TextView tvRetry;
    public final android.view.View viewLine;

    private ItemTaskXhsAiPhotoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.view.View p14)
    {
        this.rootView = p1;
        this.clAiDetails = p2;
        this.clAiNot = p3;
        this.clAiParent = p4;
        this.clRetry = p5;
        this.clTitle = p6;
        this.ivBg = p7;
        this.ivTop = p8;
        this.tvAiContent = p9;
        this.tvAiMessage = p10;
        this.tvAiTitle = p11;
        this.tvAiTopic = p12;
        this.tvRetry = p13;
        this.viewLine = p14;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskXhsAiPhotoBinding bind(android.view.View p18)
    {
        int v1_0 = 2131362230;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362230));
        if (v5_1 != null) {
            v1_0 = 2131362233;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362233));
            if (v6_1 != null) {
                v1_0 = 2131362234;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362234));
                if (v7_1 != null) {
                    v1_0 = 2131362592;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362592));
                    if (v8_1 != null) {
                        v1_0 = 2131362703;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362703));
                        if (v9_1 != null) {
                            v1_0 = 2131363459;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363459));
                            if (v10_1 != null) {
                                v1_0 = 2131363808;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363808));
                                if (v11_1 != null) {
                                    v1_0 = 2131365014;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365014));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365021;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365021));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365030;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365030));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365031;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365031));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365793;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365793));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131366316;
                                                        android.view.View v17 = androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131366316);
                                                        if (v17 != null) {
                                                            return new com.yunke.helper.ui.databinding.ItemTaskXhsAiPhotoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskXhsAiPhotoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskXhsAiPhotoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskXhsAiPhotoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskXhsAiPhotoBinding v2_1 = p2.inflate(2131559728, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskXhsAiPhotoBinding.bind(v2_1);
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
