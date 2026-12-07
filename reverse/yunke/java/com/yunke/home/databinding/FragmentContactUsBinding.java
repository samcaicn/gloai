package com.yunke.home.databinding;
public final class FragmentContactUsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatButton btnSave;
    public final androidx.appcompat.widget.AppCompatImageView ivQrCode;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final androidx.appcompat.widget.AppCompatTextView tvScanTips;

    private FragmentContactUsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatButton p2, androidx.appcompat.widget.AppCompatImageView p3, com.hjq.bar.TitleBar p4, androidx.appcompat.widget.AppCompatTextView p5)
    {
        this.rootView = p1;
        this.btnSave = p2;
        this.ivQrCode = p3;
        this.titleBar = p4;
        this.tvScanTips = p5;
        return;
    }

    public static com.yunke.home.databinding.FragmentContactUsBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.btnSave;
        androidx.appcompat.widget.AppCompatButton v4_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivQrCode;
            androidx.appcompat.widget.AppCompatImageView v5_0 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.title_bar;
                com.hjq.bar.TitleBar v6_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvScanTips;
                    androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.FragmentContactUsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentContactUsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentContactUsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentContactUsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentContactUsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_contact_us, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentContactUsBinding.bind(v2_1);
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
