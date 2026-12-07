package com.yunke.helper.ui.databinding;
public final class FragmentDialogArticleAddBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabelClose;
    public final androidx.constraintlayout.widget.ConstraintLayout clPush;
    public final com.zhy.view.flowlayout.TagFlowLayout glLable2;
    public final com.yunke.helper.widget.RoundCornerImageView ivImage;
    public final android.widget.TextView lltvTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView scrollView;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvLabelTitle;
    public final android.widget.TextView tvPush;

    private FragmentDialogArticleAddBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, com.zhy.view.flowlayout.TagFlowLayout p6, com.yunke.helper.widget.RoundCornerImageView p7, android.widget.TextView p8, android.widget.ScrollView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.clClose = p2;
        this.clLabel = p3;
        this.clLabelClose = p4;
        this.clPush = p5;
        this.glLable2 = p6;
        this.ivImage = p7;
        this.lltvTitle = p8;
        this.scrollView = p9;
        this.tvAdd = p10;
        this.tvContent = p11;
        this.tvLabelTitle = p12;
        this.tvPush = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362294;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362294));
        if (v5_1 != null) {
            v1_0 = 2131362451;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362451));
            if (v6_1 != null) {
                v1_0 = 2131362453;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362453));
                if (v7_1 != null) {
                    v1_0 = 2131362559;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362559));
                    if (v8_1 != null) {
                        v1_0 = 2131363246;
                        com.zhy.view.flowlayout.TagFlowLayout v9_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363246));
                        if (v9_1 != null) {
                            v1_0 = 2131363584;
                            com.yunke.helper.widget.RoundCornerImageView v10_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363584));
                            if (v10_1 != null) {
                                v1_0 = 2131364035;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364035));
                                if (v11_1 != null) {
                                    v1_0 = 2131364510;
                                    android.widget.ScrollView v12_1 = ((android.widget.ScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364510));
                                    if (v12_1 != null) {
                                        v1_0 = 2131364967;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364967));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365207;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365207));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365456;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365456));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365728;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365728));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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

    public static com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding v2_1 = p2.inflate(2131559176, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentDialogArticleAddBinding.bind(v2_1);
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
