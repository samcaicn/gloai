package com.yunke.home.databinding;
public final class FragmentLiveCheckerBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final androidx.appcompat.widget.AppCompatButton btnCancel;
    public final androidx.appcompat.widget.AppCompatImageView ivImg;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutMain;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final com.lihang.ShadowLayout slBtnCancel;
    public final androidx.appcompat.widget.AppCompatTextView tvTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvWaitingTime;

    private FragmentLiveCheckerBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.recyclerview.widget.RecyclerView p2, androidx.appcompat.widget.AppCompatButton p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.appcompat.widget.LinearLayoutCompat p5, com.lihang.ShadowLayout p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.appcompat.widget.AppCompatTextView p8)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.btnCancel = p3;
        this.ivImg = p4;
        this.layoutMain = p5;
        this.slBtnCancel = p6;
        this.tvTitle = p7;
        this.tvWaitingTime = p8;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveCheckerBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.base_list_layout;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.btnCancel;
            androidx.appcompat.widget.AppCompatButton v5_0 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivImg;
                androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.layoutMain;
                    androidx.appcompat.widget.LinearLayoutCompat v7_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.slBtnCancel;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvTitle;
                            androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvWaitingTime;
                                androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.FragmentLiveCheckerBinding(((androidx.appcompat.widget.LinearLayoutCompat) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentLiveCheckerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveCheckerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveCheckerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveCheckerBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_checker, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveCheckerBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.LinearLayoutCompat getRoot()
    {
        return this.rootView;
    }
}
