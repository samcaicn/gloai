package com.yunke.helper.ui.databinding;
public final class WindowLastMessageBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Guideline guideline20;
    public final android.widget.ImageView ivTop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLoading;
    public final android.widget.TextView tvMsg01;
    public final android.widget.TextView tvMsg02;

    private WindowLastMessageBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Guideline p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.guideline20 = p2;
        this.ivTop = p3;
        this.tvLoading = p4;
        this.tvMsg01 = p5;
        this.tvMsg02 = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowLastMessageBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363316;
        androidx.constraintlayout.widget.Guideline v4_1 = ((androidx.constraintlayout.widget.Guideline) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363316));
        if (v4_1 != null) {
            v0_0 = 2131363808;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363808));
            if (v5_0 != null) {
                v0_0 = 2131365489;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365489));
                if (v6_1 != null) {
                    v0_0 = 2131365575;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365575));
                    if (v7_1 != null) {
                        v0_0 = 2131365576;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365576));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.WindowLastMessageBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowLastMessageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowLastMessageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowLastMessageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowLastMessageBinding v2_1 = p2.inflate(2131560539, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowLastMessageBinding.bind(v2_1);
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
