package com.yunke.helper.ui.databinding;
public final class WindowFunctionMenuMainUiDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView iv;
    public final android.widget.ImageView ivNews;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private WindowFunctionMenuMainUiDetailBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3)
    {
        this.rootView = p1;
        this.iv = p2;
        this.ivNews = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuMainUiDetailBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.WindowFunctionMenuMainUiDetailBinding v0_0 = 2131363392;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363392));
        if (v1_2 != null) {
            v0_0 = 2131363651;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363651));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.WindowFunctionMenuMainUiDetailBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuMainUiDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowFunctionMenuMainUiDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuMainUiDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowFunctionMenuMainUiDetailBinding v2_1 = p2.inflate(2131560534, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowFunctionMenuMainUiDetailBinding.bind(v2_1);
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
