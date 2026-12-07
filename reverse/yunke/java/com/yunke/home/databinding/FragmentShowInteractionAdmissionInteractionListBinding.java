package com.yunke.home.databinding;
public final class FragmentShowInteractionAdmissionInteractionListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTokerRecord;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAdd;

    private FragmentShowInteractionAdmissionInteractionListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.recyclerview.widget.RecyclerView p3, com.hjq.bar.TitleBar p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.rvTokerRecord = p3;
        this.titleBar = p4;
        this.tvAdd = p5;
        return;
    }

    public static com.yunke.home.databinding.FragmentShowInteractionAdmissionInteractionListBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.rv_toker_record;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.title_bar;
                com.hjq.bar.TitleBar v6_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_add;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.FragmentShowInteractionAdmissionInteractionListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentShowInteractionAdmissionInteractionListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShowInteractionAdmissionInteractionListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShowInteractionAdmissionInteractionListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShowInteractionAdmissionInteractionListBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_show_interaction_admission_interaction_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShowInteractionAdmissionInteractionListBinding.bind(v2_1);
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
