package com.yunke.helper.ui.databinding;
public final class ActivityLangReadBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTutorial;
    public final android.widget.ImageView iv1;
    public final android.widget.ImageView iv2;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;

    private ActivityLangReadBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, com.hjq.bar.TitleBar p5)
    {
        this.rootView = p1;
        this.clTutorial = p2;
        this.iv1 = p3;
        this.iv2 = p4;
        this.titleBar = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityLangReadBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362728;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362728));
        if (v4_1 != null) {
            v0_0 = 2131363414;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363414));
            if (v5_0 != null) {
                v0_0 = 2131363416;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363416));
                if (v6_1 != null) {
                    v0_0 = 2131364887;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364887));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityLangReadBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityLangReadBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityLangReadBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityLangReadBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityLangReadBinding v2_1 = p2.inflate(2131558589, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityLangReadBinding.bind(v2_1);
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
