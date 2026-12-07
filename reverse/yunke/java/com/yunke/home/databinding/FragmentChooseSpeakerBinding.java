package com.yunke.home.databinding;
public final class FragmentChooseSpeakerBinding implements androidx.viewbinding.ViewBinding {
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final android.widget.TextView btnConfirm;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTimbre;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvEmpty;

    private FragmentChooseSpeakerBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p2, android.widget.TextView p3, androidx.recyclerview.widget.RecyclerView p4, com.hjq.bar.TitleBar p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.baseRefreshLayout = p2;
        this.btnConfirm = p3;
        this.rvTimbre = p4;
        this.titleBar = p5;
        this.tvEmpty = p6;
        return;
    }

    public static com.yunke.home.databinding.FragmentChooseSpeakerBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.base_refresh_layout;
        com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v4_1 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.btn_confirm;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.rv_timbre;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.title_bar;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_empty;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.FragmentChooseSpeakerBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentChooseSpeakerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentChooseSpeakerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentChooseSpeakerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentChooseSpeakerBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_choose_speaker, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentChooseSpeakerBinding.bind(v2_1);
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
