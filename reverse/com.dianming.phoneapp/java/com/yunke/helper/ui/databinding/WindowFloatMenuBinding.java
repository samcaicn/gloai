package com.yunke.helper.ui.databinding;
public final class WindowFloatMenuBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView civHeader1;
    public final android.widget.ImageView civHeader2;
    public final androidx.constraintlayout.widget.ConstraintLayout clItem1;
    public final androidx.constraintlayout.widget.ConstraintLayout clItem2;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName1;
    public final android.widget.TextView tvName2;
    public final android.view.View vLine;

    private WindowFloatMenuBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.civHeader1 = p2;
        this.civHeader2 = p3;
        this.clItem1 = p4;
        this.clItem2 = p5;
        this.tvName1 = p6;
        this.tvName2 = p7;
        this.vLine = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowFloatMenuBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362182;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362182));
        if (v4_1 != null) {
            v0_0 = 2131362183;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362183));
            if (v5_0 != null) {
                v0_0 = 2131362434;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362434));
                if (v6_1 != null) {
                    v0_0 = 2131362435;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362435));
                    if (v7_1 != null) {
                        v0_0 = 2131365596;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365596));
                        if (v8_1 != null) {
                            v0_0 = 2131365597;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365597));
                            if (v9_1 != null) {
                                v0_0 = 2131366258;
                                android.view.View v10 = androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366258);
                                if (v10 != null) {
                                    return new com.yunke.helper.ui.databinding.WindowFloatMenuBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowFloatMenuBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowFloatMenuBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowFloatMenuBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowFloatMenuBinding v2_1 = p2.inflate(2131560529, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowFloatMenuBinding.bind(v2_1);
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
