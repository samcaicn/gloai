package com.yunke.helper.ui.databinding;
public final class ActivityRedEnvelopesCoverBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvCover;
    public final com.yunke.view.PTRefresh srlCover;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvUploadCover;

    private ActivityRedEnvelopesCoverBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.yunke.view.PTRefresh p3, com.yunke.view.TitlebarUI p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.rvCover = p2;
        this.srlCover = p3;
        this.titlebar = p4;
        this.tvUploadCover = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding bind(android.view.View p8)
    {
        int v0_0 = 2131364401;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364401));
        if (v4_1 != null) {
            v0_0 = 2131364700;
            com.yunke.view.PTRefresh v5_0 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364700));
            if (v5_0 != null) {
                v0_0 = 2131364893;
                com.yunke.view.TitlebarUI v6_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364893));
                if (v6_1 != null) {
                    v0_0 = 2131366107;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366107));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding v2_1 = p2.inflate(2131558643, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding.bind(v2_1);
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
