package com.yunke.helper.ui.databinding;
public final class ActivityAiMoreIdSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBtn;
    public final androidx.constraintlayout.widget.ConstraintLayout clPp;
    public final android.widget.ImageView ivBg;
    public final android.widget.ImageView ivTextBg;
    public final android.widget.RadioButton radio;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.constraintlayout.widget.ConstraintLayout slRadio;
    public final com.lihang.ShadowLayout slUpdate;
    public final android.widget.TextView tvEmptyId;
    public final android.widget.TextView tvIdCount;
    public final android.widget.TextView tvTimeText;
    public final android.view.View view;

    private ActivityAiMoreIdSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.RadioButton p6, androidx.recyclerview.widget.RecyclerView p7, androidx.constraintlayout.widget.ConstraintLayout p8, com.lihang.ShadowLayout p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.view.View p13)
    {
        this.rootView = p1;
        this.clBtn = p2;
        this.clPp = p3;
        this.ivBg = p4;
        this.ivTextBg = p5;
        this.radio = p6;
        this.rv = p7;
        this.slRadio = p8;
        this.slUpdate = p9;
        this.tvEmptyId = p10;
        this.tvIdCount = p11;
        this.tvTimeText = p12;
        this.view = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362273;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362273));
        if (v5_1 != null) {
            v1_0 = 2131362548;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362548));
            if (v6_1 != null) {
                v1_0 = 2131363459;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363459));
                if (v7_1 != null) {
                    v1_0 = 2131363793;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363793));
                    if (v8_1 != null) {
                        v1_0 = 2131364268;
                        android.widget.RadioButton v9_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364268));
                        if (v9_1 != null) {
                            v1_0 = 2131364389;
                            androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364389));
                            if (v10_1 != null) {
                                v1_0 = 2131364634;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364634));
                                if (v11_1 != null) {
                                    v1_0 = 2131364657;
                                    com.lihang.ShadowLayout v12_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364657));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365304;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365304));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365406;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365406));
                                            if (v14_1 != null) {
                                                v1_0 = 2131366043;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366043));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366294;
                                                    android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366294);
                                                    if (v16 != null) {
                                                        return new com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16);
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

    public static com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding v2_1 = p2.inflate(2131558476, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding.bind(v2_1);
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
