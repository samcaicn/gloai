package com.yunke.auxiliary.databinding;
public final class WindowCallAiBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivHalfIcon;
    public final android.widget.ImageView ivIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private WindowCallAiBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3)
    {
        this.rootView = p1;
        this.ivHalfIcon = p2;
        this.ivIcon = p3;
        return;
    }

    public static com.yunke.auxiliary.databinding.WindowCallAiBinding bind(android.view.View p3)
    {
        com.yunke.auxiliary.databinding.WindowCallAiBinding v0_0 = com.yunke.auxiliary.R$id.ivHalfIcon;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.auxiliary.R$id.ivIcon;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.auxiliary.databinding.WindowCallAiBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.auxiliary.databinding.WindowCallAiBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.auxiliary.databinding.WindowCallAiBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.auxiliary.databinding.WindowCallAiBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.auxiliary.databinding.WindowCallAiBinding v2_1 = p2.inflate(com.yunke.auxiliary.R$layout.window_call_ai, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.auxiliary.databinding.WindowCallAiBinding.bind(v2_1);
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
