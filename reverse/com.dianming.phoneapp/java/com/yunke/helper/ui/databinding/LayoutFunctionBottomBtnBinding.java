package com.yunke.helper.ui.databinding;
public final class LayoutFunctionBottomBtnBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBtn;
    public final androidx.constraintlayout.widget.ConstraintLayout clVideo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvResume;
    public final android.widget.TextView tvVideo;

    private LayoutFunctionBottomBtnBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clBtn = p2;
        this.clVideo = p3;
        this.tvBtn = p4;
        this.tvResume = p5;
        this.tvVideo = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362273;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362273));
        if (v4_1 != null) {
            v0_0 = 2131362731;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362731));
            if (v5_0 != null) {
                v0_0 = 2131365102;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365102));
                if (v6_1 != null) {
                    v0_0 = 2131365792;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365792));
                    if (v7_1 != null) {
                        v0_0 = 2131366117;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366117));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding v2_1 = p2.inflate(2131559761, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding.bind(v2_1);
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
