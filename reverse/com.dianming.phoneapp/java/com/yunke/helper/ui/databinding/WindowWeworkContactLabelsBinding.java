package com.yunke.helper.ui.databinding;
public final class WindowWeworkContactLabelsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBootom;
    public final androidx.constraintlayout.widget.ConstraintLayout clDismiss;
    public final androidx.constraintlayout.widget.ConstraintLayout clSelect;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitleBar;
    public final android.widget.FrameLayout flContainer;
    public final com.zhy.view.flowlayout.TagFlowLayout glLable2;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView title;
    public final android.widget.TextView tvReset;
    public final android.widget.TextView tvSave;
    public final android.widget.TextView tvText;

    private WindowWeworkContactLabelsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.FrameLayout p6, com.zhy.view.flowlayout.TagFlowLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.clBootom = p2;
        this.clDismiss = p3;
        this.clSelect = p4;
        this.clTitleBar = p5;
        this.flContainer = p6;
        this.glLable2 = p7;
        this.title = p8;
        this.tvReset = p9;
        this.tvSave = p10;
        this.tvText = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362268;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362268));
        if (v4_1 != null) {
            v0_0 = 2131362354;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362354));
            if (v5_0 != null) {
                v0_0 = 2131362605;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362605));
                if (v6_1 != null) {
                    v0_0 = 2131362704;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362704));
                    if (v7_1 != null) {
                        v0_0 = 2131363202;
                        android.widget.FrameLayout v8_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363202));
                        if (v8_1 != null) {
                            v0_0 = 2131363246;
                            com.zhy.view.flowlayout.TagFlowLayout v9_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363246));
                            if (v9_1 != null) {
                                v0_0 = 2131364881;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364881));
                                if (v10_1 != null) {
                                    v0_0 = 2131365789;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365789));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365816;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365816));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365996;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365996));
                                            if (v13_1 != null) {
                                                return new com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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

    public static com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding v2_1 = p2.inflate(2131560569, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding.bind(v2_1);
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
