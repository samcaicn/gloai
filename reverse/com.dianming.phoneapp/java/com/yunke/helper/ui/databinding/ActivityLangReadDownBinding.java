package com.yunke.helper.ui.databinding;
public final class ActivityLangReadDownBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView iv001;
    public final android.widget.TextView open;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slConsumePower;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvJc;

    private ActivityLangReadDownBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, com.lihang.ShadowLayout p4, com.hjq.bar.TitleBar p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.iv001 = p2;
        this.open = p3;
        this.slConsumePower = p4;
        this.titleBar = p5;
        this.tvJc = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityLangReadDownBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363408;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363408));
        if (v4_1 != null) {
            v0_0 = 2131364204;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364204));
            if (v5_0 != null) {
                v0_0 = 2131364587;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364587));
                if (v6_1 != null) {
                    v0_0 = 2131364887;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364887));
                    if (v7_1 != null) {
                        v0_0 = 2131365435;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365435));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityLangReadDownBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityLangReadDownBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityLangReadDownBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityLangReadDownBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityLangReadDownBinding v2_1 = p2.inflate(2131558590, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityLangReadDownBinding.bind(v2_1);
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
