package com.yunke.helper.ui.databinding;
public final class ViewContentModeChooseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAiRandom;
    public final androidx.constraintlayout.widget.ConstraintLayout clClearBtn;
    public final androidx.constraintlayout.widget.ConstraintLayout clInputContainer;
    public final androidx.constraintlayout.widget.ConstraintLayout clSpecified;
    public final android.widget.EditText etContentInput;
    public final android.widget.ImageView ivAiRandom;
    public final android.widget.ImageView ivClear;
    public final android.widget.ImageView ivSpecified;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAiRandom;
    public final android.widget.TextView tvClear;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvSpecified;

    private ViewContentModeChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.EditText p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.clAiRandom = p2;
        this.clClearBtn = p3;
        this.clInputContainer = p4;
        this.clSpecified = p5;
        this.etContentInput = p6;
        this.ivAiRandom = p7;
        this.ivClear = p8;
        this.ivSpecified = p9;
        this.tvAiRandom = p10;
        this.tvClear = p11;
        this.tvDesc = p12;
        this.tvSpecified = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewContentModeChooseBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362235;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362235));
        if (v5_1 != null) {
            v1_0 = 2131362292;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362292));
            if (v6_1 != null) {
                v1_0 = 2131362424;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362424));
                if (v7_1 != null) {
                    v1_0 = 2131362638;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362638));
                    if (v8_1 != null) {
                        v1_0 = 2131363055;
                        android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363055));
                        if (v9_1 != null) {
                            v1_0 = 2131363434;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363434));
                            if (v10_1 != null) {
                                v1_0 = 2131363489;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363489));
                                if (v11_1 != null) {
                                    v1_0 = 2131363762;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363762));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365029;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365029));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365142;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365142));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365280;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365280));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365923;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365923));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.ViewContentModeChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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

    public static com.yunke.helper.ui.databinding.ViewContentModeChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewContentModeChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewContentModeChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewContentModeChooseBinding v2_1 = p2.inflate(2131560463, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewContentModeChooseBinding.bind(v2_1);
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
