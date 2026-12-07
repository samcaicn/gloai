package com.yunke.helper.ui.databinding;
public final class ActivityRedenvelopesListBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMsg;
    public final com.yunke.view.PTRefresh srlRefresh;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvMoneyAll;
    public final android.widget.TextView tvSendBtn;

    private ActivityRedenvelopesListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.yunke.view.PTRefresh p3, com.yunke.view.TitlebarUI p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.rvMsg = p2;
        this.srlRefresh = p3;
        this.titlebar = p4;
        this.tvMoneyAll = p5;
        this.tvSendBtn = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding bind(android.view.View p9)
    {
        int v0_0 = 2131364417;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364417));
        if (v4_1 != null) {
            v0_0 = 2131364703;
            com.yunke.view.PTRefresh v5_0 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364703));
            if (v5_0 != null) {
                v0_0 = 2131364893;
                com.yunke.view.TitlebarUI v6_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364893));
                if (v6_1 != null) {
                    v0_0 = 2131365551;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365551));
                    if (v7_1 != null) {
                        v0_0 = 2131365845;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365845));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding v2_1 = p2.inflate(2131558645, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding.bind(v2_1);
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
