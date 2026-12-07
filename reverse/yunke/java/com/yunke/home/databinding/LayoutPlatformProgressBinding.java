package com.yunke.home.databinding;
public final class LayoutPlatformProgressBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivPlatform;
    public final android.widget.ProgressBar progressBar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.home.view.ColorfulProgressBar tvName;

    private LayoutPlatformProgressBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, android.widget.ProgressBar p3, com.yunke.home.view.ColorfulProgressBar p4)
    {
        this.rootView = p1;
        this.ivPlatform = p2;
        this.progressBar = p3;
        this.tvName = p4;
        return;
    }

    public static com.yunke.home.databinding.LayoutPlatformProgressBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.LayoutPlatformProgressBinding v0_0 = com.yunke.home.R$id.ivPlatform;
        String v1_2 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.progress_bar;
            android.widget.ProgressBar v2_1 = ((android.widget.ProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tvName;
                com.yunke.home.view.ColorfulProgressBar v3_1 = ((com.yunke.home.view.ColorfulProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.LayoutPlatformProgressBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutPlatformProgressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutPlatformProgressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutPlatformProgressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutPlatformProgressBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_platform_progress, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutPlatformProgressBinding.bind(v2_1);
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
