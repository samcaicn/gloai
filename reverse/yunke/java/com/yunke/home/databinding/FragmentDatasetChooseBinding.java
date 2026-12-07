package com.yunke.home.databinding;
public final class FragmentDatasetChooseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final com.lihang.ShadowLayout tvBtn;

    private FragmentDatasetChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.hjq.bar.TitleBar p3, com.lihang.ShadowLayout p4)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.titleBar = p3;
        this.tvBtn = p4;
        return;
    }

    public static com.yunke.home.databinding.FragmentDatasetChooseBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.FragmentDatasetChooseBinding v0_0 = com.yunke.home.R$id.base_list_layout;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.title_bar;
            com.hjq.bar.TitleBar v2_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tv_btn;
                com.lihang.ShadowLayout v3_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.FragmentDatasetChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentDatasetChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentDatasetChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentDatasetChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentDatasetChooseBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_dataset_choose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentDatasetChooseBinding.bind(v2_1);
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
