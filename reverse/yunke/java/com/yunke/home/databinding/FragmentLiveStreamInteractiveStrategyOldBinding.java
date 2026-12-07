package com.yunke.home.databinding;
public final class FragmentLiveStreamInteractiveStrategyOldBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.home.view.InteractiveStrategyView isvComment;
    public final com.yunke.home.view.InteractiveStrategyView isvEnter;
    public final com.yunke.home.view.InteractiveStrategyView isvFollow;
    public final com.yunke.home.view.InteractiveStrategyView isvLike;
    public final com.yunke.home.view.InteractiveStrategyView isvLiveTimer;
    public final com.yunke.home.view.InteractiveStrategyView isvStopLive;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView scrollView;
    public final com.lihang.ShadowLayout slBtn;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.view.View top;

    private FragmentLiveStreamInteractiveStrategyOldBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.home.view.InteractiveStrategyView p2, com.yunke.home.view.InteractiveStrategyView p3, com.yunke.home.view.InteractiveStrategyView p4, com.yunke.home.view.InteractiveStrategyView p5, com.yunke.home.view.InteractiveStrategyView p6, com.yunke.home.view.InteractiveStrategyView p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.ScrollView p9, com.lihang.ShadowLayout p10, com.hjq.bar.TitleBar p11, android.view.View p12)
    {
        this.rootView = p1;
        this.isvComment = p2;
        this.isvEnter = p3;
        this.isvFollow = p4;
        this.isvLike = p5;
        this.isvLiveTimer = p6;
        this.isvStopLive = p7;
        this.root = p8;
        this.scrollView = p9;
        this.slBtn = p10;
        this.titleBar = p11;
        this.top = p12;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.home.R$id.isv_comment;
        com.yunke.home.view.InteractiveStrategyView v4_1 = ((com.yunke.home.view.InteractiveStrategyView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.isv_enter;
            com.yunke.home.view.InteractiveStrategyView v5_0 = ((com.yunke.home.view.InteractiveStrategyView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.isv_follow;
                com.yunke.home.view.InteractiveStrategyView v6_1 = ((com.yunke.home.view.InteractiveStrategyView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.isv_like;
                    com.yunke.home.view.InteractiveStrategyView v7_1 = ((com.yunke.home.view.InteractiveStrategyView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.isv_live_timer;
                        com.yunke.home.view.InteractiveStrategyView v8_1 = ((com.yunke.home.view.InteractiveStrategyView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.isv_stop_live;
                            com.yunke.home.view.InteractiveStrategyView v9_1 = ((com.yunke.home.view.InteractiveStrategyView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.scroll_view;
                                android.widget.ScrollView v11_1 = ((android.widget.ScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v11_1 != null) {
                                    v0_0 = com.yunke.home.R$id.sl_btn;
                                    com.lihang.ShadowLayout v12_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v12_1 != null) {
                                        v0_0 = com.yunke.home.R$id.title_bar;
                                        com.hjq.bar.TitleBar v13_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v13_1 != null) {
                                            v0_0 = com.yunke.home.R$id.top;
                                            android.view.View v14 = androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0);
                                            if (v14 != null) {
                                                return new com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, ((androidx.constraintlayout.widget.ConstraintLayout) p15), v11_1, v12_1, v13_1, v14);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_stream_interactive_strategy_old, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveStreamInteractiveStrategyOldBinding.bind(v2_1);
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
