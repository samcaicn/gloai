package com.yunke.helper.ui.databinding;
public final class WindowSuperiorLimitBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMsg;
    public final android.widget.ImageView img;
    public final android.widget.ImageView ivImg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.Space space;
    public final android.widget.TextView tvFeedback;
    public final android.widget.TextView tvSuperiorClosed;
    public final android.widget.TextView tvTaskMsg;
    public final android.widget.TextView tvTaskName;
    public final android.widget.TextView tvTouch;

    private WindowSuperiorLimitBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.Space p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.clMsg = p2;
        this.img = p3;
        this.ivImg = p4;
        this.space = p5;
        this.tvFeedback = p6;
        this.tvSuperiorClosed = p7;
        this.tvTaskMsg = p8;
        this.tvTaskName = p9;
        this.tvTouch = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowSuperiorLimitBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362502;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362502));
        if (v4_1 != null) {
            v0_0 = 2131363369;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363369));
            if (v5_0 != null) {
                v0_0 = 2131363594;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363594));
                if (v6_1 != null) {
                    v0_0 = 2131364674;
                    android.widget.Space v7_1 = ((android.widget.Space) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364674));
                    if (v7_1 != null) {
                        v0_0 = 2131365326;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365326));
                        if (v8_1 != null) {
                            v0_0 = 2131365950;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365950));
                            if (v9_1 != null) {
                                v0_0 = 2131365980;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365980));
                                if (v10_1 != null) {
                                    v0_0 = 2131365981;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365981));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366088;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366088));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.WindowSuperiorLimitBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowSuperiorLimitBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowSuperiorLimitBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowSuperiorLimitBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowSuperiorLimitBinding v2_1 = p2.inflate(2131560554, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowSuperiorLimitBinding.bind(v2_1);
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
