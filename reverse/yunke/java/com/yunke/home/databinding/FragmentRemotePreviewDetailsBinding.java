package com.yunke.home.databinding;
public final class FragmentRemotePreviewDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivShowImg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;

    private FragmentRemotePreviewDetailsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.hjq.bar.TitleBar p3)
    {
        this.rootView = p1;
        this.ivShowImg = p2;
        this.titleBar = p3;
        return;
    }

    public static com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding v0_0 = com.yunke.home.R$id.iv_show_img;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.title_bar;
            com.hjq.bar.TitleBar v2_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_remote_preview_details, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding.bind(v2_1);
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
