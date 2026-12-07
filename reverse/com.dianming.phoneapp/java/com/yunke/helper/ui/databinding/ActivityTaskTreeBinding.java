package com.yunke.helper.ui.databinding;
public final class ActivityTaskTreeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout container;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slBtn;

    private ActivityTaskTreeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.FrameLayout p2, com.lihang.ShadowLayout p3)
    {
        this.rootView = p1;
        this.container = p2;
        this.slBtn = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskTreeBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ActivityTaskTreeBinding v0_0 = 2131362831;
        String v1_2 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131362831));
        if (v1_2 != null) {
            v0_0 = 2131364582;
            com.lihang.ShadowLayout v2_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364582));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ActivityTaskTreeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskTreeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityTaskTreeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskTreeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityTaskTreeBinding v2_1 = p2.inflate(2131558677, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityTaskTreeBinding.bind(v2_1);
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
