package com.yunke.helper.ui.databinding;
public final class ActivityAiCustomerProfileInfoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCard;
    public final androidx.constraintlayout.widget.ConstraintLayout clResult;
    public final com.yunke.helper.widget.RoundCornerImageView ivHead;
    public final android.widget.LinearLayout llParent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slBtn;
    public final com.lihang.ShadowLayout slLabel;
    public final com.zhy.view.flowlayout.TagFlowLayout tgLabel;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvArea;
    public final android.widget.TextView tvLabelTitle;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvResult;
    public final android.widget.TextView tvResultTitle;

    private ActivityAiCustomerProfileInfoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.helper.widget.RoundCornerImageView p4, android.widget.LinearLayout p5, com.lihang.ShadowLayout p6, com.lihang.ShadowLayout p7, com.zhy.view.flowlayout.TagFlowLayout p8, com.hjq.bar.TitleBar p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.clCard = p2;
        this.clResult = p3;
        this.ivHead = p4;
        this.llParent = p5;
        this.slBtn = p6;
        this.slLabel = p7;
        this.tgLabel = p8;
        this.titleBar = p9;
        this.tvArea = p10;
        this.tvLabelTitle = p11;
        this.tvName = p12;
        this.tvRemark = p13;
        this.tvResult = p14;
        this.tvResultTitle = p15;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding bind(android.view.View p19)
    {
        int v1_0 = 2131362280;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362280));
        if (v5_1 != null) {
            v1_0 = 2131362591;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362591));
            if (v6_1 != null) {
                v1_0 = 2131363571;
                com.yunke.helper.widget.RoundCornerImageView v7_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363571));
                if (v7_1 != null) {
                    v1_0 = 2131363998;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363998));
                    if (v8_1 != null) {
                        v1_0 = 2131364582;
                        com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364582));
                        if (v9_1 != null) {
                            v1_0 = 2131364612;
                            com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364612));
                            if (v10_1 != null) {
                                v1_0 = 2131364870;
                                com.zhy.view.flowlayout.TagFlowLayout v11_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364870));
                                if (v11_1 != null) {
                                    v1_0 = 2131364887;
                                    com.hjq.bar.TitleBar v12_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364887));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365054;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365054));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365456;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365456));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365595;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365595));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365770;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365770));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131365790;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365790));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131365791;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365791));
                                                            if (v18_1 != null) {
                                                                return new com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding v2_1 = p2.inflate(2131558469, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding.bind(v2_1);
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
